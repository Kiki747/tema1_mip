package org.example;

import com.google.gson.JsonSyntaxException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("WORKING DIR = " + System.getProperty("user.dir"));

        AppConfig config;
        try {
            config = ConfigLoader.load("meniuDigital/config.json");
        } catch (FileNotFoundException e) {
            System.out.println("Eroare: Fisierul de configurare 'config.json' lipseste.");
            System.out.println("Vă rugam contactati suportul tehnic.");
            return;
        } catch (JsonSyntaxException e) {
            System.out.println("Eroare: Fisierul de configurare 'config.json' este corupt sau are un format invalid.");
            System.out.println("Detaliu tehnic: " + e.getMessage());
            System.out.println("Va rugam contactati suportul tehnic.");
            return;
        } catch (IOException e) {
            System.out.println("Eroare la citirea fisierului de configurare.");
            System.out.println("Va rugam contactati suportul tehnic.");
            return;
        }

        Taxe.init(config);
        String restaurantName = config.getRestaurantName();

        List<Produs> meniu = new ArrayList<>();

        meniu.add(new Mancare(
                "Pizza Margherita",
                45.0,
                450,
                true,
                CategorieProdus.FEL_PRINCIPAL,
                "pizza"
        ));
        meniu.add(new Mancare(
                "Paste Carbonara",
                52.5,
                400,
                false,
                CategorieProdus.FEL_PRINCIPAL
        ));

        meniu.add(new Mancare(
                "Salata Caesar",
                38.0,
                300,
                false,
                CategorieProdus.APERITIV,
                "salata", "pui"
        ));

        meniu.add(new Mancare(
                "Tiramisu",
                25.0,
                150,
                true,
                CategorieProdus.DESERT,
                "desert", "cafea"
        ));

        meniu.add(new Mancare(
                "Inghetata Asortata",
                20.0,
                120,
                true,
                CategorieProdus.DESERT,
                "desert", "fructe", "ciocolata", "vanilie"
        ));

        meniu.add(new Mancare(
                "Amandina",
                22.0,
                130,
                true,
                CategorieProdus.DESERT,
                "desert", "ciocolata"
        ));

        meniu.add(new Bautura(
                "Limonada",
                15.0,
                400,
                false,
                CategorieProdus.BAUTURI_RACORITOARE
        ));
        meniu.add(new Bautura(
                "Apa Plata",
                8.0,
                500,
                false,
                CategorieProdus.BAUTURI_RACORITOARE
        ));
        meniu.add(new Bautura(
                "Bere Artizanala",
                18.0,
                500,
                true,
                CategorieProdus.BAUTURI_ALCOOLICE
        ));
        meniu.add(new Bautura(
                "Vin Rose Pahar",
                22.0,
                150,
                true,
                CategorieProdus.BAUTURI_ALCOOLICE
        ));

        PizzaBuilder builder = new PizzaBuilder(
                "Pizza Custom",
                30.0,
                400,
                CategorieProdus.FEL_PRINCIPAL
        );

        Mancare pizzaClient = builder
                .blat(TipBlat.SUBTIRE)
                .sos(TipSos.ROSU)
                .adaugaTopping(ToppingPizza.EXTRA_MOZZARELLA)
                .adaugaTopping(ToppingPizza.CIUPERCI)
                .adaugaTopping(ToppingPizza.MASLINE)
                .build();

        afiseazaMeniu("La Andrei", meniu);

        try {
            Meniu.exportaInJson(meniu, "meniu_export.json");
            System.out.println("Meniul a fost exportat in fisierul 'meniu_export.json'.");
        } catch (IOException e) {
            System.out.println("Eroare: Nu am putut exporta meniul in JSON.");
            System.out.println("Va rugam verificati drepturile de scriere sau contactati suportul tehnic.");
        }

        Comanda cCustom = new Comanda("Masa 7");
        cCustom.adaugaProdus(pizzaClient, 1);
        BonPrinter.tipareste("La Andrei(custom pizza)", cCustom,
                new TotalComanda(cCustom.subtotal(), BigDecimal.ZERO));


        // 1) Toate preparatele vegetariene, sortate alfabetic
        System.out.println("=== Preparate vegetariene (alfabetic) ===");
        Meniu.preparateVegetarieneSortate(meniu)
                .forEach(System.out::println);

        // 2) Pretul mediu al deserturilor
        System.out.println("=== Pret mediu deserturi ===");
        Meniu.pretMediuDeserturi(meniu).ifPresentOrElse(
                medie -> System.out.printf("Pret mediu deserturi: %.2f RON%n", medie),
                () -> System.out.println("Nu exista deserturi in meniu.")
        );

        // 3) Avem vreun preparat > 100 RON?
        boolean existaPeste100 = Meniu.existaProdusMaiScumpDecat(meniu, 100.0);
        System.out.println("Exista preparat peste 100 RON? " + (existaPeste100 ? "DA" : "NU"));

        // construim comanda exemplu
        Comanda c = new Comanda("Masa 12");
        c.adaugaProdus(gaseste(meniu, "Pizza Margherita"), 1);
        c.adaugaProdus(gaseste(meniu, "Bere Artizanala"), 2);
        c.adaugaProdus(gaseste(meniu, "Limonada"), 1);
        c.adaugaProdus(gaseste(meniu, "Vin Rose Pahar"), 1);

        LocalDateTime acum = LocalDateTime.now();

        // Happy Hour
        PromotionEngine engineHappy = new PromotionEngine(Promotii.HAPPY_HOUR_ALCOOLICE);
        TotalComanda totalHappy = engineHappy.totalizeaza(c, acum);
        BonPrinter.tipareste("La Andrei (Happy Hour)", c, totalHappy);

        // Valentine's - 10% pe nota
        PromotionEngine engineVal = new PromotionEngine(Promotii.reducerePeNota(0.10));
        TotalComanda totalVal = engineVal.totalizeaza(c, acum);
        BonPrinter.tipareste("La Andrei (Valentine's Day)", c, totalVal);

        // Pizza + bautura gratis
        PromotionEngine enginePizza = new PromotionEngine(Promotii.PIZZA_BAUTURA_GRATIS);
        TotalComanda totalPizza = enginePizza.totalizeaza(c, acum);
        BonPrinter.tipareste("La Andrei (Pizza + Bautura)", c, totalPizza);
    }

    private static void afiseazaMeniu(String numeRestaurant, List<Produs> produse) {
        String linie = "------------------------------------------------------------";
        System.out.println("---  Meniul Restaurantului \"" + numeRestaurant + "\"  ---");
        for (Produs p : produse) {
            System.out.println(p);
        }
        System.out.println(linie);
    }

    private static Produs gaseste(List<Produs> meniu, String nume) {
        return meniu.stream()
                .filter(p -> p.getNume().equalsIgnoreCase(nume))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Produs inexistent: " + nume));
    }
}
