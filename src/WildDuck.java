package animal;

public class WildDuck extends Animal implements Flyable, Swimmable {
    public WildDuck(String name, boolean isEndangered) {
        super(name, isEndangered);
    }

    @Override
    public void speak() {
        System.out.println(name + " says Quack!");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming !");
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying!");
    }
}
