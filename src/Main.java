import java.util.Scanner;
import java.util.Arrays;
import pr1.Hello;
import pr1.Task18;
import pr1.Task29;
import pr1.Task58;
import pr1.Task69;

public class Main {
    public static void main(String[] args) {
        Hello.main(new String[0]);

        System.out.println();
        System.out.println("1. Задача 18");
        System.out.println("2. Задача 29");
        System.out.println("3. Задача 58");
        System.out.println("4. Задача 69");

        int choice;
        String[] taskArgs = new String[0];

        if (args.length > 0) {
            System.out.println("Аргументы: " + Arrays.toString(args));

            try {
                choice = Integer.parseInt(args[0]);
                taskArgs = Arrays.copyOfRange(args, 1, args.length);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: неверный номер задачи");
                return;
            }
        } else {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Выберите задачу: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число");
                return;
            }

            System.out.print("Введите данные задачи через пробел: ");
            taskArgs = scanner.nextLine().trim().split("\\s+");
        }

        if (choice == 1) {
            Task18.main(taskArgs);
        } else if (choice == 2) {
            Task29.main(taskArgs);
        } else if (choice == 3) {
            Task58.main(taskArgs);
        } else if (choice == 4) {
            Task69.main(taskArgs);
        } else {
            System.out.println("Ошибка: такой задачи нет");
        }
    }
}