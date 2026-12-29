

// - An abstract class is declared using the abstract keyword.
// - You cannot create an object directly from an abstract class.
// - An abstract class can contain abstract and concrete methods.
// - An abstract method has no method body.
// - A concrete subclass must implement all inherited abstract methods.

abstract class Shape {
    public abstract int calculateArea();

    public void display() {
        System.out.println("Calculating area...");
    }
}

class Rectangle extends Shape {
    int length, width;

    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public int calculateArea() {
        return length * width;
    }

}

class Square extends Shape {
    int side;

    Square(int side) {
        this.side = side;
    }

    public int calculateArea() {
        return side * side;
    }
}


public class AbstractClass {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 5);
        r.display();
        System.out.println("Rectangle Area: " + r.calculateArea());

        Square s = new Square(4);
        s.display();
        System.out.println("Square Area: " + s.calculateArea());
        
    }
}
