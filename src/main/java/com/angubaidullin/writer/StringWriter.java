package com.angubaidullin.writer;

import com.angubaidullin.model.Type;
import com.angubaidullin.stats.Statistics;
import com.angubaidullin.stats.StringStatistics;

public class StringWriter extends AbstractDataWriter<String> {
    public StringWriter(String path, boolean append) {
        super(path, append, Type.STRING);
    }

    @Override
    protected String parse(String line) {
        return line;
    }

    @Override
    protected Statistics<String> createStatistics() {
        return new StringStatistics();
    }
}