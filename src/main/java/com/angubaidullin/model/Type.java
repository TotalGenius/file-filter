package com.angubaidullin.model;

public enum Type {
    INTEGER("Integers", "integers.txt"),
    FLOAT("Floats", "floats.txt"),
    STRING("Strings", "strings.txt");

    private final String name;
    private final String fileName;

    Type(String name, String fileName) {
        this.name = name;
        this.fileName = fileName;
    }

    public String getName() {
        return name;
    }

    public String getFileName() {
        return fileName;
    }
}