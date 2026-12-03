package com.pluralsight.toppings;

import com.pluralsight.models.Size;

public class Sauce extends Topping{

    public Sauce(String name, boolean isExtra) {
        super(name, isExtra);

    }
    /*
    marinara
    - alfredo
    - pesto
    - bbq
    - buffalo
    - olive oil
     */
    Sauce marinara = new Sauce("marinara", false);
    Sauce alfredo = new Sauce("alfredo", false);
    Sauce pesto = new Sauce("pesto", false);
    Sauce bbq = new Sauce("bbq", false);
    Sauce buffalo = new Sauce("Buffalo", false);
    Sauce oliveOil = new Sauce("olive oil", false);



    @Override
    public double getPrice(Size size) {
        return 0;
    }


}
