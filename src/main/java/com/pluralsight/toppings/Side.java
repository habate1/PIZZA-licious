package com.pluralsight.toppings;

import com.pluralsight.models.Size;

public class Side extends Topping {

    public Side(String name, boolean isExtra) {
        super(name, isExtra);
    }

    @Override
    public double getPrice(Size size) {
        return 0.0; // sides are included
    }
}