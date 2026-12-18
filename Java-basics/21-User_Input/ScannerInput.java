
// Write a program that accepts the following user inputs in this exact order:
// 1. Student name (String, one word).
// 2. Age (int).
// 3. CGPA (double).
// 4. Is enrolled (boolean).

// Scanner is used to read input from the keyboard.

import java.util.Scanner;

public class ScannerInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        System.out.print("Enrolled? : ");
        boolean isEnrolled = sc.nextBoolean();

        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Enrolled: " + isEnrolled);

        sc.close();
    }
}
