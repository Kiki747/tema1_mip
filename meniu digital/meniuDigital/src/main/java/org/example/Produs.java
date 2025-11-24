package org.example;

import java.util.Set;

public sealed abstract class Produs permits Mancare, Bautura {
    private final String nume;
    private final double pret;
    private final CategorieProdus categorie;

    protected Produs(String nume, double pret, CategorieProdus categorie) {
        this.nume = nume;
        this.pret = pret;
        this.categorie = categorie;
    }

    public String getNume() {
        return nume;
    }

    public double getPret() {
        return pret;
    }

    public CategorieProdus getCategorie() {
        return categorie;
    }

    public abstract String cantitateSpecifica();

    public Set<String> tags() {
        return Set.of();
    }

    @Override
    public String toString() {
        return String.format("> %s - %.2f RON - %s", nume, pret, cantitateSpecifica());
    }
}
