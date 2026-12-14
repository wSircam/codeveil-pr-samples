package com.example.catalog;

import io.realm.Realm;
import io.realm.RealmConfiguration;
import io.realm.RealmObject;
import io.realm.RealmResults;
import io.realm.annotations.PrimaryKey;

public class CatalogStore {

    public static class StoredItem extends RealmObject {
        @PrimaryKey
        public String sku;
        public String name;
        public long priceCents;
    }

    private final RealmConfiguration config = new RealmConfiguration.Builder()
            .name("catalog.realm")
            .schemaVersion(3)
            .deleteRealmIfMigrationNeeded()
            .build();

    public void save(CatalogItem item) {
        Realm realm = Realm.getInstance(config);
        realm.executeTransaction(r -> {
            StoredItem stored = r.createObject(StoredItem.class, item.getSku());
            stored.name = item.getName();
            stored.priceCents = item.getPriceCents();
        });
    }

    public long countCheaperThan(long cents) {
        try (Realm realm = Realm.getInstance(config)) {
            RealmResults<StoredItem> results = realm.where(StoredItem.class)
                    .lessThan("priceCents", cents)
                    .findAll();
            return results.size();
        }
    }
}
