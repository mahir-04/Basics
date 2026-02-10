class animal {
    void sound() {
        System.out.println("animal can make sound");
    }
}

class Mammal extends animal {
    void walk() {
        System.out.println("Mammals walk");
    }
}

class dog extends Mammal {
    void bark() {
        System.out.println("bow bow");
    }

}

class lion extends Mammal {
    void hello() {
        System.out.println("kwaaaw kwaaw");
    }

}

public class single {
    public static void main(String[] args) {

        lion li = new lion();
        dog d = new dog();

        li.sound();
        li.walk();
        li.hello();

        d.sound();
        d.walk();
        d.bark();

    }

}
