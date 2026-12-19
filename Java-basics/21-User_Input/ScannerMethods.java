
// Two useful Scanner methods:
// - hasNext() checks whether another token is available.
// - hasNextInt() checks whether the next token is an integer

import java.util.Scanner;

public class ScannerMethods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");

        if (sc.hasNextInt()) {
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");

            String name = sc.nextLine();

            System.out.print("Enter Roll No: ");

            if (sc.hasNextInt()) {
                int roll = sc.nextInt();

                System.out.println("Age: " + age);
                System.out.println("Name: " + name);
                System.out.println("Roll Number: " + roll);

            } else {
                System.out.println("Invalid roll number");
            }

        } else {

            System.out.println("Invalid Age entered ");
        }

        sc.close();
    }
}
