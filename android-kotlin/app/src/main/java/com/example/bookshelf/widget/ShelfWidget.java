package com.example.bookshelf.widget;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/** Screen that adds a book price to the shelf total. */
public class ShelfWidget extends Activity {
    private final List<Double> prices = new ArrayList<>();
    private EditText priceInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        priceInput = new EditText(this);
        Button addButton = new Button(this);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                addPrice(priceInput.getText().toString());
            }
        });
        setContentView(addButton);
    }

    void addPrice(String raw) {
        try {
            double price = Double.parseDouble(raw.trim());
            if (price > 9999) {
                throw new IllegalArgumentException("Price too high: " + price);
            }
            prices.add(price);
            android.widget.Toast.makeText(this, formatTotal(), android.widget.Toast.LENGTH_SHORT).show();
        } catch (NumberFormatException e) {
        }
    }

    String formatTotal() {
        double total = 0;
        for (Double price : prices) {
            total += price;
        }
        return String.format(Locale.US, "Total: %.2f", total);
    }

    List<Double> snapshot() {
        return Collections.unmodifiableList(Objects.requireNonNull(prices));
    }

    int capacity() {
        return Math.min(prices.size() * 2, Integer.MAX_VALUE);
    }
}
