
public class Methods {

    // Class-level variable (static scope)
    static int classValue = 100;

    // Instance variable
    int instanceValue = 200;
    //a non-static variable declared inside a class, outside of any method, constructor, or block.


    public static void main(String[] args) {

        // =====================================
        // 1. METHODS
        // =====================================
        // A method is a block of code that performs a task.
        // We call a method to execute it.
        // Supporting reusability and Do not repeat yourself principle 

        System.out.println("===== METHODS =====");

        greet();


        // =====================================
        // 2. PARAMETERS & ARGUMENTS 
        // =====================================
        // Parameters are the variables defined in a method declaration
        // Arguments are the actual values passed into that method when it is called

        System.out.println("\n===== PARAMETERS =====");

        displayName("Rahul");


        // =====================================
        // 3. RETURN VALUES
        // =====================================
        // A return value sends a result back
        // from a method to the caller.

        System.out.println("\n===== RETURN VALUES =====");

        int result = add(10, 20);

        System.out.println("Sum: " + result);


        // =====================================
        // 4. PASS BY VALUE
        // =====================================
        // Java always uses pass by value.
        // A copy of the variable's value is passed.
        // Changes inside the method do not change
        // the original primitive variable.

        System.out.println("\n===== PASS BY VALUE =====");

        int number = 10;

        System.out.println("Before method: " + number);

        changeValue(number);

        System.out.println("After method: " + number);


        // =====================================
        // 5. METHOD OVERLOADING
        // =====================================
        // Same method name with different
        // parameter lists (number or types).

        System.out.println("\n===== METHOD OVERLOADING =====");

        System.out.println("Integer addition: " + add(5, 10));

        System.out.println("Double addition: " + add(5.5, 10.5));

        System.out.println("Three numbers addition: "
                + add(5, 10, 15));


        // =====================================
        // 6. RECURSION
        // =====================================
        // A method calling itself is called recursion.
        // A base condition stops recursion.

        System.out.println("\n===== RECURSION =====");

        int factorial = fact(5);

        System.out.println("Factorial of 5: " + factorial);


        // =====================================
        // 7. SCOPE
        // =====================================
        // Scope means where a variable can be accessed.

        System.out.println("\n===== SCOPE =====");

        // Accessing static variable
        System.out.println("Class variable: " + classValue);

        // Accessing instance variable
        Methods obj = new Methods();
        System.out.println("Instance variable: "
                + obj.instanceValue);

        // Local variable
        int localValue = 50;
        System.out.println("Local variable: " + localValue);

        // Block scope
        if (true) {
            int blockValue = 30;
            System.out.println("Block variable: " + blockValue);
        }

        // blockValue cannot be accessed outside the if block.
    }


    // =====================================
    // METHOD EXAMPLE
    // =====================================

    static void greet() {
        System.out.println("Hello, Welcome to Java!");
    }


    // =====================================
    // PARAMETER EXAMPLE
    // =====================================

    static void displayName(String name) {
        System.out.println("Name: " + name);
    }


    // =====================================
    // RETURN VALUE EXAMPLE
    // =====================================

    //static int add(int a, int b) {
    //    return a + b;
    //}


    // =====================================
    // PASS BY VALUE EXAMPLE
    // =====================================

    static void changeValue(int num) {
        num = 50;
        System.out.println("Inside method: " + num);
    }


    // =====================================
    // METHOD OVERLOADING EXAMPLES
    // =====================================

    // Two integer parameters
    static int add(int a, int b) {
        return a + b;
    }

    // Two double parameters
    static double add(double a, double b) {
        return a + b;
    }

    // Three integer parameters
    static int add(int a, int b, int c) {
        return a + b + c;
    }


    // =====================================
    // RECURSION EXAMPLE
    // =====================================

    static int fact(int n) {

        // Base condition
        if (n == 1 || n == 0) {
            return 1;
        }

        // Recursive call
        return n * fact(n - 1);
    }

}
