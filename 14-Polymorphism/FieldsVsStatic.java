
// Understand the difference between dynamic method dispatch and reference-type resolution.

class Parent {
    String name = "Parent";

    public static void showType() {
        System.out.println(name + " Static");
    }

    public void showName() {
        System.out.println(name + " Method");
    }
}

public class FieldsVsStatic {
    public static void main(String[] args) {
        
    }
}
