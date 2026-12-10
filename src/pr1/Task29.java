package pr1;

import java.util.Scanner;

public class Task29 {
    public static void main(String[] args) {
        System.out.println("Аргументы: " + java.util.Arrays.toString(args));
        double alpha;

        try {
            if (args.length == 1) {
                alpha = Double.parseDouble(args[0]);
            } else if (args.length == 0) {
                Scanner scanner = new Scanner(System.in);
                System.out.print("Введите угол в градусах: ");
                alpha = scanner.nextDouble();
            } else {
                System.out.println("Ошибка: требуется одно число");
                return;
            }
        } catch (Exception e) {
            System.out.println("Ошибка: введите число");
            return;
        }

        if (!Double.isFinite(alpha) || alpha < 0 || alpha >= 360) {
            System.out.println("Ошибка: недопустимый угол");
            return;
        }

        double beta = alpha * Math.PI / 180;

        System.out.println("Угол в радианах: " + beta);
    }
}