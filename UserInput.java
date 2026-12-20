
/*
Scanner is used to take input from the user through the keyboard.
- Easy to understand and use.
- Can directly read different data types like int, double, String, etc.
- Belongs to the java.util package.
 */

/*
BufferedReader is also used to take input from the user, but it reads input as text (String).
- Generally faster than Scanner for text input.
- To read numbers, we need to convert the String into a number.
- Belongs to the java.io package.
 */
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class UserInput {

    public static void main(String[] args) throws IOException {

        // =====================================
        // 1. SCANNER CLASS
        // =====================================

        // Scanner is used to take input from the user.
        // It belongs to java.util package.

        // Creating Scanner object
        Scanner sc = new Scanner(System.in);

        System.out.println("===== SCANNER CLASS =====");

        // Taking String input (single word)
        System.out.print("Enter your name: ");
        String name = sc.next();

        // Taking integer input
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Taking float input
        System.out.print("Enter your percentage: ");
        float percentage = sc.nextFloat();

        // Taking double input
        System.out.print("Enter your salary: ");
        double salary = sc.nextDouble();

        // Taking long input
        System.out.print("Enter your mobile number: ");
        long mobile = sc.nextLong();

        // Taking character input
        System.out.print("Enter your grade: ");
        char grade = sc.next().charAt(0);

        // Taking boolean input
        System.out.print("Are you a student? (true/false): ");
        boolean student = sc.nextBoolean();

        // Taking complete line input
        // nextLine() reads the entire line including spaces.
        sc.nextLine(); // Consume leftover newline

        System.out.print("Enter your city: ");
        String city = sc.nextLine();

        // Display Scanner input
        System.out.println("\n--- Scanner Output ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);
        System.out.println("Salary: " + salary);
        System.out.println("Mobile: " + mobile);
        System.out.println("Grade: " + grade);
        System.out.println("Student: " + student);
        System.out.println("City: " + city);

        sc.close();


        // =====================================
        // 2. BUFFEREDREADER CLASS
        // =====================================

        // BufferedReader is used to read text input.
        // It belongs to java.io package.
        // It reads input efficiently using a buffer.

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        System.out.println("\n===== BUFFEREDREADER CLASS =====");

        // Reading String input
        System.out.print("Enter your name: ");
        String userName = br.readLine();

        // Reading integer input
        // readLine() returns String, so conversion is needed.
        System.out.print("Enter your age: ");
        int userAge = Integer.parseInt(br.readLine());

        // Reading float input
        System.out.print("Enter your percentage: ");
        float userPercentage = Float.parseFloat(br.readLine());

        // Reading double input
        System.out.print("Enter your salary: ");
        double userSalary = Double.parseDouble(br.readLine());

        // Reading long input
        System.out.print("Enter your mobile number: ");
        long userMobile = Long.parseLong(br.readLine());

        // Reading character input
        System.out.print("Enter your grade: ");
        char userGrade = br.readLine().charAt(0);

        // Reading boolean input
        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = Boolean.parseBoolean(br.readLine());

        // Display BufferedReader input
        System.out.println("\n--- BufferedReader Output ---");
        System.out.println("Name: " + userName);
        System.out.println("Age: " + userAge);
        System.out.println("Percentage: " + userPercentage);
        System.out.println("Salary: " + userSalary);
        System.out.println("Mobile: " + userMobile);
        System.out.println("Grade: " + userGrade);
        System.out.println("Student: " + isStudent);

        br.close();

    }
}
