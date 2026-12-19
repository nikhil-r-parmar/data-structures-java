
// BufferedReader.readLine() requires handling the checked IOException through a method declaration.

// Create a Java program using BufferedReader to read student details from the keyboard.

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BufferedReader {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        String name = reader.readLine();
        int age = Integer.parseInt(reader.readLine().trim());
        double cgpa = Double.parseDouble(reader.readLine().trim()); // 4. Changed to double & Double.parseDouble()

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);

        // Display the output
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);

    }
}
