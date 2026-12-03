package com.pluralsight.models;

public class Crust implements MenuItem{
    /*
    Optional later: make type an enum like you did with Size.
     */
    String thin, regular, thick, cauliflower;
    boolean stuffed;

    public Crust(String thin, String regular, String thick, String cauliflower, boolean stuffed) {
        this.thin = thin;
        this.regular = regular;
        this.thick = thick;
        this.cauliflower = cauliflower;
        this.stuffed = stuffed;
    }
    public Crust(String thin, boolean stuffed) {
        this.thin = thin;
        this.stuffed = stuffed;
    }

    public String getThin() {
        return thin;
    }

    public String getRegular() {
        return regular;
    }

    public String getThick() {
        return thick;
    }

    public String getCauliflower() {
        return cauliflower;
    }

    public boolean isStuffed() {
        return stuffed;
    }

    @Override
    public double getPrice() {
        return 0;
    }

    @Override
    public String getDescription() {

        return null;
    }
}
