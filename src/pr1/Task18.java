package pr1;

import java.util.Scanner;

public class Task18 {
    public static void main(String[] args) {
        System.out.println("Аргументы: " + java.util.Arrays.toString(args));
        double a, b, c;

        try {
            if (args.length == 3) {
                a = Double.parseDouble(args[0]);
                b = Double.parseDouble(args[1]);
                c = Double.parseDouble(args[2]);
            } else if (args.length == 0) {
                Scanner scanner = new Scanner(System.in);

                System.out.print("Введите A: ");
                a = scanner.nextDouble();

                System.out.print("Введите B: ");
                b = scanner.nextDouble();

                System.out.print("Введите C: ");
                c = scanner.nextDouble();
            } else {
                System.out.println("Ошибка: требуется три числа");
                return;
            }
        } catch (Exception e) {
            System.out.println("Ошибка: введите числа");
            return;
        }

        if (!Double.isFinite(a) || !Double.isFinite(b)
                || !Double.isFinite(c)) {
            System.out.println("Ошибка: недопустимые числа");
            return;
        }

        if (c <= Math.min(a, b) || c >= Math.max(a, b)) {
            System.out.println("Ошибка: C должна находиться между A и B");
            return;
        }

        double ac = Math.abs(c - a);
        double bc = Math.abs(b - c);
        double result = ac * bc;

        System.out.println("Результат: " + result);
    }
}