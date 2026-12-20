
public class Loops {

    public static void main(String[] args) {

        // =====================================
        // 1. WHILE LOOP
        // =====================================
        // Checks condition first.
        // Executes while condition is true.

        System.out.println("===== WHILE LOOP =====");

        int i = 1;

        while (i <= 5) {
            System.out.println(i);
            i++;
        }


        // =====================================
        // 2. DO-WHILE LOOP
        // =====================================
        // Executes at least once.
        // Checks condition after execution.

        System.out.println("\n===== DO-WHILE LOOP =====");

        int j = 1;

        do {
            System.out.println(j);
            j++;
        } while (j <= 5);


        // =====================================
        // 3. FOR LOOP
        // =====================================
        // Used when number of iterations is known.
        // Initialization, condition and update
        // are written in one line.

        System.out.println("\n===== FOR LOOP =====");

        for (int k = 1; k <= 5; k++) {
            System.out.println(k);
        }


        // =====================================
        // 4. ENHANCED FOR LOOP
        // =====================================
        // Used to access array or collection elements.
        // No need to manage index manually.

        System.out.println("\n===== ENHANCED FOR LOOP =====");

        int[] numbers = {10, 20, 30, 40, 50};

        for (int num : numbers) {
            System.out.println(num);
        }


        // =====================================
        // 5. NESTED LOOP
        // =====================================
        // A loop inside another loop.
        // Inner loop executes completely
        // for every iteration of outer loop.

        System.out.println("\n===== NESTED LOOP =====");

        for (int row = 1; row <= 3; row++) {

            for (int col = 1; col <= 3; col++) {
                System.out.print("* ");
            }

            System.out.println();
        }

    }
}
