package animal;

public class Dog extends Animal {
    public Dog(String name, boolean isEndangered) {
        super(name, isEndangered);
    }

    @Override
    public void speak() {
        System.out.println(name + " says: Woof!");
    }
}
