
// A lambda can declare parameter types explicitly.
// For example, (int a, int b) makes both parameter types clear.
// A lambda can also use a block body { }.

@FunctionalInterface
interface DiscountCalculator {
    double calculateDiscount(double price, double discountPercentage);
}

public class ExplicitParameters {
    public static void main(String[] args) {
        DiscountCalculator discount = (double price,double discountPercentage) -> {
            return price - (price * discountPercentage) / 100;
        };

        System.out.println("Final Price: " +discount.calculateDiscount(1000, 10));
    }
}
