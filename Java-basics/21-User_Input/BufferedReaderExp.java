import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BufferedReaderExp {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        // readLine() reads a line of text and returns null when end-of-file (EOF) is reached
        String name = reader.readLine();
        int age = Integer.parseInt(reader.readLine());
        double cgpa = Double.parseDouble(reader.readLine());

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
    }
}
