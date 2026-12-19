
// BufferedReader.readLine() requires handling the checked IOException through a method declaration.

// Create a Java program using BufferedReader to read student details from the keyboard.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class BufferedReader {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter Name: ");
        String name = reader.readLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(reader.readLine());

        System.out.print("Enter CGPA: ");
        int cgpa = Integer.parseInt(reader.readLine());

        // Display the output
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);

    }
}
