package com.example.catalog;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Catalog {
    private final List<CatalogItem> items = new ArrayList<>();

    public void add(CatalogItem item) {
        items.add(item);
    }

    public Optional<CatalogItem> find(String sku) {
        return items.stream().filter(item -> item.getSku().equals(sku)).findFirst();
    }

    public int size() {
        return items.size();
    }

    public static void main(String[] args) {
        Catalog catalog = new Catalog();
        catalog.add(new CatalogItem("SKU-1", "Notebook", 499));
        System.out.println("Items: " + catalog.size());
    }
}
