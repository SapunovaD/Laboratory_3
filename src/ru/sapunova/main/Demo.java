package ru.sapunova.main;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

import ru.sapunova.geometry.figure.Circle;
import ru.sapunova.geometry.figure.Figure;
import ru.sapunova.geometry.figure.Rectangle;
import ru.sapunova.geometry.figure.Triangle;
import ru.sapunova.geometry.lines.ClosedLine;
import ru.sapunova.geometry.lines.LengthLine;
import ru.sapunova.geometry.lines.Line;
import ru.sapunova.geometry.point.Point;
import ru.sapunova.geometry.square.SideException;
import ru.sapunova.geometry.square.Square;
import ru.sapunova.interfaces.HasPolygonalChain;
import ru.sapunova.interfaces.Measurable;
import ru.sapunova.tree.Node;

public class Demo {
    // возведение в степень, консолька
    public static double power(String xStr, String yStr) {
        int x = parseInt(xStr);
        int y = parseInt(yStr);
        return pow(x, y);
    }

    // начало менюшки
    public static void start() {
        boolean running = true;
        while (running) {
            System.out.println("----------------------------------------------------------");
            System.out.println("\\(^. .^) МЕНЮШКА (^. .^)/ ");
            System.out.println("1. Квадрат и сторона квадрата");
            System.out.println("2. Бинарное дерево");
            System.out.println("3. Замкнутая ломаная");
            System.out.println("4. Фигуры");
            System.out.println("5. Измерение длины");
            System.out.println("6. Ломай меня полностью");
            System.out.println("7. Сравнение ломаных линий");
            System.out.println("8. Клонирование точки");
            System.out.println("0. Выход");
            System.out.println("----------------------------------------------------------");

            int choice = Check.check_the_number("Выберите задание: ", 0, 9);
            System.out.println("----------------------------------------------------------");

            switch (choice) {
                case 1:
                    task1();
                    break;
                case 2:
                    task2();
                    break;
                case 3:
                    task3();
                    break;
                case 4:
                    task4();
                    break;
                case 5:
                    task5();
                    break;
                case 6:
                    task6();
                    break;
                case 7:
                    task7();
                    break;
                case 8:
                    task8();
                    break;
                case 0:
                    System.out.println("Спасибо за внимание (^* *^)");
                    running = false;
                    break;
            }
        }
    }

