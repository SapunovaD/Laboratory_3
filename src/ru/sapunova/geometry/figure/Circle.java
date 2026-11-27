package ru.sapunova.geometry.figure;

import ru.sapunova.geometry.point.Point;

public class Circle extends Figure {
    private Point center; // центр круга
    private double radius; // радиус

    // конструктор по умолчанию
    public Circle() {
        this.center = new Point();
        this.radius = 1;
    }

    // конструктор через центр и радиус
    public Circle(Point center, double radius) {
        setCenter(center);
        setRadius(radius);
    }

    // конструктор через координаты центра и радиус
    public Circle(double x, double y, double radius) {
        this(new Point(x, y), radius);
    }

    // конструктор копирования
    public Circle(Circle other) {
        this.center = new Point(other.center);
        this.radius = other.radius;
    }

    // геттеры
    public Point getCenter() {
        return new Point(center);
    }

    public double getRadius() {
        return radius;
    }

    // сеттеры
    public void setCenter(Point center) {
        if (center == null) {
            throw new IllegalArgumentException("Центр круга не может быть 'пустым'");
        }
        this.center = new Point(center);
    }

    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть больше нуля");
        }
        this.radius = radius;
    }

    // площадь круга
    @Override
    public double S() {
        return Math.PI * radius * radius;
    }

    // строковое представление
    @Override
    public String toString() {
        return "Круг в точке " + center + " с радиусом " + radius;
    }
}
