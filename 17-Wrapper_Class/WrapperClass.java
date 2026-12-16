
// - Wrapper objects allow primitive values to be treated as objects.
// - Boxing converts a primitive into its wrapper object.
// - Unboxing extracts the primitive value from a wrapper object.
// - Java can perform these conversions automatically.


// Create a program demonstrating explicit boxing, explicit unboxing, autoboxing, and auto-unboxing.

public class WrapperClass {
    public static void main(String[] args) {
        byte var1 = 1;
        short var2 = 10;
        int var3 = 10;
        long var4 = 1000;
        float var5 = 10.10f;
        double var6 = 10121.232;
        char var7 = 'N';
        boolean var8 = true;

        // explicit boxing
        Byte var11 = Byte.valueOf(var1);
        Short var22 = Short.valueOf(var2);
        Integer var33 = Integer.valueOf(var3);
        Long var44 = Long.valueOf(var4);
        Float var55 = Float.valueOf(var5);
        Double var66 = Double.valueOf(var6);
        Character var77 = Character.valueOf(var7);
        Boolean var88 = Boolean.valueOf(var8);

        System.out.println("Explicit Boxing: ");
        System.out.println(var11);
        System.out.println(var22);
        System.out.println(var33);
        System.out.println(var44);
        System.out.println(var55);
        System.out.println(var66);
        System.out.println(var77);
        System.out.println(var88);


        // explicit unboxing
        byte var111 = var11.byteValue();
        short var222 = var22.shortValue();
        int var333 = var33.intValue();
        long var444 = var44.longValue();
        float var555 = var55.floatValue();
        double var666 = var66.doubleValue();
        char var777 = var77.charValue();
        boolean var888 = var88.booleanValue();

        System.out.println("\nExplicit Unboxing: ");
        System.out.println(var111);
        System.out.println(var222);
        System.out.println(var333);
        System.out.println(var444);
        System.out.println(var555);
        System.out.println(var666);
        System.out.println(var777);
        System.out.println(var888);


        // auto boxing
        int value = 18;
        Integer boxed = value;
        System.out.println("\nAutoboxing: " + boxed); 

        // auto unboxing
        int unboxed = boxed;
        System.out.println("\nAuto-unboxing: " + unboxed); 
        

    }    
}
