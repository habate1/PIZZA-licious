package com.pluralsight.toppings;

import com.pluralsight.models.Size;

public class Cheese extends Topping{
    public Cheese(String name, boolean isExtra) {
        super(name, isExtra);
    }

    @Override
    public double getPrice(Size size) {
        double price = 0;
        switch (size) {
            case PERSONAL -> price = 0.75;
            case MEDIUM   -> price = 1.50;
            case LARGE    -> price = 2.25;
        }
        return price;
    }
}
