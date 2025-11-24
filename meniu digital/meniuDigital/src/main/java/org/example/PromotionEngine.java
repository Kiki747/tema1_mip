package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PromotionEngine {
    private final Promotie promotie;

    public PromotionEngine(Promotie promotie) {
        this.promotie = promotie;
    }

    public TotalComanda totalizeaza(Comanda comanda, LocalDateTime acum) {
        BigDecimal subtotal = comanda.subtotal();
        BigDecimal reducere = promotie != null
                ? promotie.aplica(comanda, acum)
                : BigDecimal.ZERO;

        return new TotalComanda(subtotal, reducere);
    }
}
