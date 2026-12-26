package task_2;

import java.util.Scanner;

class Task5 {
    void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Enter your gender (M or F): ");
        char gender = scanner.next().toUpperCase().charAt(0);

        scanner.close();

        if (age < 18) {
            System.out.println("Access denied");
        } else {
            if (gender == 'M') {
                System.out.println("Male access granted");
            } else if (gender == 'F') {
                System.out.println("Female access granted");
            } else {
                System.out.println("Invalid gender entered");
            }
        }
    }
}