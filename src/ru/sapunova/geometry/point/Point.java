package ru.sapunova.geometry.point;

import java.util.Objects;

public class Point implements Cloneable {
    private double x; // координата x
    private double y; // координата y

    // конструктор по умолчанию
    public Point() {
        this.x = 0;
        this.y = 0;
    }

    // конструктор с координатами
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // конструктор копирования
    public Point(Point other) {
        this.x = other.x;
        this.y = other.y;
    }

    // геттеры
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // сеттеры
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    // клонирование точки
    @Override
    public Point clone() {
        try {
            return (Point) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    // сравнение точек по координатам
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Point other = (Point) obj;
        return Double.compare(this.x, other.x) == 0
                && Double.compare(this.y, other.y) == 0;
    }

    // безопасно передаёт точки объектов 
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    // строковое представление
    @Override
    public String toString() {
        return "{" + x + ";" + y + "}";
    }

    // вывод
    public void print() {
        System.out.println(toString());
    }
}
