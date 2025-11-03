package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class FixedList<T> {

    private List<T> items;
    private int maxSize;
    public FixedList(int maxSize) {
        this.maxSize = maxSize;
        this.items = new ArrayList<>();
    }

    public void add(T item) {
        if (items.size() >= maxSize) {
            System.out.println("Cannot add item: list already contains the maximum of " + maxSize + " items.");
        } else {
            items.add(item);
            System.out.println("Item Added: " + item);
        }
    }

    public List<T> getItems() {
        return items;
    }
}
