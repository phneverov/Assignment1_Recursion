package assignment1;

import java.util.Scanner;

public class Task4Recurrence {
    private static long calls;

    public static long g(long p, long q, int n) {
        calls++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return g(p, q, n - 1) + g(p, q, n - 2);
    }

    public static void run(Scanner in) {
        System.out.print("Enter p, q and n: ");
        long p = in.nextLong();
        long q = in.nextLong();
        int n = in.nextInt();
        in.nextLine();

        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n > 30) {
            throw new IllegalArgumentException("n > 30 is too slow for the naive recursion without storing results");
        }

        calls = 0;
        long value = g(p, q, n);
        System.out.println("G(" + n + ") = " + value + "  (calls: " + calls + ")");

        System.out.println();
        System.out.println("Measured calls for p = " + p + ", q = " + q + ":");
        for (int testN : new int[]{5, 10, 15, 20}) {
            calls = 0;
            long measuredValue = g(p, q, testN);
            System.out.printf("G(%2d) = %d, calls = %d%n", testN, measuredValue, calls);
        }
    }
}
