package animal;

import java.util.ArrayList;
import java.util.List;

public class ZooManager {
    private List<Animal> animals = new ArrayList<>();

    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public void makeAllAnimalsSpeak() {
        for (Animal animal : animals) {
            animal.speak();
        }
    }

    public void letAllSwimmerSwim() {
        for (Animal animal : animals) {
            if (animal instanceof Swimmable) {
                System.out.println(animal.name + " is a swimmer");
            }
        }
    }

    public void letAllFlyerFly() {
        for (Animal animal : animals) {
            if (animal instanceof Flyable) {
                ((Flyable)animal).fly();
            }
        }
    }

    public void listEndangeredAnimals() {
        System.out.println("== Endangered Animals ==");
        for (Animal animal : animals) {
            if (animal.isEndangered()) {
                System.out.println(animal.name + " is endangered!");
            }
        }
    }

    public void removeEndangeredAnimals() {
        animals.removeIf(Animal::isEndangered);
        System.out.println("所有瀕危動物已移除");
    }
}
