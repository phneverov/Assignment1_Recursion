package assignment1;

import java.util.Scanner;

public class Task5Mystery {
    private static long calls;

    public static void mystery(int n) {
        calls++;
        if (n <= 0) {
            return;
        }
        System.out.print(n + " ");
        mystery(n - 2);
        System.out.print(n + " ");
    }

    public static void run(Scanner in) {
        System.out.print("Enter v: ");
        int v = in.nextInt();
        in.nextLine();

        if (v < 0) {
            throw new IllegalArgumentException("v must be non-negative");
        }

        calls = 0;
        System.out.print("mystery(v + 3) = mystery(" + (v + 3) + "): ");
        mystery(v + 3);
        System.out.println();
        System.out.println("Function calls: " + calls);
    }
}
