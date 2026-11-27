package ru.sapunova.geometry.square;

public class SideException extends RuntimeException {

    public SideException() {
        super("Недопустимая сторона квадрата");
    }

    public SideException(String message) {
        super(message);
    }
}
