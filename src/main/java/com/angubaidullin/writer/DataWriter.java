package com.angubaidullin.writer;

import com.angubaidullin.model.Type;
import com.angubaidullin.stats.Statistics;

public interface DataWriter {
    void write(String line);
    void close();
    Statistics getStatistics();
    Type getType();
}