    // квадрат и сторона квадрата
    private static void task1() {
        System.out.println("   Пример из задания\n");
        Square example = new Square(5, 3, 23);
        example.print();

        LengthLine exampleLine = example.toLine();
        exampleLine.print();

        Point[] exPoints = exampleLine.getPoints();
        exPoints[exPoints.length - 1].setX(15);
        exPoints[exPoints.length - 1].setY(25);
        System.out.println("После сдвига последней точки в {15;25}:");
        exampleLine.print();

        System.out.println("\nПроверка ошибки при отрицательной стороне:");
        try {
            new Square(0, 0, -5);
        } catch (SideException e) {
            System.out.println("Исключение: " + e.getMessage());
        }

        System.out.println("----------------------------------------------------------");
        System.out.println("   Ввод квадрата\n");
        System.out.println("Введите координаты левого верхнего угла:");
        double x = Check.check_the_double("x = ");
        double y = Check.check_the_double("y = ");

        Square square = null;
        while (square == null) {
            double side = Check.check_the_double("Введите сторону квадрата (больше нуля): ");
            try {
                square = new Square(x, y, side);
            } catch (SideException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }

        System.out.println();
        square.print();

        LengthLine line = square.toLine();
        line.print();

        System.out.println("\nСдвиг последней точки ломаной:");
        double nx = Check.check_the_double("x = ");
        double ny = Check.check_the_double("y = ");

        Point[] points = line.getPoints();
        points[points.length - 1].setX(nx);
        points[points.length - 1].setY(ny);

        System.out.println("После сдвига:");
        line.print();

        System.out.println("\nИзменение стороны квадрата (0 - пропустить):");
        while (true) {
            double newSide = Check.check_the_double("Новая сторона: ");
            if (newSide == 0) {
                break;
            }
            try {
                square.setSide(newSide);
                System.out.println("Текущая сторона: " + square.getSide());
                square.print();
                break;
            } catch (SideException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        System.out.println();
    }

    // бинарное дерево
    private static void task2() {
        System.out.println("   Пример из задания (числа: 3 5 4 7 1 2)\n");
        Node exampleTree = new Node();
        int[] nums = { 3, 5, 4, 7, 1, 2 };
        for (int num : nums) {
            exampleTree.add(num);
        }
        System.out.println("Дерево (левосторонний обход): " + exampleTree);

        System.out.println("----------------------------------------------------------");
        System.out.println("   Ввод своего дерева\n");
        Node tree = new Node();
        int n = Check.check_the_number("Введите кол-во значений (1-100): ", 1, 100);

        System.out.println("Вводите значения:");
        for (int i = 1; i <= n; i++) {
            int value = Check.check_the_int("Значение №" + i + ": ");
            tree.add(value);
        }

        System.out.println("\nДерево: " + tree);

        int findValue = Check.check_the_int("Введите число для поиска: ");
        if (tree.existing(findValue)) {
            System.out.println("Число " + findValue + " найдено");
        } else {
            System.out.println("Число " + findValue + " не найдено");
        }

        int deleteValue = Check.check_the_int("Введите число для удаления: ");
        if (tree.existing(deleteValue)) {
            tree.delete(deleteValue);
            System.out.println("Дерево после удаления: " + tree + "\n");
        } else {
            System.out.println("Числа " + deleteValue + " нет в дереве\n");
        }
    }

    // замкнутая ломаная
    private static void task3() {
        System.out.println("   Замкнутая ломаная\n");
        int n = Check.check_the_number("Введите кол-во точек (от 3 до 100): ", 3, 100);
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nТочка №" + (i + 1) + ":");
            double x = Check.check_the_double("x = ");
            double y = Check.check_the_double("y = ");
            points[i] = new Point(x, y);
        }

        LengthLine open = new LengthLine(points);
        ClosedLine closed = new ClosedLine(points);

        System.out.println("\nОбычная ломаная:");
        open.print();
        System.out.println("\nЗамкнутая ломаная:");
        closed.print();
        System.out.println();
    }

    // фигуры
    private static void task4() {
        System.out.println("   Фигуры");
        boolean running = true;
        while (running) {
            System.out.println("----------------------------------------------------------");
            System.out.println("Выберите фигуру:");
            System.out.println("1. Круг");
            System.out.println("2. Квадрат");
            System.out.println("3. Прямоугольник");
            System.out.println("4. Треугольник");
            System.out.println("5. Примеры");
            System.out.println("0. Назад");
            System.out.println("----------------------------------------------------------");
            int choice = Check.check_the_number("Ваш выбор: ", 0, 5);
            System.out.println("----------------------------------------------------------");

            Figure figure = null;
            switch (choice) {
                case 1:
                    figure = createCircle();
                    break;
                case 2:
                    figure = createSquare();
                    break;
                case 3:
                    figure = createRectangle();
                    break;
                case 4:
                    figure = createTriangle();
                    break;
                case 5:
                    createExample();
                    break;
                case 0:
                    running = false;
                    continue;
            }

            if (figure != null) {
                figure.print();
                System.out.println("Площадь: " + figure.S());
            }
        }
    }

    // измерение длины
    private static void task5() {
        System.out.println("   Измерение длины\n");

        System.out.println("Линия (обычная, 2 точки):");
        Point p1 = figurePoint("Начало");
        Point p2 = figurePoint("Конец");
        Line straightLine = new Line(p1, p2);

        int n1 = Check.check_the_number("\nВведите кол-во точек ломаной (от 3 до 20): ", 3, 20);
        Point[] points1 = new Point[n1];
        for (int i = 0; i < n1; i++) {
            System.out.println("\nТочка №" + (i + 1) + ":");
            points1[i] = new Point(Check.check_the_double("x = "), Check.check_the_double("y = "));
        }
        LengthLine open = new LengthLine(points1);

        int n2 = Check.check_the_number("\nВведите кол-во точек замкнутой ломаной (от 3 до 20): ", 3, 20);
        Point[] points2 = new Point[n2];
        for (int i = 0; i < n2; i++) {
            System.out.println("\nТочка №" + (i + 1) + ":");
            points2[i] = new Point(Check.check_the_double("x = "), Check.check_the_double("y = "));
        }
        ClosedLine closed = new ClosedLine(points2);

        Measurable[] objects = { straightLine, open, closed };
        System.out.println();
        for (Measurable m : objects) {
            System.out.println(m + " | Длина: " + m.length());
        }
        System.out.println("\nСуммарная длина: " + sumLength(objects) + "\n");
    }

    // сумма длин ломаных
    public static double sumLength(Measurable... objects) {
        double sum = 0;
        for (Measurable m : objects) {
            sum += m.length();
        }
        return sum;
    }

    // ломай меня полностью
    private static void task6() {
        System.out.println("   Ломай меня полностью\n");

        System.out.println("Квадрат");
        double sx = Check.check_the_double("x левого верхнего угла = ");
        double sy = Check.check_the_double("y левого верхнего угла = ");
        Square square = null;
        while (square == null) {
            double side = Check.check_the_double("Сторона, больше нуля: ");
            try {
                square = new Square(sx, sy, side);
            } catch (SideException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }

        System.out.println("\nТреугольник");
        Triangle triangle = null;
        while (triangle == null) {
            Point ta = figurePoint("Точка A");
            Point tb = figurePoint("Точка B");
            Point tc = figurePoint("Точка C");
            try {
                triangle = new Triangle(ta, tb, tc);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + "\nВведите заново:");
            }
        }

        System.out.println("\nЛиния (обычная, 2 точки)");
        Point la = figurePoint("Начало");
        Point lb = figurePoint("Конец");
        Line straightLine = new Line(la, lb);

        int n = Check.check_the_number("\nВведите кол-во точек ломаной (от 2 до 20): ", 2, 20);
        Point[] pts = new Point[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nТочка №" + (i + 1) + ":");
            pts[i] = new Point(Check.check_the_double("x = "), Check.check_the_double("y = "));
        }
        LengthLine polyLine = new LengthLine(pts);

        HasPolygonalChain[] objects = { square, triangle, straightLine, polyLine };
        LengthLine merged = mergeChains(objects);

        System.out.println("\n----------------------------------------------------------");
        System.out.println("Объединенная гигантская ломаная:");
        merged.print();
        System.out.println();
    }

    // объединение ломаных
    public static LengthLine mergeChains(HasPolygonalChain... objects) {
        LengthLine result = new LengthLine();
        for (HasPolygonalChain obj : objects) {
            LengthLine chain = obj.getPolygonalChain();
            result.addPoints(chain.getPoints());
        }
        return result;
    }

    // сравнение ломаных линий
    private static void task7() {
        System.out.println("   Сравнение ломаных\n");
        System.out.println("Ломаная №1:");
        int n1 = Check.check_the_number("Кол-во точек (от 2 до 20): ", 2, 20);
        Point[] pts1 = new Point[n1];
        for (int i = 0; i < n1; i++) {
            System.out.println("\nТочка №" + (i + 1) + ":");
            pts1[i] = new Point(Check.check_the_double("x = "), Check.check_the_double("y = "));
        }
        LengthLine line1 = new LengthLine(pts1);

        System.out.println("\nЛоманая №2:");
        int n2 = Check.check_the_number("Кол-во точек (от 2 до 20): ", 2, 20);
        Point[] pts2 = new Point[n2];
        for (int i = 0; i < n2; i++) {
            System.out.println("\nТочка №" + (i + 1) + ":");
            pts2[i] = new Point(Check.check_the_double("x = "), Check.check_the_double("y = "));
        }
        LengthLine line2 = new LengthLine(pts2);

        System.out.println("\n----------------------------------------------------------");
        System.out.println("Ломаная №1: " + line1);
        System.out.println("Ломаная №2: " + line2);

        if (line1.equals(line2)) {
            System.out.println("Ломаные равны");
        } else {
            System.out.println("Ломаные не равны");
        }
    }

    // клонирование точки
    private static void task8() {
        System.out.println("   Клонирование точки\n");

        double x = Check.check_the_double("x = ");
        double y = Check.check_the_double("y = ");

        Point original = new Point(x, y);
        Point cloned = original.clone();

        System.out.println("Введённая точка:     " + original);
        System.out.println("Клонированная точка: " + cloned);
        System.out.println("Одинаковые ли ссылки:   " + (original == cloned));
        System.out.println("Одинаковые ли значения: " + original.equals(cloned));

    }

    // создание фигур для демонстрации
    private static Figure createCircle() {
        System.out.println("   Круг\n");
        double x = Check.check_the_double("x центра = ");
        double y = Check.check_the_double("y центра = ");
        while (true) {
            double r = Check.check_the_double("Радиус больше нуля: ");
            try {
                return new Circle(x, y, r);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static Figure createSquare() {
        System.out.println("   Квадрат\n");
        double x = Check.check_the_double("x угла = ");
        double y = Check.check_the_double("y угла = ");
        while (true) {
            double side = Check.check_the_double("Сторона больше нуля: ");
            try {
                return new Square(x, y, side);
            } catch (SideException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static Figure createRectangle() {
        System.out.println("   Прямоугольник\n");
        double x = Check.check_the_double("x угла = ");
        double y = Check.check_the_double("y угла = ");
        while (true) {
            double l = Check.check_the_double("Длина больше нуля: ");
            double w = Check.check_the_double("Ширина больше нуля: ");
            try {
                return new Rectangle(x, y, l, w);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static Figure createTriangle() {
        System.out.println("   Треугольник\n");
        while (true) {
            Point a = figurePoint("Точка A");
            Point b = figurePoint("Точка B");
            Point c = figurePoint("Точка C");
            try {
                return new Triangle(a, b, c);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + "\nВведите заново:");
            }
        }
    }

    private static void createExample() {
        System.out.println("   Примеры\n");
        Figure[] figures = { new Circle(0, 0, 5), new Square(1, 1, 10) };

        for (Figure f : figures) {
            System.out.println("Площадь: " + f.S());
        }
    }

    private static Point figurePoint(String name) {
        System.out.println(name + ":");
        return new Point(Check.check_the_double("  x = "), Check.check_the_double("  y = "));
    }
}
