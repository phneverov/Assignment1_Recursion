package assignment1;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        if (args.length == 1) {
            runTask(args[0], input);
            return;
        }

        while (true) {
            System.out.println();
            System.out.println("Algorithms and Data Structures - Assignment 1: Recursion");
            System.out.println("  1 - sum of digits of n in base b");
            System.out.println("  2 - maximum of an array");
            System.out.println("  3 - a^n mod m (two recursive versions)");
            System.out.println("  4 - G(n) = G(n-1) + G(n-2)");
            System.out.println("  5 - mystery(v + 3)");
            System.out.println("  6 - Tower of Hanoi");
            System.out.println("  7 - ways to climb n stairs (variant 5)");
            System.out.println("  0 - exit");
            System.out.print("Choose a task: ");

            if (!input.hasNextLine()) {
                return;
            }
            String choice = input.nextLine().trim();
            if (choice.equals("0")) {
                return;
            }
            runTask(choice, input);
        }
    }

    private static void runTask(String choice, Scanner input) {
        try {
            switch (choice) {
                case "1" -> Task1DigitSum.run(input);
                case "2" -> Task2ArrayMax.run(input);
                case "3" -> Task3ModularPower.run(input);
                case "4" -> Task4Recurrence.run(input);
                case "5" -> Task5Mystery.run(input);
                case "6" -> Task6Hanoi.run(input);
                case "7" -> Task7Stairs.run(input);
                default -> System.out.println("Unknown task: " + choice);
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: expected a number.");
            input.nextLine();
        } catch (NoSuchElementException e) {
            System.out.println("Error: not enough input.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (StackOverflowError e) {
            System.out.println("Error: StackOverflowError - the recursion is too deep.");
        }
    }
}
