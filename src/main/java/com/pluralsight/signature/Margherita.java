package com.pluralsight.signature;

import com.pluralsight.models.*;
import com.pluralsight.toppings.*;

public class Margherita extends Pizza {
    public Margherita() {
        // call the Pizza constructor: name, default size, and a regular crust
        super("Margherita", Size.MEDIUM, new Crust("regular", false));

        addTopping(new Cheese("mozzarella", false)); // add cheese
        // add reg toppings
        addTopping(new RegularTopping("tomatoes", false));
        addTopping(new RegularTopping("basil", false));
        // add sauces
        addTopping(new Sauce("marinara", false));
        addTopping(new Sauce("olive oil", false));
    }
}
