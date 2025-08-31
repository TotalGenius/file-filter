package com.angubaidullin.stats;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public class IntegerStatistics implements Statistics<BigInteger> {
    private BigInteger min = null;
    private BigInteger max = null;
    private BigInteger sum = BigInteger.ZERO;
    private int count = 0;

    @Override
    public void add(BigInteger value) {
        if (count == 0) {
            min = max = value;
        } else {
            if (value.compareTo(min) < 0) {
                min = value;
            }
            if (value.compareTo(max) > 0) {
                max = value;
            }
        }
        sum = sum.add(value);
        count++;
    }

    @Override
    public int getCount() {
        return count;
    }

    @Override
    public String getShortStats() {
        return "count: " + count;
    }

    @Override
    public String getFullStats() {
        if (count == 0) {
            return "";
        }
        BigDecimal avg = new BigDecimal(sum).divide(BigDecimal.valueOf(count), 10, RoundingMode.HALF_UP);
        return "count: " + count + "\n" +
                "min: " + min + "\n" +
                "max: " + max + "\n" +
                "sum: " + sum + "\n" +
                "average: " + avg;
    }
}