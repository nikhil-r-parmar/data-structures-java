
// Write a program demonstrating tWrapper Class Comparison Pitfalls.

public class ComparisionPitfalls {
    public static void main(String[] args) {
        Integer obj1 = 100;
        Integer obj2 = 100;

        Integer obj3 = 200;
        Integer obj4 = 200;

        System.out.println("100 using ==: " + (obj1 == obj2));
        System.out.println("100 using equals(): " + (obj1.equals(obj2)));

        System.out.println("200 using ==: " + (obj3 == obj4));
        System.out.println("200 using equals(): " + (obj3.equals(obj4)));

        Integer obj5 = null;
        System.out.println("Null wrapper: " + (obj5 == null));

        
    }
}