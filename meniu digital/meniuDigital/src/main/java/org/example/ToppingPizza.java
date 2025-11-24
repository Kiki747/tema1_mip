package org.example;

public enum ToppingPizza {
    EXTRA_MOZZARELLA(5.0, true),
    CIUPERCI(4.0, true),
    MASLINE(3.0, true),
    PORUMB(3.0, true),
    SALAM(6.0, false),
    SUNCA(6.0, false);

    private final double pretSuplimentar;
    private final boolean vegetarian;

    ToppingPizza(double pretSuplimentar, boolean vegetarian) {
        this.pretSuplimentar = pretSuplimentar;
        this.vegetarian = vegetarian;
    }

    public double getPretSuplimentar() {
        return pretSuplimentar;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }
}
