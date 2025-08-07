package animal;

public class Fish extends Animal implements Swimmable{
    public Fish(String name, boolean isEndangered) {
        super(name, isEndangered);
    }

    @Override
    public void speak() {
        System.out.println(name + " says Blub!");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming!");
    }
}
