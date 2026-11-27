package ru.sapunova.geometry.lines;

import java.util.Arrays;
import ru.sapunova.geometry.point.Point;
import ru.sapunova.interfaces.HasPolygonalChain;
import ru.sapunova.interfaces.Measurable;

public class Line implements Measurable, HasPolygonalChain {
    protected Point[] points; // массив точек

    // конструктор по умолчанию
    public Line() {
        this.points = new Point[0];
    }

    // конструктор с набором точек
    public Line(Point... points) {
        this.points = points.clone();
    }

    // конструктор копирования
    public Line(Line other) {
        this.points = new Point[other.points.length];
        for (int i = 0; i < other.points.length; i++) {
            this.points[i] = new Point(other.points[i]);
        }
    }

    // геттер точек
    public Point[] getPoints() {
        return points;
    }

    // получение ломаной
    @Override
    public LengthLine getPolygonalChain() {
        Point[] copy = new Point[points.length];
        for (int i = 0; i < points.length; i++) {
            copy[i] = new Point(points[i]);
        }
        return new LengthLine(copy);
    }

    // подсчет длины
    @Override
    public double length() {
        double sum = 0;
        for (int i = 1; i < points.length; i++) {
            Point a = points[i - 1];
            Point b = points[i];
            double dx = b.getX() - a.getX();
            double dy = b.getY() - a.getY();
            sum += Math.sqrt(dx * dx + dy * dy);
        }
        return sum;
    }

    // сравнение ломаных по точкам
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (!(obj instanceof Line))
            return false;
        Line other = (Line) obj;
        if (this.points.length != other.points.length)
            return false;
        for (int i = 0; i < points.length; i++) {
            if (!points[i].equals(other.points[i]))
                return false;
        }
        return true;
    }

    //безопасно передаёт точки объектов 
    @Override
    public int hashCode() {
        return Arrays.hashCode(points);
    }

    // строковое представление
    @Override
    public String toString() {
        return "Линия " + Arrays.toString(points);
    }

    // вывод
    public void print() {
        System.out.println(toString());
    }
}
