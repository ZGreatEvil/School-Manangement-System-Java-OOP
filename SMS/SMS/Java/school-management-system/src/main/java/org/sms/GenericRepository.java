package org.sms;

import java.util.*;
public class GenericRepository<T extends Entity> {
    private List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public T getById(String id) {
        return items.stream().filter(i -> i.getId().equals(id)).findFirst().orElse(null);
    }

    public void update(T item) {
        T existing = getById(item.getId());
        if (existing != null) {
            int index = items.indexOf(existing);
            items.set(index, item);
        }
    }

    public void remove(String id) {
        T item = getById(id);
        if (item != null) {
            items.remove(item);
        }
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }
}
