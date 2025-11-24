package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public final class Meniu {

    private Meniu() {}

    // 1) Toate preparatele vegetariene, sortate alfabetic
    public static List<Produs> preparateVegetarieneSortate(List<Produs> meniu) {
        return meniu.stream()
                .filter(p -> p instanceof Mancare)
                .map(p -> (Mancare) p)
                .filter(Mancare::isVegetarian)
                .sorted(Comparator.comparing(
                        Produs::getNume,
                        String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    // 2) Pretul mediu al deserturilor
    public static OptionalDouble pretMediuDeserturi(List<Produs> meniu) {
        return meniu.stream()
                .filter(p -> p.getCategorie() == CategorieProdus.DESERT)
                .mapToDouble(Produs::getPret)
                .average();
    }

    // 3) Exista vreun preparat care costa mai mult de "prag" RON?
    public static boolean existaProdusMaiScumpDecat(List<Produs> meniu, double prag) {
        return meniu.stream()
                .anyMatch(p -> p.getPret() > prag);
    }

    // produse dintr-o categorie
    public static List<Produs> produseDinCategorie(List<Produs> meniu, CategorieProdus categorie) {
        return meniu.stream()
                .filter(p -> p.getCategorie() == categorie)
                .collect(Collectors.toList());
    }

    public static Optional<Produs> cautaProdusDupaNume(List<Produs> meniu, String numeCautat) {
        if (numeCautat == null || numeCautat.isBlank()) {
            return Optional.empty();
        }

        String numeTrim = numeCautat.trim();

        return meniu.stream()
                .filter(p -> p.getNume().equalsIgnoreCase(numeTrim))
                .findFirst();
    }

    public static List<Produs> sugestiiDupaFragment(List<Produs> meniu, String fragment) {
        if (fragment == null || fragment.isBlank()) {
            return List.of();
        }

        String frag = fragment.trim().toLowerCase();

        return meniu.stream()
                .filter(p -> p.getNume().toLowerCase().contains(frag))
                .collect(Collectors.toList());
    }

    /* export in JSON */
    public static void exportaInJson(List<Produs> meniu, String path) throws IOException {
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        try (Writer writer = Files.newBufferedWriter(Paths.get(path))) {
            gson.toJson(meniu, writer);
        }
    }

}
