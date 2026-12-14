package com.example.catalog;

import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;

public class PriceFeed {
    private final Catalog catalog;
    private final CompositeDisposable disposables = new CompositeDisposable();

    public PriceFeed(Catalog catalog) {
        this.catalog = catalog;
    }

    public Observable<Long> watch(String sku) {
        return Observable.interval(5, TimeUnit.SECONDS)
                .flatMapSingle(tick -> priceOf(sku))
                .subscribeOn(Schedulers.io());
    }

    private Single<Long> priceOf(String sku) {
        return Single.fromCallable(() -> catalog.find(sku).get().getPriceCents());
    }

    public void start(String sku) {
        disposables.add(watch(sku).subscribe(
                price -> System.out.println(sku + " = " + price),
                error -> { }));
    }
}
