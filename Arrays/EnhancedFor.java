
// A teacher stores marks of three students across three subjects in a 2D array.

// Write a Java program to display all marks and calculate the total using nested enhanced for loops.

public class EnhancedFor {
    public static void main(String[] args) {
        int[][] marks = {
            {70, 80, 90},
            {60, 75, 85},
            {95, 88, 92}
        };

        System.out.println("Student Marks: ");
        for(int[] mark1 : marks) {
            for (int mark2 : mark1) {
                System.out.print(mark2 + " ");
            }
            System.out.println();
        }

        int sum = 0;
        for(int[] mark1 : marks) {
            for(int mark2 : mark1) {
                sum += mark2;
            }
        }

        System.out.println("\nTotal Marks: " + sum);

    }
}
