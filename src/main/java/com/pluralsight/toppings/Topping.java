package com.pluralsight.toppings;

import com.pluralsight.models.Size;

public abstract class Topping {
    private final String name;
    private final boolean isExtra;

    public Topping(String name, boolean isExtra) {
        this.name = name;
        this.isExtra = isExtra;
    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return isExtra;
    }

    public abstract double getPrice(Size size);
}
