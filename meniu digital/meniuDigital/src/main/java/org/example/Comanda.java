package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Comanda {
    private final String numeClientSauMasa;
    private final List<LinieComanda> linii = new ArrayList<>();

    public Comanda(String numeClientSauMasa) {
        this.numeClientSauMasa = numeClientSauMasa;
    }

    public String getNumeClientSauMasa() {
        return numeClientSauMasa;
    }

    public List<LinieComanda> getLinii() {
        return Collections.unmodifiableList(linii);
    }

    public void adaugaProdus(Produs produs, int cantitate) {
        if (cantitate <= 0) {
            throw new IllegalArgumentException("Cantitatea trebuie sa fie pozitiva.");
        }

        // cauta linie existenta pentru acelasi produs (dupa nume)
        for (LinieComanda linie : linii) {
            if (linie.getProdus().getNume().equalsIgnoreCase(produs.getNume())) {
                linie.adaugaCantitate(cantitate);
                return;
            }
        }

        linii.add(new LinieComanda(produs, cantitate));
    }

    public BigDecimal subtotal() {
        BigDecimal s = BigDecimal.ZERO;
        for (LinieComanda l : linii) {
            s = s.add(l.totalFaraTVA());
        }
        return s;
    }
}
