
// The office wants to insert employee 105 at index 1, then delete the employee at index 2.

public class InsertionDeletionCost {
    public static void main(String[] args) {
        int[] employeeIds = {101, 102, 103, 104, 0, 0};
        int count = 4;
        int last, shifted = 0;

        last = employeeIds[count-1];
        for(int i=count; i>1; i--) {
            employeeIds[i] = employeeIds[i-1];
            shifted++;
        }
        count++;
        employeeIds[count-1] = last;
        employeeIds[1] = 105;
        

        System.out.println("After Insertion:");
        for(int i=0; i<count; i++) {
            System.out.print(employeeIds[i] + " ");
        }
        System.out.println("\nInsertion Shifts: " + shifted);



        shifted=0;
        for(int i=2; i<count-1; i++) {
            employeeIds[i] = employeeIds[i+1];
            shifted++;
        }
        count--;


        System.out.println("\nAfter Deletion:");
        for(int i=0; i<count; i++) {
            System.out.print(employeeIds[i] + " ");
        }
        System.out.println("\nDeletion Shifts: " + shifted);
    }
}
