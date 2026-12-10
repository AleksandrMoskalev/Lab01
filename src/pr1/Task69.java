package pr1;

import java.util.Scanner;

public class Task69 {
    public static void main(String[] args) {
        System.out.println("Аргументы: " + java.util.Arrays.toString(args));
        int n;

        try {
            if (args.length == 1) {
                n = Integer.parseInt(args[0]);
            } else if (args.length == 0) {
                Scanner scanner = new Scanner(System.in);
                System.out.print("Введите целое число: ");
                n = scanner.nextInt();
            } else {
                System.out.println("Ошибка: требуется одно число");
                return;
            }
        } catch (Exception e) {
            System.out.println("Ошибка: введите целое число");
            return;
        }

        if (n == 0) {
            System.out.println("Нулевое число");
        } else if (n > 0 && n % 2 == 0) {
            System.out.println("Положительное четное число");
        } else if (n > 0 && n % 2 != 0) {
            System.out.println("Положительное нечетное число");
        } else if (n < 0 && n % 2 == 0) {
            System.out.println("Отрицательное четное число");
        } else {
            System.out.println("Отрицательное нечетное число");
        }
    }
}