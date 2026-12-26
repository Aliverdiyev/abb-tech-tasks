package task_2;

import java.util.Scanner;

class Task2 {
    void main() {
        findDayOfWeek1();
        findDayOfWeek2();
        findDayOfWeek3();
    }

    //        first method
    void findDayOfWeek1() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter day of week: ");
        int dayOfWeek = scanner.nextInt();

        if (dayOfWeek == 1) {
            System.out.println("Monday is the " + dayOfWeek + "st day of the week");
        } else if (dayOfWeek == 2) {
            System.out.println("Tuesday is the " + dayOfWeek + "nd day of the week");
        } else if (dayOfWeek == 3) {
            System.out.println("Wednesday is the " + dayOfWeek + "rd day of the week");
        } else if (dayOfWeek == 4) {
            System.out.println("Thursday is the " + dayOfWeek + "th day of the week");
        } else if (dayOfWeek == 5) {
            System.out.println("Friday is the " + dayOfWeek + "th day of the week");
        } else if (dayOfWeek == 6) {
            System.out.println("Saturday is the " + dayOfWeek + "th day of the week");
        } else if (dayOfWeek == 7) {
            System.out.println("Sunday is the " + dayOfWeek + "th day of the week");
        } else {
            System.out.println(dayOfWeek + " not a week day");
        }
    }

    //        second method
    void findDayOfWeek2() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter day of week: ");
        int dayOfWeek = scanner.nextInt();

        switch (dayOfWeek) {
            case 1:
                System.out.println("Monday is the " + dayOfWeek + "st day of the week");
                break;
            case 2:
                System.out.println("Tuesday is the " + dayOfWeek + "nd day of the week");
                break;
            case 3:
                System.out.println("Wednesday is the " + dayOfWeek + "rd day of the week");
                break;
            case 4:
                System.out.println("Thursday is the " + dayOfWeek + "th day of the week");
                break;
            case 5:
                System.out.println("Friday is the " + dayOfWeek + "th day of the week");
                break;
            case 6:
                System.out.println("Saturday is the " + dayOfWeek + "th day of the week");
                break;
            case 7:
                System.out.println("Sunday is the " + dayOfWeek + "th day of the week");
                break;
            default:
                System.out.println(dayOfWeek + " not a week day");
                break;
        }
    }

    void findDayOfWeek3() {
        String input = IO.readln("Enter a number (1-7): ");
        int dayNumber = Integer.parseInt(input);

        String day = switch (dayNumber) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid input. Please enter a number between 1 and 7.";
        };
        IO.println(day);
    }
}