package util;

import java.util.Scanner;

public class InputUtil {

    public static int readInt(Scanner sc, String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.print("Ошибка! Введите число: ");
            sc.next();
        }
        int value = sc.nextInt();
        sc.nextLine(); // очистка буфера
        return value;
    }

    public static String readString(Scanner sc, String message) {
        System.out.print(message);
        return sc.nextLine();
    }
}
