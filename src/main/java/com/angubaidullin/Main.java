package com.angubaidullin;

import com.angubaidullin.config.Config;
import com.angubaidullin.config.StatsType;
import com.angubaidullin.model.Type;
import com.angubaidullin.stats.Statistics;
import com.angubaidullin.writer.DataWriter;
import com.angubaidullin.writer.FloatWriter;
import com.angubaidullin.writer.IntegerWriter;
import com.angubaidullin.writer.StringWriter;

import java.io.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Config config = parseArgs(args);
        if (config == null) {
            return; // Error already printed
        }
        List<String> inputFiles = config.getInputFiles();
        if (inputFiles.isEmpty()) {
            System.err.println("No input files provided.");
            return;
        }

        Map<Type, DataWriter> writers = new HashMap<>();

        for (String inputFile : inputFiles) {
            try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    Type type = classify(line);
                    DataWriter writer = writers.computeIfAbsent(type, t -> createWriter(t, config));
                    writer.write(line);
                }
            } catch (IOException e) {
                System.err.println("Error reading file " + inputFile + ": " + e.getMessage());
                // Continue with next files
            }
        }

        StatsType statsType = config.getStatsType();
        for (DataWriter writer : writers.values()) {
            if (statsType != StatsType.NONE) {
                System.out.println(writer.getType().getName() + ":");
                Statistics stats = writer.getStatistics();
                if (statsType == StatsType.SHORT) {
                    System.out.println(stats.getShortStats());
                } else {
                    System.out.println(stats.getFullStats());
                }
            }
            writer.close();
        }
    }

    private static Config parseArgs(String[] args) {
        Config config = new Config();
        List<String> inputFiles = new ArrayList<>();
        StatsType statsType = StatsType.NONE;
        int i = 0;
        while (i < args.length) {
            if (args[i].startsWith("-")) {
                switch (args[i]) {
                    case "-o":
                        if (i + 1 >= args.length) {
                            System.err.println("Missing argument for -o");
                            return null;
                        }
                        config.setOutputPath(args[++i]);
                        break;
                    case "-p":
                        if (i + 1 >= args.length) {
                            System.err.println("Missing argument for -p");
                            return null;
                        }
                        config.setPrefix(args[++i]);
                        break;
                    case "-a":
                        config.setAppend(true);
                        break;
                    case "-s":
                        if (statsType == StatsType.FULL) {
                            System.err.println("Cannot specify both -s and -f. Using last specified.");
                        }
                        statsType = StatsType.SHORT;
                        break;
                    case "-f":
                        if (statsType == StatsType.SHORT) {
                            System.err.println("Cannot specify both -s and -f. Using last specified.");
                        }
                        statsType = StatsType.FULL;
                        break;
                    default:
                        System.err.println("Unknown option: " + args[i]);
                        return null;
                }
            } else {
                inputFiles.add(args[i]);
            }
            i++;
        }
        config.setStatsType(statsType);
        config.setInputFiles(inputFiles);
        return config;
    }

    private static Type classify(String line) {
        try {
            new BigInteger(line);
            return Type.INTEGER;
        } catch (NumberFormatException e) {
            // Not integer
        }
        try {
            new BigDecimal(line);
            return Type.FLOAT;
        } catch (NumberFormatException e) {
            // Not float
        }
        return Type.STRING;
    }

    private static DataWriter createWriter(Type type, Config config) {
        String path = config.getOutputPath() + File.separator + config.getPrefix() + type.getFileName();
        boolean append = config.isAppend();
        switch (type) {
            case INTEGER:
                return new IntegerWriter(path, append);
            case FLOAT:
                return new FloatWriter(path, append);
            case STRING:
                return new StringWriter(path, append);
            default:
                throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}