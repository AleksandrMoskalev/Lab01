package pr1;

import java.util.Scanner;

public class Task58 {
    public static void main(String[] args) {
        System.out.println("Аргументы: " + java.util.Arrays.toString(args));
        int a, b, c;

        try {
            if (args.length == 3) {
                a = Integer.parseInt(args[0]);
                b = Integer.parseInt(args[1]);
                c = Integer.parseInt(args[2]);
            } else if (args.length == 0) {
                Scanner scanner = new Scanner(System.in);

                System.out.print("Введите первое число: ");
                a = scanner.nextInt();

                System.out.print("Введите второе число: ");
                b = scanner.nextInt();

                System.out.print("Введите третье число: ");
                c = scanner.nextInt();
            } else {
                System.out.println("Ошибка: требуется три числа");
                return;
            }
        } catch (Exception e) {
            System.out.println("Ошибка: введите целые числа");
            return;
        }

        if (a == b && a != c) {
            System.out.println("Ответ: 3");
        } else if (a == c && a != b) {
            System.out.println("Ответ: 2");
        } else if (b == c && b != a) {
            System.out.println("Ответ: 1");
        } else {
            System.out.println("Ошибка: два числа должны быть равны");
        }
    }
}