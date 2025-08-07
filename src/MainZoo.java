package animal;

public class MainZoo {
    public static void main(String[] args) {
        ZooManager zManager = new ZooManager();
        zManager.addAnimal(new Dog("Buddy", false));
        zManager.addAnimal(new Fish("Nemo", true));
        zManager.addAnimal(new Bird("Sparrow", false));
        zManager.addAnimal(new WildDuck("Ducky", true));

        System.out.println("== All Animals Speak ==");
        zManager.makeAllAnimalsSpeak();

        System.out.println("== All Swimmers Swim ==");
        zManager.letAllSwimmerSwim();

        System.out.println("== All Flyers Fly ==");
        zManager.letAllFlyerFly();

        System.out.println("== 列出瀕危動物 ==");
        zManager.listEndangeredAnimals();

        System.out.println("== 移除瀕危動物 ==");
        zManager.removeEndangeredAnimals();
    }
}
