package com.example.catalog.model;

public record CatalogItem(String sku, String name, long priceCents) {
    public CatalogItem {
        if (priceCents < 0) {
            throw new IllegalArgumentException("price");
        }
    }
}
