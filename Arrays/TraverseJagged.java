
// Problem: A teacher wants to print every student's marks. Each student has a different number of subjects.

public class TraverseJagged {
    public static void main(String[] args) {
        int[][] marks = new int[3][];

        marks[0] = new int[2];
        marks[1] = new int[3];
        marks[2] = new int[1];

        marks[0][0] = 70; 
        marks[0][1] = 80;

        marks[1][0] = 60;
        marks[1][1] = 75;
        marks[1][2] = 85;

        marks[2][0] = 95;

        for(int i=0; i<marks.length; i++) {

            System.out.print("\nStudent " + (i+1) + ": ");
            for(int j=0; j<marks[i].length; j++) {
                System.out.print(marks[i][j] + " ");

            }
        }

    }
}
