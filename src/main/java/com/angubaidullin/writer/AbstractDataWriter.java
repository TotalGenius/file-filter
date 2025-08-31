package com.angubaidullin.writer;

import com.angubaidullin.model.Type;
import com.angubaidullin.stats.Statistics;

import java.io.*;

public abstract class AbstractDataWriter<T> implements DataWriter {
    protected final String path;
    protected final boolean append;
    protected BufferedWriter writer = null;
    protected final Statistics<T> statistics;
    protected final Type type;

    protected AbstractDataWriter(String path, boolean append, Type type) {
        this.path = path;
        this.append = append;
        this.statistics = createStatistics();
        this.type = type;
    }

    @Override
    public void write(String line) {
        try {
            if (writer == null) {
                File file = new File(path);
                if (file.getParentFile() != null) {
                    file.getParentFile().mkdirs();
                }
                writer = new BufferedWriter(new FileWriter(file, append));
            }
            T value = parse(line);
            statistics.add(value);
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error writing to " + path + ": " + e.getMessage());
            // Continue, but may accumulate errors
        } catch (NumberFormatException e) {
            System.err.println("Error parsing line '" + line + "' for file " + path + ": " + e.getMessage());
        }
    }

    @Override
    public void close() {
        if (writer != null) {
            try {
                writer.close();
            } catch (IOException e) {
                System.err.println("Error closing file " + path + ": " + e.getMessage());
            }
        }
    }

    @Override
    public Statistics getStatistics() {
        return statistics;
    }

    @Override
    public Type getType() {
        return type;
    }

    protected abstract T parse(String line);

    protected abstract Statistics<T> createStatistics();
}