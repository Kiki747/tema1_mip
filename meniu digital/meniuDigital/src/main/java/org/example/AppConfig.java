package org.example;

import java.math.BigDecimal;

public class AppConfig {

    private String restaurantName;
    private BigDecimal vatRate;

    public String getRestaurantName() {
        return restaurantName;
    }

    public BigDecimal getVatRate() {
        return vatRate;
    }

    @Override
    public String toString() {
        return "AppConfig{" +
                "restaurantName='" + restaurantName + '\'' +
                ", vatRate=" + vatRate +
                '}';
    }
}
