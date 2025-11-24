package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Promotii {

    private Promotii() {
    }

    /** Happy Hour: 20% reducere la bauturi alcoolice intre 17:00 si 19:00 */
    public static final Promotie HAPPY_HOUR_ALCOOLICE = (comanda, acum) -> {
        LocalTime t = acum.toLocalTime();
        if (t.isBefore(LocalTime.of(17, 0)) || t.isAfter(LocalTime.of(19, 0))) {
            return BigDecimal.ZERO;
        }

        BigDecimal procent = new BigDecimal("0.20");
        BigDecimal reducere = BigDecimal.ZERO;

        for (LinieComanda l : comanda.getLinii()) {
            Produs p = l.getProdus();
            if (p.getCategorie() == CategorieProdus.BAUTURI_ALCOOLICE) {
                reducere = reducere.add(l.totalFaraTVA().multiply(procent));
            }
        }
        return reducere;
    };


    /** Reducere pe toata nota (ex: 0.10 pentru 10%) */
    public static Promotie reducerePeNota(double procent) {
        BigDecimal p = BigDecimal.valueOf(procent);
        return (comanda, acum) -> comanda.subtotal().multiply(p);
    }

    /** Promo: cumperi pizza, primesti bautura gratis */
    public static final Promotie PIZZA_BAUTURA_GRATIS = (comanda, acum) -> {
        int nrPizza = 0;
        for (LinieComanda l : comanda.getLinii()) {
            if (l.getProdus().tags().contains("pizza")) {
                nrPizza += l.getCantitate();
            }
        }

        if (nrPizza == 0) {
            return BigDecimal.ZERO;
        }

        List<Double> preturiBauturi = new ArrayList<>();
        for (LinieComanda l : comanda.getLinii()) {
            if (l.getProdus() instanceof Bautura) {
                for (int i = 0; i < l.getCantitate(); i++) {
                    preturiBauturi.add(l.getProdus().getPret());
                }
            }
        }

        if (preturiBauturi.isEmpty()) {
            return BigDecimal.ZERO;
        }

        Collections.sort(preturiBauturi);

        int gratis = Math.min(nrPizza, preturiBauturi.size());
        BigDecimal reducere = BigDecimal.ZERO;
        for (int i = 0; i < gratis; i++) {
            reducere = reducere.add(BigDecimal.valueOf(preturiBauturi.get(i)));
        }
        return reducere;
    };
}
