
/*
    triangle pattern of stars
    1
    12
    123
    1234
*/

import java.util.Scanner;

public class Pattern3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in)

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        printPattern(n);
    }
}
