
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


    }    
}
