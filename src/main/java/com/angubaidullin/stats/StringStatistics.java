package com.angubaidullin.stats;

public class StringStatistics implements Statistics<String> {
    private int minLength = Integer.MAX_VALUE;
    private int maxLength = 0;
    private int count = 0;

    @Override
    public void add(String value) {
        int length = value.length();
        if (length < minLength) {
            minLength = length;
        }
        if (length > maxLength) {
            maxLength = length;
        }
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
        return "count: " + count + "\n" +
                "shortest length: " + minLength + "\n" +
                "longest length: " + maxLength;
    }
}