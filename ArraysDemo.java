/*
An array in Java is a fixed-size container object that 
stores multiple values of the exact same data type under a single variable name.

    - Contigous memory allocation (back-to-back)
    - Fixed Length
    - Homogeneous Elements 
    - Automatic Default values
    - int[] arr is stored in stack containing reference to the original elements [10,20,30,40] in heap.
 */
import java.util.Arrays;

public class ArraysDemo {

    // Student class for Arrays of Objects
    static class Student {
        String name;
        int marks;

        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }

        public String toString() {
            return name + " - " + marks;
        }
    }

    public static void main(String[] args) {

        // =====================================
        // 1. ONE DIMENSIONAL ARRAY (1D)
        // =====================================
        // Stores multiple values in a single row.
        // Index starts from 0.

        System.out.println("===== 1D ARRAY =====");

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("First Element: " + numbers[0]);
        System.out.println("Third Element: " + numbers[2]);


        // =====================================
        // 2. TWO DIMENSIONAL ARRAY (2D)
        // =====================================
        // Stores data in rows and columns.
        // Example: Matrix or table.

        System.out.println("\n===== 2D ARRAY =====");

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };
        //arr.length - length of array 
        //arr[i].length - length of row 
        //arr[i][j].length - returns the length of the innermost 1D array stored at [i][j] , works only for 3D Arrays

        System.out.println("Element: " + matrix[0][1]);

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }


        // =====================================
        // 3. JAGGED ARRAY
        // =====================================
        // A 2D array where each row can have
        // a different number of columns.

        System.out.println("\n===== JAGGED ARRAY =====");

        int[][] jagged = {
            {10, 20},
            {30, 40, 50},
            {60, 70, 80, 90}
        };

        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }


        // =====================================
        // 4. THREE DIMENSIONAL ARRAY (3D)
        // =====================================
        // An array containing multiple 2D arrays.
        // Uses three indexes: [row][column][depth].

        System.out.println("\n===== 3D ARRAY =====");

        int[][][] cube = {
            {
                {1, 2},
                {3, 4}
            },
            {
                {5, 6},
                {7, 8}
            }
        };

        System.out.println("Element: " + cube[1][0][1]);

        for (int i = 0; i < cube.length; i++) {
            for (int j = 0; j < cube[i].length; j++) {
                for (int k = 0; k < cube[i][j].length; k++) {
                    System.out.print(cube[i][j][k] + " ");
                }
                System.out.println();
            }
        }


        // =====================================
        // 5. ARRAYS OF OBJECTS
        // =====================================
        // An array can store multiple objects
        // of the same class.

        System.out.println("\n===== ARRAYS OF OBJECTS =====");

        Student[] students = {
            new Student("Rahul", 90),
            new Student("Amit", 85),
            new Student("Priya", 95)
        };

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }


        // =====================================
        // 6. ENHANCED FOR LOOP
        // =====================================
        // Used to access array elements directly.
        // No need to use index.

        System.out.println("\n===== ENHANCED FOR LOOP =====");

        int[] marks = {70, 80, 90, 100};

        for (int mark : marks) {
            System.out.println(mark);
        }


        // =====================================
        // 7. ARRAYS UTILITY CLASS
        // =====================================
        // Arrays class belongs to java.util package.
        // Provides built-in methods to work with arrays.

        System.out.println("\n===== ARRAYS UTILITY CLASS =====");

        int[] arr = {40, 10, 30, 20};

        // sort() - Sorts array in ascending order
        Arrays.sort(arr);
        System.out.println("Sorted: " + Arrays.toString(arr));

        // toString() - Prints array elements
        System.out.println("Array: " + Arrays.toString(arr));

        // binarySearch() - Searches in a sorted array
        int index = Arrays.binarySearch(arr, 30);
        System.out.println("Index of 30: " + index);

        // copyOf() - Creates a copy of an array
        int[] copied = Arrays.copyOf(arr, 6);
        System.out.println("Copied: " + Arrays.toString(copied));

        // fill() - Fills all elements with a value
        int[] filled = new int[3];
        Arrays.fill(filled, 5);
        System.out.println("Filled: " + Arrays.toString(filled));

    }
}
