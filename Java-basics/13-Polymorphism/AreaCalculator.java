
public class AreaCalculator {

    public static int calculateArea(int side) {
        return side * side;
    }

    public static int calculateArea(int length, int breadth) {
        return length * breadth;
    }

    public static void main(String[] args) {

        System.out.println("Area: " + calculateArea(18));
        System.out.println("Area: " + calculateArea(18, 45));
        
    }
}
