package com.angubaidullin.writer;

import com.angubaidullin.model.Type;
import com.angubaidullin.stats.FloatStatistics;
import com.angubaidullin.stats.Statistics;

import java.math.BigDecimal;

public class FloatWriter extends AbstractDataWriter<BigDecimal> {
    public FloatWriter(String path, boolean append) {
        super(path, append, Type.FLOAT);
    }

    @Override
    protected BigDecimal parse(String line) {
        return new BigDecimal(line);
    }

    @Override
    protected Statistics<BigDecimal> createStatistics() {
        return new FloatStatistics();
    }
}