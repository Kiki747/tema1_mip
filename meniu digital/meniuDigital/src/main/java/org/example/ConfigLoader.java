package org.example;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;

public final class ConfigLoader {

    private ConfigLoader() {}

    public static AppConfig load(String path) throws IOException, JsonSyntaxException {
        Gson gson = new GsonBuilder().create();

        try (Reader reader = Files.newBufferedReader(Paths.get(path))) {
            AppConfig config = gson.fromJson(reader, AppConfig.class);

            if (config == null) {
                throw new JsonSyntaxException("Config null (fisier gol sau invalid).");
            }
            if (config.getRestaurantName() == null || config.getVatRate() == null) {
                throw new JsonSyntaxException("Campuri lipsa in config.json (restaurantName / vatRate).");
            }

            return config;
        }
    }
}
