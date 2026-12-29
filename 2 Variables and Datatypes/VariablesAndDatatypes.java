
public class VariablesAndDatatypes {

    public static void main(String[] args) {

        // =====================================
        // 1. VARIABLES
        // =====================================

        // A variable is a container used to store data.
        // Syntax: dataType variableName = value;

        int age = 22;
        String name = "Rahul";
        double salary = 25000.50;

        System.out.println("===== VARIABLES =====");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);


        // =====================================
        // 2. PRIMITIVE DATA TYPES
        // =====================================

        /*
        A primitive data type in Java is a predefined, 
        built-in data type that directly holds a single simple value
        (like a number, character, or boolean) rather than an object reference. 
        Java has eight primitive data types, all named with reserved lowercase keywords 
        and stored directly in stack memory for fast access
        */

        // Integer types
        byte a = 10;              // 1 byte
        short b = 1000;           // 2 bytes
        int c = 50000;            // 4 bytes
        long d = 123456789L;      // 8 bytes (L suffix)

        // Decimal types
        float e = 10.5f;          // 4 bytes (f suffix)
        double f = 123.456;       // 8 bytes

        // Character type
        char g = 'A';             // 2 bytes

        // Boolean type
        boolean h = true;         // true or false

        System.out.println("\n===== PRIMITIVE DATA TYPES =====");
        System.out.println("byte: " + a);
        System.out.println("short: " + b);
        System.out.println("int: " + c);
        System.out.println("long: " + d);
        System.out.println("float: " + e);
        System.out.println("double: " + f);
        System.out.println("char: " + g);
        System.out.println("boolean: " + h);


        // =====================================
        // 3. NON-PRIMITIVE DATA TYPES
        // =====================================

        /*
        In Java, a non-primitive data type (also called a reference data type) 
        does not store the actual value directly in the variable. 
        Instead, it stores a memory address (reference) that points to an object located in heap memory.
        */
        // Examples: String, Arrays, Classes and Interfaces.

        String city = "Pune";

        int[] marks = {80, 90, 95};

        System.out.println("\n===== NON-PRIMITIVE DATA TYPES =====");
        System.out.println("String: " + city);
        System.out.println("Array first element: " + marks[0]);
        System.out.println("Array second element: " + marks[1]);
        System.out.println("Array third element: " + marks[2]);


        // =====================================
        // 4. LITERALS
        // =====================================

        // Literals are fixed values written directly in code.

        int number = 100;             // Integer literal
        double price = 99.99;         // Double literal
        float percentage = 85.5f;     // Float literal
        char letter = 'B';            // Character literal
        String message = "Hello";     // String literal
        boolean status = true;        // Boolean literal

        // Different integer literal formats
        int decimal = 100;            // Decimal
        int binary = 0b1010;          // Binary
        int octal = 012;              // Octal
        int hexadecimal = 0xA;        // Hexadecimal

        System.out.println("\n===== LITERALS =====");
        System.out.println("Integer: " + number);
        System.out.println("Double: " + price);
        System.out.println("Float: " + percentage);
        System.out.println("Character: " + letter);
        System.out.println("String: " + message);
        System.out.println("Boolean: " + status);
        System.out.println("Decimal: " + decimal);
        System.out.println("Binary: " + binary);
        System.out.println("Octal: " + octal);
        System.out.println("Hexadecimal: " + hexadecimal);


        // =====================================
        // 5. TYPE CASTING
        // =====================================

        // Type casting means manually converting
        // one data type into another data type.
        // It is generally used for narrowing conversion.

        double value = 25.75;

        // Converting double into int manually.
        // Decimal portion will be removed.
        int convertedValue = (int) value;

        System.out.println("\n===== TYPE CASTING =====");
        System.out.println("Original double: " + value);
        System.out.println("Converted int: " + convertedValue);


        // =====================================
        // 6. TYPE CONVERSION
        // =====================================

        // Type conversion means converting one data
        // type into another automatically.
        // Widening conversion happens automatically.

        int num = 100;

        // int is automatically converted into double.
        double result = num;

        System.out.println("\n===== TYPE CONVERSION =====");
        System.out.println("Original int: " + num);
        System.out.println("Converted double: " + result);


        // =====================================
        // 7. CONSTANTS (final)
        // =====================================

        // A constant is a variable whose value
        // cannot be changed after initialization.
        // The final keyword is used to declare constants.

        final double PI = 3.14159;
        final int MAX_MARKS = 100;

        System.out.println("\n===== CONSTANTS =====");
        System.out.println("PI: " + PI);
        System.out.println("Maximum Marks: " + MAX_MARKS);

        // PI = 3.14;
        // This will produce a compilation error
        // because PI is declared using final.

    }
}
