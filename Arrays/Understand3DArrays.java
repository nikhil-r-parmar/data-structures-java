
// Create an integer 3D array named marks with dimensions 2 × 2 × 2.

public class Understand3DArrays {
    public static void main(String[] args) {
        int[][][] marks = {
            {
                {70, 80},
                {60, 90}
            },
            {
                {85, 95},
                {75, 88}
            }
        };

        System.out.println("Number of Classes: " + marks.length);
        for(int i=0; i<marks.length; i++) {
            System.out.println("Number of Students: " + marks[i].length);
            System.out.println("\nClass " + (i+1) + ": ");

            for(int j=0; j<marks[i].length; j++){
                System.out.println("Number of Subjects: " + marks[i][j].length);
                System.out.print("Student " + (j+1) + ": ");

                for(int k=0; k<marks[i][j].length; k++) {
                    System.out.print(marks[i][j][k] + " ");

                }
                System.out.println();
            }
        }

    }
}