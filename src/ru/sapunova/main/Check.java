package ru.sapunova.main;

import java.util.Scanner;

public class Check {
    private static Scanner scanner = new Scanner(System.in);

    // проверка целого числа в диапазоне
    public static int check_the_number(String text, int min, int max) {
        while (true) {
            System.out.print(text);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Ошибка: пустой ввод");
                continue;
            }
            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.println("Ошибка: диапазон от " + min + " до " + max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число");
            }
        }
    }

    // ввод дробного числа
    public static double check_the_double(String text) {
        while (true) {
            System.out.print(text);
            String input = scanner.nextLine().trim().replace(',', '.');
            if (input.isEmpty()) {
                System.out.println("Ошибка: пустой ввод");
                continue;
            }
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число");
            }
        }
    }

    // ввод любого целого числа
    public static int check_the_int(String text) {
        while (true) {
            System.out.print(text);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Ошибка: пустой ввод");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число");
            }
        }
    }

    // ввод строки с целым числом (для метода power)
    public static String check_the_int_string(String text) {
        while (true) {
            System.out.print(text);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Ошибка: пустой ввод");
                continue;
            }
            try {
                Integer.parseInt(input);
                return input;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число");
            }
        }
    }
}
