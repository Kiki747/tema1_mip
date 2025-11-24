package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TotalComanda {
    public final BigDecimal subtotal;
    public final BigDecimal reducere;
    public final BigDecimal totalDupaReduceri;
    public final BigDecimal tva;
    public final BigDecimal totalFinal;

    public TotalComanda(BigDecimal subtotal, BigDecimal reducere) {
        this.subtotal = subtotal.setScale(2, RoundingMode.HALF_UP);

        BigDecimal red = reducere.max(BigDecimal.ZERO);
        if (red.compareTo(this.subtotal) > 0) {
            red = this.subtotal;
        }
        this.reducere = red.setScale(2, RoundingMode.HALF_UP);

        this.totalDupaReduceri = this.subtotal.subtract(this.reducere)
                .setScale(2, RoundingMode.HALF_UP);

        this.tva = this.totalDupaReduceri.multiply(Taxe.TVA)
                .setScale(2, RoundingMode.HALF_UP);

        this.totalFinal = this.totalDupaReduceri.add(this.tva)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
