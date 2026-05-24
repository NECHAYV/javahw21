package org.exemple.demoshopcart.model;


import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<Integer> itemIds;

    public Cart() {
        this.itemIds = new ArrayList<>();
    }

    public void addItems(List<Integer> ids) {
        itemIds.addAll(ids);
    }

    public List<Integer> getItems() {
        return new ArrayList<>(itemIds);
    }
}