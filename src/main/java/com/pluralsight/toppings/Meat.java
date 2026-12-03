package com.pluralsight.toppings;

import com.pluralsight.models.Size;

public class Meat extends Topping{

    public Meat(String name, boolean isExtra) {
        super(name, isExtra);
    }

    @Override
    public double getPrice(Size size) {
        double price = 0;
        switch (size) {
            case PERSONAL -> price = 1.00;
            case MEDIUM   -> price = 2.00;
            case LARGE    -> price = 3.00;
        }
        if (isExtra()) {
            switch (size) {
                case PERSONAL -> price += 0.50;
                case MEDIUM   -> price += 1.00;
                case LARGE    -> price += 1.50;
            }
        }
        return price;
    }
}
