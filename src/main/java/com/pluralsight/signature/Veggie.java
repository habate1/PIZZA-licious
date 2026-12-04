package com.pluralsight.signature;

import com.pluralsight.models.*;
import com.pluralsight.toppings.*;

public class Veggie extends Pizza {
    public Veggie() {
        // call pizza constructor
        super("Veggie", Size.PERSONAL, new Crust("regular", false));
        // add regular veggie toppings
        addTopping(new RegularTopping("bell peppers", false));
        addTopping(new RegularTopping("spinach", false));
        addTopping(new RegularTopping("olives", false));
        addTopping(new RegularTopping("onions", false));

        // add sauce
        addTopping(new Sauce("marinara", false));

        // add cheese
        addTopping(new Cheese("mozzarella", false));
    }
}
