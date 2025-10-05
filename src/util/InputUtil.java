package util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner sc = new Scanner(System.in);

    public static int readInt(String msg) {
        System.out.print(msg);
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    public static double readDouble(String msg) {
        System.out.print(msg);
        double value = sc.nextDouble();
        sc.nextLine();
        return value;
    }

    public static String readString(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
}
