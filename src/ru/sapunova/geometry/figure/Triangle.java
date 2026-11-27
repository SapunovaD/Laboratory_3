package ru.sapunova.geometry.figure;

import ru.sapunova.geometry.lines.LengthLine;
import ru.sapunova.geometry.point.Point;
import ru.sapunova.interfaces.HasPolygonalChain;
import ru.sapunova.interfaces.Measurable;

public class Triangle extends Figure implements HasPolygonalChain, Measurable {
    private Point a;
    private Point b;
    private Point c;

    // конструктор по умолчанию
    public Triangle() {
        this.a = new Point(0, 0);
        this.b = new Point(1, 0);
        this.c = new Point(0, 1);
    }

    // конструктор по трем точкам
    public Triangle(Point a, Point b, Point c) {
        if (a == null || b == null || c == null) {
            throw new IllegalArgumentException("Точки треугольника не могут быть 'пустыми'");
        }
        checkExist(a, b, c);
        this.a = new Point(a);
        this.b = new Point(b);
        this.c = new Point(c);
    }

    // конструктор копирования
    public Triangle(Triangle other) {
        this.a = new Point(other.a);
        this.b = new Point(other.b);
        this.c = new Point(other.c);
    }

    // геттеры
    public Point getA() {
        return new Point(a);
    }

    public Point getB() {
        return new Point(b);
    }

    public Point getC() {
        return new Point(c);
    }

    // сеттеры
    public void setA(Point a) {
        if (a == null) {
            throw new IllegalArgumentException("Точка не может быть 'пустой'");
        }
        checkExist(a, this.b, this.c);
        this.a = new Point(a);
    }

    public void setB(Point b) {
        if (b == null) {
            throw new IllegalArgumentException("Точка не может быть 'пустой'");
        }
        checkExist(this.a, b, this.c);
        this.b = new Point(b);
    }

    public void setC(Point c) {
        if (c == null) {
            throw new IllegalArgumentException("Точка не может быть 'пустой'");
        }
        checkExist(this.a, this.b, c);
        this.c = new Point(c);
    }

    // проверка, что точки не лежат на одной прямой
    private static void checkExist(Point p1, Point p2, Point p3) {
        if (calcS(p1, p2, p3) < 1e-9) {
            throw new IllegalArgumentException("Точки лежат на одной прямой");
        }
    }

    // площадь по координатам вершин
    private static double calcS(Point p1, Point p2, Point p3) {
        return 0.5 * Math.abs(
                (p2.getX() - p1.getX()) * (p3.getY() - p1.getY())
                        - (p3.getX() - p1.getX()) * (p2.getY() - p1.getY()));
    }

    // площадь треугольника
    @Override
    public double S() {
        return calcS(a, b, c);
    }

    // получение ломаной по вершинам треугольника
    @Override
    public LengthLine getPolygonalChain() {
        return new LengthLine(new Point(a), new Point(b), new Point(c), new Point(a));
    }

    // периметр (длина сторон)
    @Override
    public double length() {
        return dist(a, b) + dist(b, c) + dist(c, a);
    }

    private static double dist(Point p, Point q) {
        double dx = p.getX() - q.getX();
        double dy = p.getY() - q.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    // строковое представление
    @Override
    public String toString() {
        return "Треугольник с вершинами " + a + ", " + b + ", " + c;
    }
}
