package org.allincodec.java.companies.banksystem;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.InjectMocks;

import java.math.BigDecimal;

@ExtendWith(MockitoExtension.class)
public class BankingServiceTest {

    @InjectMocks
    private BankingService bankingService;

    // account success scenario

    @Test
    public void should_created_account_with_balance() {
        bankingService.createAccount("ID1",  new BigDecimal("1000"));
        BigDecimal balance = bankingService.getBalance("ID1");
        Assertions.assertEquals(new BigDecimal("1000"), balance);
    }

//    @Test
//    public void should_fail_create_account_with_negative_balance() {
//        RuntimeException exception = Assertions.assertThrows(IllegalArgumentException.class,
//                () -> bankingService.createAccount("ID2", new BigDecimal("-1")));
//
//        Assertions.assertEquals("Initial balance cannot be negative", exception.getMessage());
//    }


}
