package animal;

public class Bird extends Animal implements Flyable{
    public Bird (String name, boolean isEndangered) {
        super(name, isEndangered);
    }

    @Override
    public void speak() {
        System.out.println(name + " says Chrip!");
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying!");
    }
}
