
// A school initially stores marks of three students. Later, one more student joins.

// Java arrays have a fixed size after creation. To increase capacity, create a larger array and copy the existing elements manually.

public class UnderstandingFixedSize {
    public static void main(String[] args) {
        int[] marks = new int[3];
        marks[0] = 70;
        marks[1] = 80;
        marks[2] = 90;

        int[] newMarks = new int[5];

        for (int i=0; i<marks.length; i++) {
            newMarks[i] = marks[i];
        }

        newMarks[3] = 85;
        newMarks[4] = 95;

        System.out.println("Old Array Length: " + marks.length); 
        System.out.println("New Array Length: " + newMarks.length); 

        System.out.println("\nUpdated Marks:");
        for(int i=0; i<newMarks.length; i++) {
            System.out.println(newMarks[i]);
        }

    }
}
