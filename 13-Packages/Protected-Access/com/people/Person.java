
package com.people;

public class Person {
    protected int age;
    
    public Person(int age) {
        this.age = age;
    }

    public void displayAge() {
        System.out.println("Age: " + age);
    }
}
