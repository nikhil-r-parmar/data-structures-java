
// A school has an array with capacity for 6 student marks, but currently only 4 positions contain actual student marks.

public class CapacityVsUsed {
    public static void main(String[] args) {
        int[] marks = {65, 75, 85, 95, 0, 0};
        int count = 4;

        System.out.println("Array Capacity: " + marks.length);
        System.out.println("Used Elements: " + count);

        int sum = 0;
        System.out.println("\nCurrent Marks: ");
        for(int i=0; i<count; i++) {
            System.out.print(marks[i] + " ");
            sum += marks[i];
        }

        System.out.println("\n\nAverage Marks: " + (sum/count));

        marks[count] = 80;
        count++;

        System.out.println("\nAfter Adding New Marks: ");
        for(int i=0; i<count; i++) {
            System.out.print(marks[i] + " ");
            sum += marks[i];
        }
        System.out.println("\nUsed Elements: " + count);
    }
}
