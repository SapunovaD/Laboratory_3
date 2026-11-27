package ru.sapunova.main;

public class Main {
    public static void main(String[] args) {
        // Возведение в степень через командной строкой
        if (args.length == 2) {
            try {
                double result = Demo.power(args[0], args[1]);
                System.out.println(args[0] + " в степени " + args[1] + " = " + result);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: числа должны быть целыми");
            }
            return;
        } else if (args.length > 0) {
            System.out.println("Ошибка: требуется два аргумента");
            return;
        }

        // Запуск основного меню (Задание 7.2)
        Demo.start();
    }
}
