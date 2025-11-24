package org.example;

import java.util.Set;

public final class Bautura extends Produs {
    private final int volumMl;
    private final boolean alcoolic;

    public Bautura(String nume, double pret, int volumMl,
                   boolean alcoolic, CategorieProdus categorie) {
        super(nume, pret, categorie);
        this.volumMl = volumMl;
        this.alcoolic = alcoolic;
    }

    public int getVolumMl() {
        return volumMl;
    }

    public boolean isAlcoolic() {
        return alcoolic;
    }

    @Override
    public String cantitateSpecifica() {
        return "Volum: " + volumMl + "ml";
    }

    @Override
    public Set<String> tags() {
        return Set.of("bautura");
    }
}
