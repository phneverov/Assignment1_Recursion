package assignment1;

import java.util.Scanner;

public class Task7Stairs {
    private static long calls;

    public static long climbWays(int stairs) {
        calls++;
        if (stairs == 0) {
            return 1;
        }
        if (stairs < 0) {
            return 0;
        }
        return climbWays(stairs - 1) + climbWays(stairs - 2) + climbWays(stairs - 3);
    }

    public static void run(Scanner in) {
        System.out.print("Enter n: ");
        int n = in.nextInt();
        in.nextLine();

        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n > 25) {
            throw new IllegalArgumentException("n > 25 is too slow for the naive recursion without storing results");
        }

        calls = 0;
        long ways = climbWays(n);
        System.out.println("Ways to climb " + n + " stairs with steps 1, 2, 3 = " + ways);
        System.out.println("Function calls: " + calls);

        System.out.println();
        System.out.println("Measured calls for three different inputs:");
        for (int testN : new int[]{5, 10, 15}) {
            calls = 0;
            long measuredWays = climbWays(testN);
            System.out.printf("n = %2d: ways = %d, calls = %d%n", testN, measuredWays, calls);
        }
    }
}
