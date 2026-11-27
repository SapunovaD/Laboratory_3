package ru.sapunova.geometry.square;

import ru.sapunova.geometry.figure.Figure;
import ru.sapunova.geometry.lines.LengthLine;
import ru.sapunova.geometry.point.Point;
import ru.sapunova.interfaces.HasPolygonalChain;

public class Square extends Figure implements HasPolygonalChain {
    private Point corner; // левый верхний угол
    private double side; // длина стороны

    // конструктор по умолчанию
    public Square() {
        this.corner = new Point();
        this.side = 1;
    }

    // конструктор через точку и сторону
    public Square(Point corner, double side) {
        setCorner(corner);
        setSide(side);
    }

    // конструктор через координаты x, y и сторону
    public Square(double x, double y, double side) {
        this(new Point(x, y), side);
    }

    // конструктор копирования
    public Square(Square other) {
        this.corner = new Point(other.corner);
        this.side = other.side;
    }

    // геттеры
    public Point getCorner() {
        return new Point(corner);
    }

    public double getSide() {
        return side;
    }

    // сеттеры
    public void setCorner(Point corner) {
        if (corner == null) {
            throw new IllegalArgumentException("Точка угла не может быть 'пустой'");
        }
        this.corner = new Point(corner);
    }

    public void setSide(double side) {
        if (side <= 0) {
            throw new SideException("Сторона квадрата должна быть больше нуля");
        }
        this.side = side;
    }

    // получение ломаной по углам квадрата
    public LengthLine toLine() {
        Point topLeft = new Point(corner);
        Point topRight = new Point(corner.getX() + side, corner.getY());
        Point bottomRight = new Point(corner.getX() + side, corner.getY() - side);
        Point bottomLeft = new Point(corner.getX(), corner.getY() - side);
        Point end = new Point(corner);
        return new LengthLine(topLeft, topRight, bottomRight, bottomLeft, end);
    }

    @Override
    public LengthLine getPolygonalChain() {
        return toLine();
    }

    // площадь квадрата
    @Override
    public double S() {
        return side * side;
    }

    // строковое представление
    @Override
    public String toString() {
        return "Квадрат в точке " + corner + " со стороной " + side;
    }
}
