package Inheritance;

  class Animal {
    void eat() {
        System.out.println("Eating...");
    }
}

  class Dog extends Animal {
   final void bark() {
        System.out.println("Barking...");
    }
}


 class Puppy extends Dog {
    void weep() {
        System.out.println("Weeping...");
    }
}

public class MultiLevel_Inheritance {
    public static void main(String[] args) {  
        Puppy puppy = new Puppy();
        puppy.weep();  // Calling method of Puppy class
        puppy.bark();  // Calling method of Dog class (inherited)  
        puppy.eat();   // Calling method of Animal class (inherited)  
    
    	
    	
    }   
}