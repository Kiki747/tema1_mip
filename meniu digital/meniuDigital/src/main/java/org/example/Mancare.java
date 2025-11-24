package org.example;

import java.util.Set;

public final class Mancare extends Produs {
    private final int gramaj;
    private final boolean vegetarian;
    private final Set<String> tags;

    public Mancare(String nume,
                   double pret,
                   int gramaj,
                   boolean vegetarian,
                   CategorieProdus categorie,
                   String... tags) {
        super(nume, pret, categorie);
        this.gramaj = gramaj;
        this.vegetarian = vegetarian;
        this.tags = Set.of(tags);
    }

    public int getGramaj() {
        return gramaj;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }

    @Override
    public String cantitateSpecifica() {
        return "Gramaj: " + gramaj + "g";
    }

    @Override
    public Set<String> tags() {
        return tags;
    }
}
