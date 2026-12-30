package ru.aston.teamproject.fill;

import ru.aston.teamproject.model.Amplifier;

import java.util.List;
import java.util.Objects;

public class Filler {
    private Fillable fillingWay;

    public Filler(Fillable fillingWay) {
        this.fillingWay = Objects.requireNonNull(fillingWay, "Способ заполнения не должен быть null");
    }

    public void setFillingWay(Fillable fillingWay) {
        this.fillingWay = Objects.requireNonNull(fillingWay, "Способ заполнения не должен быть null");
    }

    List<Amplifier> fill() {
        return fillingWay.fill();
    }
}
