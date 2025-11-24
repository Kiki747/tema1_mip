package org.example;

import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

public final class PizzaBuilder {

    private final String numeBaza;
    private final double pretBaza;
    private final int gramajBaza;
    private final CategorieProdus categorie;

    private TipBlat blat;
    private TipSos sos;
    private final EnumSet<ToppingPizza> toppinguri = EnumSet.noneOf(ToppingPizza.class);

    public PizzaBuilder(String numeBaza,
                        double pretBaza,
                        int gramajBaza,
                        CategorieProdus categorie) {
        this.numeBaza = Objects.requireNonNull(numeBaza);
        this.pretBaza = pretBaza;
        this.gramajBaza = gramajBaza;
        this.categorie = Objects.requireNonNull(categorie);
    }

    public PizzaBuilder blat(TipBlat blat) {
        this.blat = Objects.requireNonNull(blat);
        return this;
    }

    public PizzaBuilder sos(TipSos sos) {
        this.sos = Objects.requireNonNull(sos);
        return this;
    }

    public PizzaBuilder adaugaTopping(ToppingPizza topping) {
        this.toppinguri.add(Objects.requireNonNull(topping));
        return this;
    }

    /** adaugare mai multe toppinguri o data */
    public PizzaBuilder adaugaToppinguri(Set<ToppingPizza> toppinguri) {
        this.toppinguri.addAll(toppinguri);
        return this;
    }

    public Mancare build() {
        if (blat == null) {
            throw new IllegalStateException("Trebuie ales tipul de blat pentru pizza.");
        }
        if (sos == null) {
            throw new IllegalStateException("Trebuie ales tipul de sos pentru pizza.");
        }

        // calcul pret: baza + suma toppingurilor
        double pretFinal = pretBaza;
        for (ToppingPizza t : toppinguri) {
            pretFinal += t.getPretSuplimentar();
        }

        // vegetarian doar daca toate toppingurile sunt vegetariene
        boolean vegetarian = toppinguri.stream().allMatch(ToppingPizza::isVegetarian);

        // nume final
        StringBuilder numeFinal = new StringBuilder();
        numeFinal.append(numeBaza)
                .append(" [")
                .append(blat).append(", ").append(sos);

        if (!toppinguri.isEmpty()) {
            numeFinal.append(", toppinguri: ");
            boolean first = true;
            for (ToppingPizza t : toppinguri) {
                if (!first) numeFinal.append(", ");
                numeFinal.append(t.name().toLowerCase());
                first = false;
            }
        }
        numeFinal.append("]");

        return new Mancare(
                numeFinal.toString(),
                pretFinal,
                gramajBaza,
                vegetarian,
                categorie,
                "pizza"
        );
    }
}
