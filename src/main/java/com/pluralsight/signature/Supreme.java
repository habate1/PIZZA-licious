package com.pluralsight.signature;

import com.pluralsight.models.*;
import com.pluralsight.toppings.*;

public class Supreme extends Pizza {
    public Supreme() {
        super("The Works", Size.LARGE, new Crust("thick", false));

        for (String m : new String[]{"pepperoni", "sausage", "ham", "bacon", "chicken", "meatball"}) {
            addTopping(new Meat(m, false));
        }
        for (String c : new String[]{"mozzarella", "parmesan", "ricotta", "goat cheese", "feta"}) {
            addTopping(new Cheese(c, false));
        }
        for (String r : new String[]{"onions", "mushrooms", "bell peppers", "olives", "tomatoes",
                "spinach", "basil", "pineapple", "anchovies"}) {
            addTopping(new RegularTopping(r, false));
        }
        for (String s : new String[]{"marinara", "alfredo", "pesto", "bbq", "buffalo", "olive oil"}) {
            addTopping(new Sauce(s, false));
        }
        addTopping(new Side("red pepper", false));
        addTopping(new Side("parmesan", false));
    }
}
