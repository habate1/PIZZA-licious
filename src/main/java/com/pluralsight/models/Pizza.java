package com.pluralsight.models;

import com.pluralsight.toppings.Topping;

import java.util.ArrayList;
import java.util.List;

public class Pizza implements MenuItem{
    /*
    Fields: List<Topping> toppings (create the list in the constructor)
    addTopping(Topping t)
    getDescription(): size, crust, stuffed or not, and every topping, one per line
     */
    Size size;
    Crust crust;

    public Pizza(Size size, Crust crust) {
        this.size = size;
        this.crust = crust;
        this.toppings = new ArrayList<>();
    }

    List<Topping> toppings;

    public void addTopping(Topping t) {
        this.toppings.add(t);
    }


    public void setSize(Size size) {
        this.size = size;
    }

    @Override
    public double getPrice() {
        // base price by size (8.50 / 12.00 / 16.50) plus each topping's getPrice(size)
        double base;
        switch (size) {
            case PERSONAL -> base = 8.50;
            case MEDIUM -> base = 12.00;
            default -> base = 16.50;
        }
        for (Topping t : toppings) {
            base += t.getPrice(size);
        }
        return base;
    }

    @Override
    public String getDescription() {

        return null;
    }
}
