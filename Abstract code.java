abstract class Animal {
    String sound1;

    void sound() {
        System.out.println("Animal sounds " + sound1);
    }
}

class Dog extends Animal  {

    @Override
    void sound() {
        System.out.println("Dog sounds " + sound1);
    }
}

public class example2 {
    public static void main(String[] args) {

        Dog d = new Dog();
        d.sound1 = "barks";    
        d.sound();
    }
}
