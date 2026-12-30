package ru.aston.teamproject.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;
import java.util.Objects;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Amplifier {
    private String name;
    private int powerWatts;
    private BigDecimal priceUsd;

    public Amplifier() {

    }

    public Amplifier(String name, int powerWatts, double priceUsd) {
        this.name = Objects.requireNonNull(name, "Имя не может быть null");
        if (powerWatts <= 0) {
            throw new IllegalArgumentException("Мощность не может быть меньше или равна 0");
        }
        this.powerWatts = powerWatts;
        if (priceUsd <= 0) {
            throw new IllegalArgumentException("Стоимость не может быть меньше или равна 0");
        }
        this.priceUsd = BigDecimal.valueOf(priceUsd);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPowerWatts() {
        return powerWatts;
    }

    public void setPowerWatts(int powerWatts) {
        this.powerWatts = powerWatts;
    }

    public BigDecimal getPriceUsd() {
        return priceUsd;
    }

    public void setPriceUsd(BigDecimal priceUsd) {
        this.priceUsd = priceUsd;
    }

    @Override
    public String toString() {
        return "Amplifier{" +
                "name='" + name + '\'' +
                ", powerWatts=" + powerWatts +
                ", priceUsd=" + priceUsd +
                '}';
    }
}
