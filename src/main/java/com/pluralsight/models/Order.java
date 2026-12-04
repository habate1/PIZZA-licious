package com.pluralsight.models;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<MenuItem> items = new ArrayList<>();

    public void add(MenuItem item) {
        items.add(item);
    }

    // Loops over all items and adds up total price
    public double getTotal() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }
    // Builds the text shown at checkout and saved to the receipt file:
    // one line per item, then the total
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

    // returns true if the order has at least one pizza
    public boolean hasPizza() {
        for (MenuItem item : items) {
            if (item instanceof Pizza) {
                return true;
            }
        }
        return false;
    }

    // to  block empty orders in checkout
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // lets other classes read the items
    public List<MenuItem> getItems() {
        return items;
    }

}
