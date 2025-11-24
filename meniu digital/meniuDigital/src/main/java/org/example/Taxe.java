package org.example;

import java.math.BigDecimal;

public final class Taxe {

    public static BigDecimal TVA = new BigDecimal("0.09"); // valoare default

    private Taxe() {}

    public static void init(AppConfig config) {
        TVA = config.getVatRate();
    }
}
