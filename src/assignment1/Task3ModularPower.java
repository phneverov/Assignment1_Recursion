package assignment1;

import java.util.Scanner;

public class Task3ModularPower {
    private static long linearCalls;
    private static long fastCalls;

    public static long powerLinear(long a, int n, long m) {
        linearCalls++;
        if (n == 0) {
            return 1 % m;
        }
        return Math.floorMod(a, m) * powerLinear(a, n - 1, m) % m;
    }

    public static long powerFast(long a, int n, long m) {
        fastCalls++;
        if (n == 0) {
            return 1 % m;
        }
        long half = powerFast(a, n / 2, m);
        long square = half * half % m;
        if (n % 2 == 0) {
            return square;
        }
        return square * Math.floorMod(a, m) % m;
    }

    public static void run(Scanner in) {
        System.out.print("Enter a, n and m: ");
        long a = in.nextLong();
        int n = in.nextInt();
        long m = in.nextLong();
        in.nextLine();

        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (m < 1 || m > 1_000_000_000L) {
            throw new IllegalArgumentException("m must be between 1 and 1000000000");
        }

        linearCalls = 0;
        long linearResult = powerLinear(a, n, m);
        long linearCount = linearCalls;

        fastCalls = 0;
        long fastResult = powerFast(a, n, m);
        long fastCount = fastCalls;

        System.out.println(a + "^" + n + " mod " + m + " = " + linearResult + "  (powerLinear)");
        System.out.println(a + "^" + n + " mod " + m + " = " + fastResult + "  (powerFast)");
        System.out.println("powerLinear calls: " + linearCount);
        System.out.println("powerFast calls: " + fastCount);

        System.out.println();
        System.out.println("Measured calls for a = 3, m = 1000:");
        System.out.printf("%8s %14s %12s%n", "n", "powerLinear", "powerFast");
        for (int testN : new int[]{10, 100, 1000}) {
            linearCalls = 0;
            powerLinear(3, testN, 1000);
            long measuredLinear = linearCalls;

            fastCalls = 0;
            powerFast(3, testN, 1000);
            long measuredFast = fastCalls;

            System.out.printf("%8d %14d %12d%n", testN, measuredLinear, measuredFast);
        }
    }
}
