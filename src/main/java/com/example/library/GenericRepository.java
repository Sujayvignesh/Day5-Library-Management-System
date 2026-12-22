
package com.example.library;

import java.util.*;

public class GenericRepository<T> {

    private final Map<Integer, T> items = new HashMap<>();
    private final Set<T> uniqueItems = new HashSet<>();

    public void add(int id, T item) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive.");
        }

        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        if (items.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate ID: " + id);
        }

        items.put(id, item);
        uniqueItems.add(item);
    }

    public T findById(int id) {
        return items.get(id);
    }

    public List<T> getAllSorted(Comparator<T> comparator) {
        List<T> sortedItems = new ArrayList<>(items.values());
        sortedItems.sort(comparator);
        return sortedItems;
    }

    public Set<T> getUniqueItems() {
        return new HashSet<>(uniqueItems);
    }

    public int size() {
        return items.size();
    }
}
