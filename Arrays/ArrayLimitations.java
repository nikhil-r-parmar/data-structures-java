// write a program to demonstrate array limitations 
// An office stores employee IDs in an integer array with capacity for 6 employees. Currently, only 3 positions are used.

public class ArrayLimitations {
    public static void main(String[] args) {
        int[] employeeIds = {101, 102, 103, 0, 0, 0};
        int count = 3;

        System.out.println("Array Capacity: " + employeeIds.length);
        System.out.println("Used Positions: " + count);
        System.out.println("Unused Positions: " + (employeeIds.length - count));

        System.out.println("\nEmployee IDs: ");
        for(int i=0; i<count; i++) {
            System.out.print(employeeIds[i] + " ");
        }

        System.out.println("\n\nArray Limitation: ");
        System.out.println("The array has a fixed size");
        System.out.println((employeeIds.length - count) + " positions are currently unused");
        System.out.println("Increasing capacity requires creating another array.");;
    }
}
