
// A company uses multiple static blocks to initialize its shared company information.

class Company {
    static int companyCode;
    static int totalBranches;

    static {
        System.out.println("First Static Block");
        companyCode = 500;
    }

    static {
        System.out.println("Second Static Block");
        totalBranches = 10;
    }

    //Both static blocks execute in their written order, once during class initialization.
}

public class MultipleStaticBlock {
    public static void main(String[] args) {
        System.out.println("Main Method Started");
        System.out.println("Company Code: " + Company.companyCode);
        System.out.println("Total Branches: " + Company.totalBranches);

        Company c1 = new Company();
        Company c2 = new Company();

        System.out.println("Objects Created");
        
    }
}
