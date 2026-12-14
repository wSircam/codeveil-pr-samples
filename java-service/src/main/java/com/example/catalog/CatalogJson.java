package com.example.catalog;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

public class CatalogJson {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().serializeNulls().create();

    static class ItemJson {
        @SerializedName("sku") String sku;
        @SerializedName("display_name") String name;
        @SerializedName("price_cents") long priceCents;
    }

    public List<CatalogItem> parse(String json) {
        try {
            Type type = new TypeToken<List<ItemJson>>() {}.getType();
            List<ItemJson> raw = GSON.fromJson(json, type);
            return raw.stream()
                    .map(item -> new CatalogItem(item.sku, item.name, item.priceCents))
                    .toList();
        } catch (JsonSyntaxException e) {
            return Collections.emptyList();
        }
    }

    public String write(List<CatalogItem> items) {
        return GSON.toJson(items);
    }
}
