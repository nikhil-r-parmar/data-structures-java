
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

class Child extends Parent {
    String name = "Child";

    public static void showType() {
        System.out.println(this.name + " Static");
    }

    public void showName() {
        System.out.println(this.name + " Method");
    }
}

public class FieldsVsStatic {
    public static void main(String[] args) {
        Parent p = new Child();
        System.out.println(p.name);
        p.showType();
        p.showName();

        Child c = new Child();
        System.out.println(c.name);
        c.showType();
        c.showName();
    }
}
