package com.pluralsight.signature;

import com.pluralsight.models.*;
import com.pluralsight.toppings.*;

public class Margherita extends Pizza {
    public Margherita() {
        super("Margherita", Size.MEDIUM, new Crust("regular", false));
        addTopping(new Cheese("mozzarella", false));
        addTopping(new RegularTopping("tomatoes", false));
        addTopping(new RegularTopping("basil", false));
        addTopping(new Sauce("marinara", false));
        addTopping(new Sauce("olive oil", false));
    }
}
