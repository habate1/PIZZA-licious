package com.pluralsight.models;

import com.pluralsight.toppings.Topping;

import java.util.ArrayList;
import java.util.List;

public class Pizza implements MenuItem{
    private Size size;
    private Crust crust;
    private List<Topping> toppings;

    // constructor
    // every pizza contains size + crust. can add optional toppings
    public Pizza(Size size, Crust crust) {
        this.size = size;
        this.crust = crust;
        this.toppings = new ArrayList<>();
    }

    private String name = "Custom";

    // constructor for signature pizzas
    public Pizza(String name, Size size, Crust crust) {
        this(size, crust);   // reuses the first constructor
        this.name = name;
    }
    // Lets other classes read the list (used by the signature pizza screen)
    public List<Topping> getToppings() {
        return toppings;
    }

    // removes one topping from the pizza
    public void removeTopping(Topping t) {
        toppings.remove(t);
    }

    // adds toppings - meat, cheese, reg topping, or sauce
    public void addTopping(Topping t) {
        this.toppings.add(t);
    }

    // getter
    public Size getSize() {
        return size;
    }


    // base price for the size, plus each topping
    @Override
    public double getPrice() {
        // base price by size (8.50 / 12.00 / 16.50) plus each topping's getPrice(size)
        double total;
        switch (size) {
            case PERSONAL -> total = 8.50;
            case MEDIUM -> total = 12.00;
            default -> total = 16.50;
        }
        for (Topping t : toppings) {
            total += t.getPrice(size);
        }
        return total;
    }

    // text for the order summary and receipt
    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();
        // name of pizza in front now
        sb.append(name).append(": ").append(size).append(" pizza, ").append(crust.getDescription());
        //sb.append(size).append(" pizza, ").append(crust.getDescription());
        for (Topping t : toppings) {
            sb.append("\n   - ").append(t.getName());
        }
        return sb.toString();
    }

}
