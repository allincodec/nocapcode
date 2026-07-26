package org.allincodec.java.companies.wise;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Instant Runoff Voting (Ranked-Choice Voting)
 *
 * <h2>Problem Statement</h2>
 * Given a list of ballots, where each ballot is a ranked list of candidates from most
 * to least preferred, determine the winner using instant-runoff voting: repeatedly
 * find the candidate with the most last-place votes across all ballots and eliminate
 * them from every ballot, until only one candidate remains on every ballot. Two
 * implementations are provided with different underlying data structures for
 * tracking each ballot's current least-favorite candidate.
 *
 * <h3>Example</h3>
 * <pre>
 * ballots = [[MICKEY,PLUTO,DONALD], [DONALD,MICKEY,PLUTO], [DONALD,MICKEY,PLUTO]]
 * -> winner after eliminating the least-preferred candidate each round
 * </pre>
 */
public class InstantRunoffVoting {

    public enum Candidate {
        MICKEY, DONALD, PLUTO
    }

    public Candidate FindWinnerJavaWay(List<List<Candidate>> ballots) {
        Candidate candidate = null;

        List<List<Candidate>> mutableBallots = ballots.stream()
                .map(ArrayList::new)
                .collect(Collectors.toList());

        while(true) {
            Map<Candidate, Integer> candidateRankMap = new HashMap<>();
            for(List<Candidate> candidates: ballots) {
                int leastFavIndex = mutableBallots.getFirst().size()-1;
                candidateRankMap.merge(candidates.get(leastFavIndex), 1, Integer::sum);
            }

            Optional<Map.Entry<Candidate, Integer>> candidateRemovedMayBe = candidateRankMap.entrySet().stream()
                    .max(Comparator.comparingInt(Map.Entry::getValue));

            if(candidateRemovedMayBe.isPresent()) {
                mutableBallots = updateList(candidateRemovedMayBe.get().getKey(), mutableBallots);
            }
            if(mutableBallots.getFirst().size() == 1) {
                candidate = mutableBallots.getFirst().getFirst();
                break;
            }
        }

        return candidate;
    }

    public List<List<Candidate>> updateList(final Candidate candidate, List<List<Candidate>> ballots) {
        return ballots.stream()
                .map(ballot -> ballot.stream()
                        .filter(c -> !c.equals(candidate))
                        .collect(Collectors.toList()))
                .filter(ballot -> !ballot.isEmpty())
                .collect(Collectors.toList());
    }

    public Candidate findWinner(List<List<Candidate>> ballots) {
        Candidate candidate = null;
        List<TreeSet<Object[]>> list = new ArrayList<>();
        List<Map<String, Object[]>> nameLookups = new ArrayList<>();

        // O(m * n log n) - build TreeSet + name lookup map per ballot
        Comparator<Object[]> byIndexDesc = Comparator.comparingInt((Object[] obj) -> (int) obj[1]).reversed();
        for (List<Candidate> candidates : ballots) {
            TreeSet<Object[]> rankMapper = new TreeSet<>(byIndexDesc);
            Map<String, Object[]> nameLookup = new HashMap<>();
            for (int i = 0; i < candidates.size(); i++) {
                Object[] entry = new Object[]{candidates.get(i).name(), i};
                rankMapper.add(entry);
                nameLookup.put(candidates.get(i).name(), entry);
            }
            list.add(rankMapper);
            nameLookups.add(nameLookup);
        }

        TreeSet<Object[]> firstSet = list.getFirst();
        // O(n) rounds
        while (firstSet.size() > 1) {
            // O(m) - peek top (least favourite) of each ballot
            Map<String, Integer> map = new HashMap<>();
            for (TreeSet<Object[]> ts : list) {
                Object[] obj = ts.first();
                map.merge(obj[0].toString(), 1, Integer::sum);
            }

            // O(n) - find candidate with most last-place votes
            String candidateToRemove = map.entrySet().stream()
                    .max(Comparator.comparingInt(Map.Entry::getValue))
                    .map(Map.Entry::getKey)
                    .orElse(null);

            // O(m log n) - name lookup O(1) + TreeSet remove O(log n) per ballot
            if (candidateToRemove != null) {
                for (int i = 0; i < list.size(); i++) {
                    Object[] entry = nameLookups.get(i).remove(candidateToRemove);
                    if (entry != null) {
                        list.get(i).remove(entry); // O(log n)
                    }
                }
            }
        }

        if (firstSet.size() == 1) {
            candidate = Candidate.valueOf(firstSet.first()[0].toString());
        }

        return candidate;
    }


    public static void main(String[] args) {
        List<List<Candidate>> ballots = new ArrayList<>();
        ballots.add(List.of(Candidate.MICKEY, Candidate.PLUTO, Candidate.DONALD));
        ballots.add(List.of(Candidate.DONALD, Candidate.MICKEY, Candidate.PLUTO));
        ballots.add(List.of(Candidate.DONALD, Candidate.MICKEY, Candidate.PLUTO));

        InstantRunoffVoting instantRunoffVoting = new InstantRunoffVoting();
        System.out.println(instantRunoffVoting.findWinner(ballots));
        System.out.println(instantRunoffVoting.FindWinnerJavaWay(ballots));
    }
}
