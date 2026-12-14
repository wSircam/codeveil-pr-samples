package com.example.catalog;

public final class CatalogItem {
    private final String sku;
    private final String name;
    private final long priceCents;

    public CatalogItem(String sku, String name, long priceCents) {
        this.sku = sku;
        this.name = name;
        this.priceCents = priceCents;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public long getPriceCents() {
        return priceCents;
    }
}
