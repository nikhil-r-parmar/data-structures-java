
// A school stores student marks in an array. You need to insert a new mark at a specific position and then delete a mark from another position.

public class InsertionDeletion {
    public static void main(String[] args) {
        int[] marks = {70, 80, 90, 100, 0};
        int count = 4;

        // Insertion 85 at index 2

        int moved = 0;
        int last = marks[count-1];
        for(int i=2; i<count; i++) {         
            marks[i+1] = marks[i];
            marks[2] = 85;   
            moved++;
        }
        count++;
        marks[count-1] = last;

        System.out.println("After Insertion:");
        for(int i=0; i<count; i++) {
            System.out.print(marks[i] + " ");
        }
        System.out.println("\nElements Moves During Insertion: " + moved);



        // Delete the element at index 1

        moved = 0;
        last = marks[count-1];
        for(int i=1; i<count-1; i++) {
            marks[i] = marks[i+1];
            moved++;
        }
        count--;
        marks[count-1] = last;

        System.out.println("\nAfter Deletion:");
        for(int i=0; i<count; i++) {
            System.out.print(marks[i] + " ");
        }
        System.out.println("\nElements Moves During Deletion: " + moved);
    }
}
