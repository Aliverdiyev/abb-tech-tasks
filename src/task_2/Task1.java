package task_2;

import java.util.Scanner;

class Task1 {

    void main() {
        numberSignChecker1();
        numberSignCheckerTernary();
        numberSignChecker();
        numberSignCheckerIO();
    }

    void numberSignChecker1() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double number = scanner.nextDouble();

        if (number > 0) {
            System.out.println("The number is positive.");
        } else if (number < 0) {
            System.out.println("The number is negative.");
        } else {
            System.out.println("The number is zero.");
        }
    }

    //    ternary method
    void numberSignCheckerTernary() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double number = scanner.nextDouble();

        String result = (number > 0) ? "The number is positive." :
                (number < 0) ? "The number is negative." :
                        "The number is zero.";
        System.out.println(result);
    }

    // try-with-resources block automatically closes the Scanner
    void numberSignChecker() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter a number: ");
            double number = scanner.nextDouble();

            if (number > 0) {
                System.out.println("The number is positive.");
            } else if (number < 0) {
                System.out.println("The number is negative.");
            } else {
                System.out.println("The number is zero.");
            }
        }
    }

    //    IO
    void numberSignCheckerIO() {
        String input = IO.readln("Enter a number: ");
        double number = Double.parseDouble(input);

        if (number > 0) {
            IO.println("The number is positive.");
        } else if (number < 0) {
            IO.println("The number is negative.");
        } else {
            IO.println("The number is zero.");
        }
    }
}