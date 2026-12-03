package com.pluralsight.models;

import java.util.ArrayList;
import java.util.List;

public class Order {
    /*
    Fields: List<MenuItem> items (starts empty)
    add(MenuItem item)
    getTotal(): loop over the items and add up getPrice()
    getSummary(): build a String with each item's description and price, plus the total
    hasPizza() or similar, for the "0 pizzas means you need knots or a drink" rule (later)
    Optional: isEmpty() or getItems()
     */
    List<MenuItem> items = new ArrayList<>();

    public void add(MenuItem item) {
        items.add(item);
    }

    public double getTotal() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }
    public String getSummary() {
        StringBuilder summary = new StringBuilder();

        for (MenuItem item : items) {
            summary.append(item.getDescription())
                    .append(" - $")
                    .append(String.format("%.2f", item.getPrice()))
                    .append("\n");
        }

        summary.append("Total: $").append(String.format("%.2f", getTotal()));
        return summary.toString();
    }
    public void hasPizza() {

    }
    // optional
    public boolean isEmpty() {

        return false;
    }
    // optional
    public void getItems() {

    }

}
