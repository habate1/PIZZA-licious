package com.pluralsight.models;

public class Pizza implements MenuItem{
    /*
    Fields: List<Topping> toppings (create the list in the constructor)
    addTopping(Topping t)
    getDescription(): size, crust, stuffed or not, and every topping, one per line
     */
    Size size;
    Crust crust;

    public Pizza(Size size, Crust crust) {
        this.size = size;
        this.crust = crust;
    }

    //public static void addTopping(Topping t) {

    //}


    public void setSize(Size size) {
        this.size = size;
    }

    //List<Topping> toppingList;
    @Override
    public double getPrice() {
        // base price by size (8.50 / 12.00 / 16.50) plus each topping's getPrice(size)
        if (size.equals("S")) {
            return 8.50;

        } else if (size.equals("M")) {
            return 12.00;

        } else {
            return 16.50;

        }
    }

    @Override
    public void getDescription() {

    }
}
