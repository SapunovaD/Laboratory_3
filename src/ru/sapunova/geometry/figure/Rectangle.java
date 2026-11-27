package ru.sapunova.geometry.figure;

import ru.sapunova.geometry.point.Point;

public class Rectangle extends Figure {
    private Point corner; // левый верхний угол
    private double length; // длина
    private double width; // ширина

    // конструктор по умолчанию
    public Rectangle() {
        this.corner = new Point();
        this.length = 1;
        this.width = 1;
    }

    // конструктор через точку угла и две стороны
    public Rectangle(Point corner, double length, double width) {
        setCorner(corner);
        setLength(length);
        setWidth(width);
    }

    // конструктор через координаты и две стороны
    public Rectangle(double x, double y, double length, double width) {
        this(new Point(x, y), length, width);
    }

    // конструктор копирования
    public Rectangle(Rectangle other) {
        this.corner = new Point(other.corner);
        this.length = other.length;
        this.width = other.width;
    }

    // геттеры
    public Point getCorner() {
        return new Point(corner);
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    // сеттеры
    public void setCorner(Point corner) {
        if (corner == null) {
            throw new IllegalArgumentException("Точка угла не может быть 'пустой'");
        }
        this.corner = new Point(corner);
    }

    public void setLength(double length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Длина должна быть больше нуля");
        }
        this.length = length;
    }

    public void setWidth(double width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Ширина должна быть больше нуля");
        }
        this.width = width;
    }

    // площадь прямоугольника
    @Override
    public double S() {
        return length * width;
    }

    // строковое представление
    @Override
    public String toString() {
        return "Прямоугольник в точке " + corner + " со сторонами " + length + " и " + width;
    }
}
