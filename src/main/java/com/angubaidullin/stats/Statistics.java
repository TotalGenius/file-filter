package com.angubaidullin.stats;

public interface Statistics<T> {
    void add(T value);
    int getCount();
    String getShortStats();
    String getFullStats();
}
