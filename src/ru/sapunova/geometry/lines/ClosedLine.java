package ru.sapunova.geometry.lines;

import ru.sapunova.geometry.point.Point;

public class ClosedLine extends LengthLine {

    // конструктор по умолчанию
    public ClosedLine() {
        super();
    }

    // конструктор с точками
    public ClosedLine(Point... pts) {
        super(pts);
    }

    // конструктор копирования
    public ClosedLine(ClosedLine other) {
        super(other);
    }

    // длина = длина обычной + отрезок от последней точки к первой
    @Override
    public double length() {
        double sum = super.length();
        if (points.length >= 2) {
            Point first = points[0];
            Point last = points[points.length - 1];
            double dx = first.getX() - last.getX();
            double dy = first.getY() - last.getY();
            sum += Math.sqrt(dx * dx + dy * dy);
        }
        return sum;
    }

    // получение замкнутой цепочки в виде обычной ломаной
    @Override
    public LengthLine getPolygonalChain() {
        if (points.length >= 2 && !points[0].equals(points[points.length - 1])) {
            Point[] copy = new Point[points.length + 1];
            for (int i = 0; i < points.length; i++) {
                copy[i] = new Point(points[i]);
            }
            copy[points.length] = new Point(points[0]);
            return new LengthLine(copy);
        }
        return super.getPolygonalChain();
    }

    // строковое представление
    @Override
    public String toString() {
        return "Замкнутая " + super.toString();
    }
}
