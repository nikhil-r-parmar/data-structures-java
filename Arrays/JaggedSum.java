
// A teacher wants to calculate the total marks obtained by each student. Every student has a different number of subjects.

public class JaggedSum {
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
            System.out.print("\nStudent " + (i+1) + " Total: ");
            int sum = 0;
            for(int j=0; j<marks[i].length; j++) {
                sum += marks[i][j];
            }
            System.out.print(sum);
        }


    }
}
