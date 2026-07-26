package org.allincodec.java.companies.banksystem;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class BankingService {

    public record Account(String ID, BigDecimal balance) {
        public Account deposit(BigDecimal amount) {
            return new Account(ID, balance.add(amount));
        }
        public Account withdraw(BigDecimal amount) {
            return new Account(ID, balance.subtract(amount));
        }
    }

    public record Transactions(String id, String fromAcc, String toAcc, BigDecimal amount, TxnType txnType, Instant txnTime){
    }

    enum TxnType {
        WITHDRAW, DEPOSIT, TRANSFER
    }

    public Account require(String id) {
        return Optional.ofNullable(accounts.get(id)).orElseThrow( () ->
                new IllegalStateException("Account with ID " + id + " does not exist."));
    }

    public boolean validAmount(String accId, BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO) <= 0) return false;

        Account fromAcc = accounts.get(accId);
        if(amount.compareTo(fromAcc.balance()) > 0) {
          return false;
        }
        return true;
    }


    Map<String, Account> accounts;
    Map<String, List<Transactions>> txnMap;
    TreeMap<Integer, Set<String>> topN;
    Map<String, Integer> accTxnFreq;

    public BankingService() {
        accounts = new ConcurrentHashMap<>();
        txnMap = new ConcurrentHashMap<>();
        topN = new TreeMap<>();
        accTxnFreq = new HashMap<>();
    }

    private boolean hasAccount(String id) {
        return accounts.containsKey(id);
    }

    private void bumpAccFreq(int freq, String id) {
        if(accTxnFreq.containsKey(id) && !accTxnFreq.get(id).equals(0) && topN.containsKey(freq)) {
            topN.get(freq).remove(id);
            if(topN.get(freq).isEmpty()) {
                topN.remove(freq);
            }
        }

        topN.computeIfAbsent(freq + 1, k -> new LinkedHashSet<>()).add(id);
    }

    // open a account
    public boolean createAccount(String id, BigDecimal initialBalance) {
        if(accounts.containsKey(id)) {
          return false;
        } else if(initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }
        accounts.put(id, new Account(id, initialBalance));
        accTxnFreq.put(id, 0);
        return true;
    }

    public BigDecimal deposit(String id, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return new BigDecimal("-1");
        }

        Account updated = accounts.computeIfPresent(id, (accountId, account) -> account.deposit(amount));
        if(updated == null) {
            return new BigDecimal("-1");
        }
        // we are doing a transaction here
        txnMap.computeIfAbsent(updated.ID(), (k) -> new ArrayList<>())
                .add(new Transactions(UUID.randomUUID().toString(), null, updated.ID(), amount, TxnType.DEPOSIT, Instant.now()));
        bumpAccFreq(accTxnFreq.get(id), updated.ID());
        accTxnFreq.computeIfPresent(id, (k,v) -> v+1);
        return updated.balance();
    }

    public BigDecimal withdraw(String id, BigDecimal amount) {
        if(amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }

        BigDecimal currentBal = accounts.get(id).balance();
        if(currentBal.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance for withdrawal");
        }

        Account updated = accounts.computeIfPresent(id, (accountId, account) ->
                account.withdraw(amount));

        if(updated == null) {
            throw new IllegalStateException("Account with ID " + id + " does not exist.");
        }

        txnMap.computeIfAbsent(updated.ID(), (key) -> new ArrayList<>())
                .add(new Transactions(UUID.randomUUID().toString(), updated.ID(), null, amount,
                        TxnType.WITHDRAW, Instant.now()));
        bumpAccFreq(accTxnFreq.get(id), updated.ID());
        accTxnFreq.computeIfPresent(id, (k,v) -> v+1);
        return updated.balance();
    }

    public BigDecimal getBalance(String id) {
        if(!hasAccount(id)) {
            throw new IllegalArgumentException("Account with ID " + id + " does not exist.");
        }
        return accounts.get(id).balance();
    }

    public BigDecimal transfer(String fromAccId, String toAccId, BigDecimal amount) {
        Account f = require(fromAccId), t = require(toAccId);
        if(!validAmount(fromAccId, amount)) {
            return new BigDecimal("-1");
        }

        Transactions txn = new Transactions(UUID.randomUUID().toString(), fromAccId, toAccId, amount,
                TxnType.TRANSFER, Instant.now());

        accounts.computeIfPresent(f.ID(), (k, acc) -> acc.withdraw(amount));
        accounts.computeIfPresent(t.ID(), (k, acc) -> acc.deposit(amount));

        txnMap.computeIfAbsent(f.ID(), (key) -> new ArrayList<>()).add(txn);
        txnMap.computeIfAbsent(t.ID(), (key) -> new ArrayList<>()).add(txn);

        bumpAccFreq(accTxnFreq.get(f.ID()), f.ID());
        accTxnFreq.computeIfPresent(f.ID(), (k,v) -> v+1);

        bumpAccFreq(accTxnFreq.get(t.ID()), t.ID());
        accTxnFreq.computeIfPresent(t.ID(), (k,v) -> v+1);

        return accounts.get(fromAccId).balance();
    }


    public List<Account> topNByTxnVolumes(int N) {
        if(topN.isEmpty()) return Collections.emptyList();

       return topN.descendingMap().values()
               .stream().flatMap(Collection::stream)
               .limit(N)
               .map(id -> accounts.get(id))
               .toList();

    }

    public static void main(String[] args) {
        BankingService app = new BankingService();

        String[][] ops =  {
                {"CREATE_ACCOUNT", "account1"},
                {"CREATE_ACCOUNT", "account1"},
                {"CREATE_ACCOUNT", "account2"},
                {"DEPOSIT", "non-existing", "2700"},
                {"DEPOSIT", "account1", "2700"},
                {"TRANSFER", "account1", "account2", "2701"},
                {"TRANSFER", "account1", "account2", "200"},
                {"TRANSFER", "account1", "account2", "2500"},
                {"DEPOSIT", "account2", "300"},
                {"CREATE_ACCOUNT", "account3"},
                {"DEPOSIT", "account3", "4000"},
                {"TOP_ACTIVITY", "3"},
                {"DEPOSIT", "account2", "1000"},
                {"TOP_ACTIVITY", "2"},
                {"TOP_ACTIVITY", "5"}
        };

        for(int i=0; i < ops.length; i++) {
            String opsName = ops[i][0];
            String accntId = ops[i][1];
            if(opsName.equals("CREATE_ACCOUNT")) {
                System.out.println(app.createAccount(accntId, BigDecimal.ZERO));
            } else if(opsName.equals("DEPOSIT")) {
                BigDecimal amount = new BigDecimal(ops[i][2]);
                System.out.println(app.deposit(accntId, amount));
            } else if(opsName.equals("TRANSFER")) {
                String toAccntId = ops[i][2];
                BigDecimal amount = new BigDecimal(ops[i][3]);
                System.out.println(app.transfer(accntId, toAccntId, amount));
            } else if(opsName.equals("TOP_ACTIVITY")) {
                System.out.println(app.topNByTxnVolumes(Integer.parseInt(ops[i][1])));
            }
        }
    }
}
