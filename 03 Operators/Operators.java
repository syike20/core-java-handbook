
public class Operators {

    public static void main(String[] args) {

        // =====================================
        // 1. ARITHMETIC OPERATORS
        // =====================================
        
        // Used to perform mathematical operations.
        // Perform operations from left to right.
        // Priority : () -> * , / -> + , - 
        //-----------------------------------------------------------------------
        // Java evaluates right side of = first before cause conversion confusion
        // Example : double a = 7/2 * 9/2 
        // a = 4 because all the right side values are integer literals
        // to Solve : double a = 7.0/2 * 9/2 
        //-----------------------------------------------------------------------



        int a = 10;
        int b = 3;

        System.out.println("===== ARITHMETIC OPERATORS =====");

        System.out.println("Addition: " + (a + b));       // 13
        System.out.println("Subtraction: " + (a - b));    // 7
        System.out.println("Multiplication: " + (a * b)); // 30
        System.out.println("Division: " + (a / b));       // 3
        System.out.println("Modulus: " + (a % b));        // 1


        // =====================================
        // 2. ASSIGNMENT OPERATORS
        // =====================================

        // Used to assign or update values in variables.

        int x = 10;

        System.out.println("\n===== ASSIGNMENT OPERATORS =====");

        System.out.println("Original value: " + x);

        x += 5;  // x = x + 5
        System.out.println("After += : " + x); // 15

        x -= 3;  // x = x - 3
        System.out.println("After -= : " + x); // 12

        x *= 2;  // x = x * 2
        System.out.println("After *= : " + x); // 24

        x /= 4;  // x = x / 4
        System.out.println("After /= : " + x); // 6

        x %= 4;  // x = x % 4
        System.out.println("After %= : " + x); // 2


        // =====================================
        // 3. RELATIONAL OPERATORS
        // =====================================

        // Used to compare two values.
        // They return true or false.

        int p = 10;
        int q = 5;

        System.out.println("\n===== RELATIONAL OPERATORS =====");

        System.out.println("Equal to: " + (p == q));
        System.out.println("Not equal to: " + (p != q));
        System.out.println("Greater than: " + (p > q));
        System.out.println("Less than: " + (p < q));
        System.out.println("Greater or equal: " + (p >= q));
        System.out.println("Less or equal: " + (p <= q));


        // =====================================
        // 4. LOGICAL OPERATORS
        // =====================================

        // Used to combine or reverse boolean conditions.

        boolean condition1 = true;
        boolean condition2 = false;

        System.out.println("\n===== LOGICAL OPERATORS =====");

        System.out.println("Logical AND: "
                + (condition1 && condition2));

        System.out.println("Logical OR: "
                + (condition1 || condition2));

        System.out.println("Logical NOT: "
                + (!condition1));


        // =====================================
        // 5. BITWISE OPERATORS
        // =====================================

        // Used to perform operations on individual bits.

        int m = 5;  // Binary: 0101
        int n = 3;  // Binary: 0011

        System.out.println("\n===== BITWISE OPERATORS =====");

        System.out.println("Bitwise AND: " + (m & n));//0001
        System.out.println("Bitwise OR: " + (m | n)); //0111
        System.out.println("Bitwise XOR: " + (m ^ n));//0110
        System.out.println("Bitwise NOT: " + (~m));//1010 1100

        System.out.println("Left Shift: " + (m << 1)); 
        /*
        Original:   0 1 0 1   (5)
        Shifted:  0 1 0 1 0   (10)  <-- leftmost 0 drops off in fixed-width, 0 added on right
         */
        System.out.println("Right Shift: " + (m >> 1));
        /*
        Original:   0 1 0 1   (5)
        Shifted:    0 0 1 0   (2)   <-- rightmost 1 drops off, 0 added on left
        */
        System.out.println("Unsigned Right Shift: " + (m >>> 1));
        /*
        Original:   1 1 1 1 1 0 1 0   (-6)
        Shifted:    0 1 1 1 1 1 0 1   (125) <-- filled with 0, turning it positive
         */
        
        // =====================================
        // 6. UNARY OPERATORS
        // =====================================

        // Unary operators work with one operand.
        // Examples: +, -, ++, --, !, ~

        int number = 5;
        boolean flag = true;

        System.out.println("\n===== UNARY OPERATORS =====");

        System.out.println("Unary Plus: " + (+number));
        System.out.println("Unary Minus: " + (-number));

        System.out.println("Pre Increment: " + (++number));
        System.out.println("Post Increment: " + (number++));

        System.out.println("Current Value: " + number);

        System.out.println("Pre Decrement: " + (--number));
        System.out.println("Post Decrement: " + (number--));

        System.out.println("Logical NOT: " + (!flag));


        // =====================================
        // 7. TERNARY OPERATOR
        // =====================================

        // Ternary operator is a shorthand for if-else.
        // Syntax:
        // condition ? valueIfTrue : valueIfFalse;

        int age = 20;

        String result = (age >= 18)
                ? "Eligible to vote"
                : "Not eligible to vote";

        System.out.println("\n===== TERNARY OPERATOR =====");

        System.out.println("Age: " + age);
        System.out.println("Result: " + result);

        // Finding the largest number using ternary

        int num1 = 100;
        int num2 = 200;

        int largest = (num1 > num2) ? num1 : num2;

        System.out.println("Largest Number: " + largest);

    }
}
