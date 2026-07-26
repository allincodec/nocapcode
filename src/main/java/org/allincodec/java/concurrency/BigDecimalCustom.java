package org.allincodec.java.concurrency;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimalCustom {

    /**
     * BigDecimal is immutable, so every operation creates a new instance.
     * It is recommended to use the String constructor to avoid precision issues.
     * BigDecimal is not thread-safe, so it should be used with care in concurrent environments.
     * BigDecimal is slower than primitive types, so it should be used only when necessary.
     * BigDecimal is useful for financial calculations where precision is important.
     */

    public static BigDecimal fromLong(long value) {
        return BigDecimal.valueOf(value);
    }

    public static BigDecimal add(double a, double b) {
       // precision till 7 places
         BigDecimal bdA = BigDecimal.valueOf(a);
          BigDecimal bdB = BigDecimal.valueOf(b);
          return bdA.add(bdB).setScale(7, RoundingMode.HALF_UP);
    }

    public static void main(String[] args) {
        BigDecimal amount = new BigDecimal("100");
        BigDecimal share = amount.divide(
                BigDecimal.valueOf(3),
                2,                        // scale — 2 decimal places
                RoundingMode.HALF_UP      // rounding strategy
        );

        System.out.println((int) '0' - 48);
    }
}
