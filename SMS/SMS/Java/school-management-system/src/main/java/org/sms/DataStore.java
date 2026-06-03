package org.sms;

import java.util.HashSet;
import java.util.Set;

public class DataStore<T> {
    private Set<T> items;

    public DataStore() {
        items = new HashSet<>();
    }

    public void add(T item) {
        items.add(item);
    }

    public Set<T> getAll() {
        return new HashSet<>(items); // Return salinan
    }

    public boolean contains(T item) {
        return items.contains(item);
    }

    public int size() {
        return items.size();
    }
}
