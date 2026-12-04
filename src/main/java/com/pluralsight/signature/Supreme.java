package com.pluralsight.signature;

import com.pluralsight.models.*;
import com.pluralsight.toppings.*;

public class Supreme extends Pizza {
    public Supreme() {
        // call the Pizza constructor: menu name, default size, and a thick crust
        super("Supreme", Size.LARGE, new Crust("thick", false));

        // Add every meat topping by looping through the list of names
        for (String m : new String[]{"pepperoni", "sausage", "ham", "bacon", "chicken", "meatball"}) {
            addTopping(new Meat(m, false));
        }

        // add every cheese
        for (String c : new String[]{"mozzarella", "parmesan", "ricotta", "goat cheese", "feta"}) {
            addTopping(new Cheese(c, false));
        }

        //add reg toppings
        for (String r : new String[]{"onions", "mushrooms", "bell peppers", "olives", "tomatoes",
                "spinach", "basil", "pineapple", "anchovies"}) {
            addTopping(new RegularTopping(r, false));
        }

        // add every sauce
        for (String s : new String[]{"marinara", "alfredo", "pesto", "bbq", "buffalo", "olive oil"}) {
            addTopping(new Sauce(s, false));
        }
        // add side options
        addTopping(new Side("red pepper", false));
        addTopping(new Side("parmesan", false));
    }
}
