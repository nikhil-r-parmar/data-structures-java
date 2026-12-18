
// A teacher wants to increase every student's mark by 5.
// Write a Java program that demonstrates the difference between changing the enhanced loop variable and changing the actual array elements.

public class EnhancedForLimit {
    public static void main(String[] args) {
        int[] marks = {40, 50, 60, 70};

        for(int mark : marks) {
            mark += 5;
        }

        System.out.println("After changing enhanced loop variable:");
        for(int i=0; i<marks.length; i++) {
            System.out.println(marks[i]);
        }

        for(int i=0; i<marks.length; i++) {
            marks[i] += 5;
        }

        System.out.println("\nAfter updating actual array:");
        for(int mark : marks) {
            System.out.println(mark);
        }

    }
    
}
