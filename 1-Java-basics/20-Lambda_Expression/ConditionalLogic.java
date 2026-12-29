// A lambda block body can contain conditions and multiple statements.

@FunctionalInterface
interface ResultChecker {
    String checkResult(int marks);
}

public class ConditionalLogic {
    public static void main(String[] args) {
        ResultChecker result = (int marks) -> {
            if (marks>=40) {
                return "Pass";
            } else {
                return "Fail";
            }
        };

        System.out.println("Marks 75: " + result.checkResult(75));
        System.out.println("Marks 30: " + result.checkResult(30));

    }    
}
