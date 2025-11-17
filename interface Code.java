interface Animal {
    public void sound();   
}

interface FourLegs {
    public void walk();    
}

class Dog implements Animal, FourLegs {
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
    @Override
    public void walk() {
        System.out.println("Dog walking with 4 legs");
    }
}

class example1 {
    public static void main(String[] args) {

        Dog d = new Dog();
        d.sound();   
        d.walk();    
    }
}
