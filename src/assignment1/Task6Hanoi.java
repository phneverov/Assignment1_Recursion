package assignment1;

import java.util.Scanner;

public class Task6Hanoi {
    private static long moves;
    private static long calls;

    public static void hanoi(int n, char from, char to, char via) {
        calls++;
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, via, to);
        moves++;
        System.out.println("disk " + n + ": " + from + " -> " + to);
        hanoi(n - 1, via, to, from);
    }

    public static void run(Scanner in) {
        System.out.print("Enter the number of disks: ");
        int n = in.nextInt();
        in.nextLine();

        if (n < 0) {
            throw new IllegalArgumentException("the number of disks must be non-negative");
        }
        if (n > 15) {
            throw new IllegalArgumentException("at most 15 disks, otherwise the output is too long");
        }

        moves = 0;
        calls = 0;
        hanoi(n, 'A', 'C', 'B');
        System.out.println("Total moves: " + moves + "  (2^" + n + " - 1 = " + ((1L << n) - 1) + ")");
        System.out.println("Function calls: " + calls);
    }
}
