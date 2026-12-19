
// BufferedReader.readLine() requires handling the checked IOException through a method declaration.

// Create a Java program using BufferedReader to read student details from the keyboard.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class BufferedReader {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));


    }
}
