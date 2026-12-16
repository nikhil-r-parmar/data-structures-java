
// Create a program demonstrating wrapper objects through Object references.

public class WrapperObject {
    public static void main(String[] args) {
        Integer var1 = 150;
        Double var2 = 45.5;

        System.out.println("Integer Object: " + var1);
        System.out.println("Double Object: " + var2);

        Object ref1 = var1;
        Object ref2 = var2;

        System.out.println("First is Integer: " + (ref1 instanceof Integer));

        Integer downcasted = (Integer) ref1;
        System.out.println("Integer primitive value: " + (downcasted.intValue()));

        System.out.println("Second is Double: " + (var2 instanceof Double));

        Double downDouble = (Double) var2;
        System.out.println("Double primitive value: " + downDouble.doubleValue());

    }
}
