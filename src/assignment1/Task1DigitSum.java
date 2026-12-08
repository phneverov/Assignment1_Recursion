package assignment1;

import java.util.Scanner;

public class Task1DigitSum {
    private static long calls;

    public static long digitSum(long n, int base) {
        calls++;
        if (n < base) {
            return n;
        }
        return n % base + digitSum(n / base, base);
    }

    public static void run(Scanner in) {
        System.out.print("Enter n and base: ");
        long n = in.nextLong();
        int base = in.nextInt();
        in.nextLine();

        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (base < 2) {
            throw new IllegalArgumentException("base must be at least 2");
        }

        calls = 0;
        long sum = digitSum(n, base);
        System.out.println("Sum of digits of " + n + " in base " + base + " = " + sum);
        System.out.println("Function calls: " + calls);
    }
}
