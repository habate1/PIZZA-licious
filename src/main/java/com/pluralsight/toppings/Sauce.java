package com.pluralsight.toppings;

import com.pluralsight.models.Size;

public class Sauce extends Topping{

    public Sauce(String name, boolean isExtra) {
        super(name, isExtra);

    }

    @Override
    public double getPrice(Size size) {
        return 0;
    }


}
