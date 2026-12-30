
/*
    inverted triangle numbers
    1234
    123
    12
    1
*/


public class Pattern6 {
    public static void printPattern(int n) {
        for(int i=1; i<=n; i++) {
            for(int j=n; j>=i; j--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        
    }
}
