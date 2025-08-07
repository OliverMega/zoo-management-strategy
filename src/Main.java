package animal;

public class Main {
    public static void main(String[] args) {
        Animal dog = new Dog("Buddy");
        dog.speak();
        dog.eat();

        Animal fish = new Fish("Nemo");
        fish.speak();
        fish.eat();

        Swimmable swimmer = new Fish("Goldy");
        swimmer.swim();
    }
}
