package assignment1;

import java.util.Scanner;

public class Task2ArrayMax {
    private static long calls;

    public static int max(int[] values, int index) {
        calls++;
        if (index == values.length - 1) {
            return values[index];
        }
        int rest = max(values, index + 1);
        return Math.max(values[index], rest);
    }

    public static void run(Scanner in) {
        System.out.print("Enter the number of elements: ");
        int size = in.nextInt();
        if (size <= 0) {
            throw new IllegalArgumentException("the array must have at least one element");
        }
        if (size > 5000) {
            throw new IllegalArgumentException("at most 5000 elements, otherwise recursion is too deep");
        }

        int[] values = new int[size];
        System.out.print("Enter " + size + " integers: ");
        for (int i = 0; i < size; i++) {
            values[i] = in.nextInt();
        }
        in.nextLine();

        calls = 0;
        int result = max(values, 0);
        System.out.println("Maximum = " + result);
        System.out.println("Function calls: " + calls);
    }
}
