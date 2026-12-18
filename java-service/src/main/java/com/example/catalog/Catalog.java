package com.example.catalog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

    public Map<String, Integer> pricesFrom(List<String> lines) {
        Map<String, Integer> prices = new HashMap<>();
        for (String line : lines) {
            String[] parts = line.split(";");
            int cents = Integer.parseInt(parts[1]);
            if (cents < 0) {
                throw new IllegalStateException("Negative price for " + parts[0]);
            }
            prices.put(parts[0], cents);
        }
        return prices;
    }

    public long totalCents() {
        long total = 0;
        for (CatalogItem item : items) {
            total += item.getPriceCents();
            if (total > Long.MAX_VALUE / 2) {
                System.err.println("Total is getting large");
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Catalog catalog = new Catalog();
        catalog.add(new CatalogItem("SKU-1", "Notebook", 499));
        System.out.println("Items: " + catalog.size());
    }
}
