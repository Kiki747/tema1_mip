package org.example;

public class BonPrinter {

    public static void tipareste(String numeRestaurant, Comanda c, TotalComanda total) {
        String linie = "------------------------------------------------------------";
        System.out.println(linie);
        System.out.println("   Bon fiscal – " + numeRestaurant);
        System.out.println("   Masa/Client: " + c.getNumeClientSauMasa());
        System.out.println(linie);
        for (LinieComanda l : c.getLinii()) {
            System.out.println(l);
        }
        System.out.println(linie);
        System.out.printf(" Subtotal: %46.2f RON%n", total.subtotal);

        if (total.reducere.compareTo(java.math.BigDecimal.ZERO) > 0) {
            System.out.printf(" Reducere: %46.2f RON%n", total.reducere);
            System.out.printf(" Dupa reduceri: %41.2f RON%n", total.totalDupaReduceri);
        }

        System.out.printf(" TVA (%.0f%%): %45.2f RON%n",
                Taxe.TVA.multiply(new java.math.BigDecimal("100")),
                total.tva);
        System.out.printf(" TOTAL: %49.2f RON%n", total.totalFinal);
        System.out.println(linie);
    }
}
