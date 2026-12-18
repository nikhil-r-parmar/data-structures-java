

// You can also use loops inside a lambda block body.

@FunctionalInterface
interface NumberProcessor {
    int calculateSum(int limit);
}

public class LoopsLogic {
    public static void main(String[] args) {
        NumberProcessor num = limit -> {
            int sum = 0;

            for(int i=1; i<=limit; i++) {
                sum += i;
            }

            return sum;
        };

        System.out.println("Sum from 1 to 5: " + num.calculateSum(5));
    }
}
