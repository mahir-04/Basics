class animal {
    void sound() {
        System.out.println("Animal can make sound");
    }
}

class Mammal extends animal {  
    void walk() {  
        System.out.println("Mammals walk");  
    }  
}

class dog extends Mammal {  // Now dog extends Mammal to inherit the walk method
    void bark() {
        System.out.println("Bow bow");
    }
}

public class MultilevelInheritance { 
    public static void main(String[] args) {
        dog hi = new dog();

        hi.sound();  // Inherited from animal
        hi.walk();   // Inherited from Mammal
        hi.bark();   // Defined in dog class
    }
}
