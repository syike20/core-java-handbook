
public class ControlStatements {

    public static void main(String[] args) {

        // =====================================
        // 1. IF STATEMENT
        // =====================================
        // Executes code only when condition is true.

        int age = 20;

        System.out.println("===== IF =====");

        if (age >= 18) {
            System.out.println("You are eligible to vote");
        }


        // =====================================
        // 2. IF-ELSE STATEMENT
        // =====================================
        // If condition is true, if block executes.
        // Otherwise, else block executes.

        int number = 10;

        System.out.println("\n===== IF-ELSE =====");

        if (number % 2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }


        // =====================================
        // 3. ELSE-IF STATEMENT
        // =====================================
        // Used to check multiple conditions.

        int marks = 85;

        System.out.println("\n===== ELSE-IF =====");

        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 50) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }


        // =====================================
        // 4. SWITCH STATEMENT
        // =====================================
        // Used to select one option from multiple cases.
        // break prevents execution from continuing
        // into the next case.

        int day = 2;

        System.out.println("\n===== SWITCH =====");

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            default:
                System.out.println("Invalid Day");
        }


        // =====================================
        // 5. SWITCH EXPRESSION (JAVA 14+)
        // =====================================
        // Returns a value directly using switch.
        // Arrow (->) is used instead of case and break.

        int choice = 2;

        System.out.println("\n===== SWITCH EXPRESSION =====");

        String result = switch (choice) {
            case 1 -> "Java";
            case 2 -> "Python";
            case 3 -> "C++";
            default -> "Invalid Choice";
        };

        System.out.println("Selected Language: " + result);


        // =====================================
        // 6. BREAK STATEMENT
        // =====================================
        // Stops the loop immediately.

        System.out.println("\n===== BREAK =====");

        for (int i = 1; i <= 5; i++) {

            if (i == 4) {
                break;
            }

            System.out.println(i);
        }


        // =====================================
        // 7. CONTINUE STATEMENT
        // =====================================
        // Skips current iteration and moves
        // to the next iteration.

        System.out.println("\n===== CONTINUE =====");

        for (int i = 1; i <= 5; i++) {

            if (i == 3) {
                continue;
            }

            System.out.println(i);
        }

    }
}
