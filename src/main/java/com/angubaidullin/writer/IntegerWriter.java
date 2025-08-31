package com.angubaidullin.writer;

import com.angubaidullin.model.Type;
import com.angubaidullin.stats.IntegerStatistics;
import com.angubaidullin.stats.Statistics;

import java.math.BigInteger;

public class IntegerWriter extends AbstractDataWriter<BigInteger> {
    public IntegerWriter(String path, boolean append) {
        super(path, append, Type.INTEGER);
    }

    @Override
    protected BigInteger parse(String line) {
        return new BigInteger(line);
    }

    @Override
    protected Statistics<BigInteger> createStatistics() {
        return new IntegerStatistics();
    }
}