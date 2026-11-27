package ru.sapunova.geometry.lines;

import ru.sapunova.geometry.point.Point;

public class CreateLine extends Line {

    // конструктор по умолчанию
    public CreateLine() {
        super();
    }

    // конструктор с точками
    public CreateLine(Point... pts) {
        super(pts);
    }

    // конструктор копирования
    public CreateLine(CreateLine other) {
        super(other);
    }

    // добавление новых точек
    public void addPoints(Point... pts) {
        Point[] newPoints = new Point[points.length + pts.length];
        System.arraycopy(points, 0, newPoints, 0, points.length);
        System.arraycopy(pts, 0, newPoints, points.length, pts.length);
        this.points = newPoints;
    }
}
