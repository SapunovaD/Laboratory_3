package ru.sapunova.geometry.lines;

import java.util.Arrays;
import ru.sapunova.geometry.point.Point;

public class LengthLine extends CreateLine {

    // конструктор по умолчанию
    public LengthLine() {
        super();
    }

    // конструктор с набором точек
    public LengthLine(Point... pts) {
        super(pts);
    }

    // конструктор копирования
    public LengthLine(LengthLine other) {
        super(other);
    }

    // строковое представление
    @Override
    public String toString() {
        return "Ломаная линия " + Arrays.toString(points);
    }

    // вывод
    @Override
    public void print() {
        System.out.println(toString());
        System.out.println("Длина ломаной: " + length());
    }
}
