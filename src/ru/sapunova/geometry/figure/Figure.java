package ru.sapunova.geometry.figure;

public abstract class Figure {
    // площадь
    public abstract double S();

    // вывод
    public void print() {
        System.out.println(toString());
    }
}
