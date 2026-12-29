
import java.util.Arrays;

public class Strings {

    public static void main(String[] args) {

        // =====================================
        // 1. STRING
        // =====================================
        // String is used to store text.
        // String is a non-primitive data type.

        System.out.println("===== STRING =====");

        String name = "Rahul";
        String language = "Java";

        System.out.println("Name: " + name);
        System.out.println("Language: " + language);


        // =====================================
        // 2. STRING POOL
        // =====================================
        // String Pool is a special memory area
        // where Java reuses string literals.

        System.out.println("\n===== STRING POOL =====");

        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println(s1 == s2); // true
        System.out.println(s1 == s3); // false

        // intern() returns the pooled String reference.
        System.out.println(s1 == s3.intern()); // true

        // == compares references.
        // equals() compares actual content.
        System.out.println(s1.equals(s3)); // true


        // =====================================
        // 3. IMMUTABLE STRINGS
        // =====================================
        // Immutable means cannot be changed.
        // Any modification creates a new String.

        System.out.println("\n===== IMMUTABLE STRING =====");

        String original = "Hello";

        original.concat(" Java");

        System.out.println("Original: " + original);

        // Storing the returned String
        original = original.concat(" Java");

        System.out.println("Updated: " + original);


        // =====================================
        // 4. MUTABLE STRINGS
        // =====================================
        // Mutable means the content can be changed.
        // StringBuilder and StringBuffer are mutable.

        System.out.println("\n===== MUTABLE STRINGS =====");

        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" Java");

        System.out.println("After append: " + sb);


        // =====================================
        // 5. STRINGBUILDER
        // =====================================
        // StringBuilder is mutable.
        // It is generally faster than StringBuffer.
        // It is not synchronized (not thread-safe).

        System.out.println("\n===== STRINGBUILDER =====");

        StringBuilder builder = new StringBuilder("Hello");

        builder.append(" Java");
        System.out.println("Append: " + builder);

        builder.insert(5, ",");
        System.out.println("Insert: " + builder);

        builder.replace(7, 11, "World");
        System.out.println("Replace: " + builder);

        builder.delete(5, 7);
        System.out.println("Delete: " + builder);

        builder.reverse();
        System.out.println("Reverse: " + builder);


        // =====================================
        // 6. STRINGBUFFER
        // =====================================
        // StringBuffer is also mutable.
        // It is synchronized (thread-safe).
        // Useful when multiple threads share a buffer.

        System.out.println("\n===== STRINGBUFFER =====");

        StringBuffer buffer = new StringBuffer("Hello");

        buffer.append(" Java");
        System.out.println("Append: " + buffer);

        buffer.insert(5, ",");
        System.out.println("Insert: " + buffer);

        buffer.reverse();
        System.out.println("Reverse: " + buffer);


        // =====================================
        // 7. STRING METHODS
        // =====================================
        // String class provides built-in methods
        // to perform operations on strings.

        System.out.println("\n===== STRING METHODS =====");

        String text = "Hello Java";

        // length() - Returns number of characters
        System.out.println("Length: " + text.length());

        // charAt() - Returns character at index
        System.out.println("Character: " + text.charAt(1));

        // substring() - Extracts part of a String
        System.out.println("Substring: " + text.substring(6));

        // toUpperCase() - Converts to uppercase
        System.out.println("Uppercase: " + text.toUpperCase());

        // toLowerCase() - Converts to lowercase
        System.out.println("Lowercase: " + text.toLowerCase());

        // contains() - Checks whether text exists
        System.out.println("Contains: " + text.contains("Java"));

        // startsWith() - Checks starting characters
        System.out.println("Starts With: " + text.startsWith("Hello"));

        // endsWith() - Checks ending characters
        System.out.println("Ends With: " + text.endsWith("Java"));

        // indexOf() - Returns index of character/text
        System.out.println("Index: " + text.indexOf("Java"));

        // replace() - Replaces characters or text
        System.out.println("Replace: " + text.replace("Java", "World"));

        // equals() - Compares String content
        System.out.println("Equals: " + text.equals("Hello Java"));

        // equalsIgnoreCase() - Ignores uppercase/lowercase
        System.out.println("Ignore Case: "
                + text.equalsIgnoreCase("hello java"));

        // trim() - Removes leading and trailing spaces
        String space = "  Java  ";
        System.out.println("Trim: " + space.trim());

        // split() - Splits a String into an array
        String fruits = "Apple,Banana,Mango";
        String[] arr = fruits.split(",");
        System.out.println("Split: " + Arrays.toString(arr));

        // isEmpty() - Checks whether String is empty
        String empty = "";
        System.out.println("Is Empty: " + empty.isEmpty());

    }
}
