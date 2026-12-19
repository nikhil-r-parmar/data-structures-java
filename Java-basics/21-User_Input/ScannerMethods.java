
// Two useful Scanner methods:
// - hasNext() checks whether another token is available.
// - hasNextInt() checks whether the next token is an integer

import java.util.Scanner;

public class ScannerMethods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        if(sc.hasNextInt()) {

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            while(sc.hasNext()) {

                System.out.print("Enter Roll No: ");
                int roll = sc.nextInt();

                if (sc.hasNextInt()) {
                    System.out.println("Age: " + age);
                    System.out.println("Name: " + name);
                    System.out.println("Roll Number: " + roll);

                } else {
                    System.out.println("Invalid roll number");
                }
            
            }

        } else {

            System.out.println("Invalid Age entered ");
        }

        sc.close();
    }
}
