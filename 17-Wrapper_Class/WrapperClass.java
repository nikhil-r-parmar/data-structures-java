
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
        Byte var11 = var1;
        Short var22 = var2;
        Integer var33 = var3;
        Long var44 = var4;
        Float var55 = var5;
        Double var66 = var6;
        Character var77 = var7;
        Boolean var88 = var8;

    }    
}
