
// A teacher has marks of five students. Write a Java program that displays every mark and calculates their total using an enhanced for loop.
// The teacher also wants to know the index position of the mark 30.

public class ForEach {
    public static void main(String[] args) {
        int[] marks = {12, 25, 30, 18, 45};

        System.out.println("Student Marks: ");
        for(int mark : marks) {
            System.out.println(mark);
        }

        int total = 0;
        for(int mark : marks) {
            total += mark;
        }
        System.out.println("\nTotal Marks: " + total);

        for(int i=0; i<marks.length; i++) {
            if(marks[i] == 30) {
                System.out.println("\nIndex Position of 30: " + i);
            }
        }
    
    }
}
