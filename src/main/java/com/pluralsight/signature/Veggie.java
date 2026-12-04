package com.pluralsight.signature;

import com.pluralsight.models.*;
import com.pluralsight.toppings.*;

public class Veggie extends Pizza {
    public Veggie() {
        super("Veggie", Size.PERSONAL, new Crust("regular", false));
        addTopping(new RegularTopping("bell peppers", false));
        addTopping(new RegularTopping("spinach", false));
        addTopping(new RegularTopping("olives", false));
        addTopping(new RegularTopping("onions", false));
        addTopping(new Sauce("marinara", false));
        addTopping(new Cheese("mozzarella", false));
    }
}
