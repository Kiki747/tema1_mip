package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LinieComanda {
    private final Produs produs;
    private int cantitate;

    public LinieComanda(Produs produs, int cantitate) {
        if (cantitate <= 0) {
            throw new IllegalArgumentException("Cantitatea trebuie sa fie pozitiva.");
        }
        this.produs = produs;
        this.cantitate = cantitate;
    }

    public Produs getProdus() {
        return produs;
    }

    public int getCantitate() {
        return cantitate;
    }

    public void adaugaCantitate(int delta) {
        if (delta <= 0) {
            throw new IllegalArgumentException("Delta trebuie sa fie pozitiva.");
        }
        this.cantitate += delta;
    }

    public BigDecimal totalFaraTVA() {
        BigDecimal pret = BigDecimal.valueOf(produs.getPret());
        return pret.multiply(BigDecimal.valueOf(cantitate));
    }

    @Override
    public String toString() {
        return String.format(
                "%2dx %-20s %-15s %8.2f RON",
                cantitate,
                produs.getNume(),
                produs.cantitateSpecifica(),
                produs.getPret(),
                totalFaraTVA().setScale(2, RoundingMode.HALF_UP)
        );
    }

}
