package Inheritance;


class Animal1 {
    void eat() {
        System.out.println("Eating...");
    }
}

class Dog1 extends Animal1 {
    void bark() {
        System.out.println("Barking...");
    }
}

public class Single_Level_Inheritance {
    public static void main(String[] args) {
        Dog1 dog1 = new Dog1();
        dog1.bark();  // Calling method of Dog class
        dog1.eat();   // Calling method of Animal class (inherited)   
    }
}