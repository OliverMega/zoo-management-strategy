package animal;

public abstract class Animal {
    protected String name;
    protected boolean isEndangered;

    public Animal(String name, boolean isEndangered) {
        this.name = name;
        this.isEndangered = isEndangered;
    }

    public boolean isEndangered() {
        return isEndangered;
    }

    public void setEndangered(boolean endangered) {
        isEndangered = endangered;
    }

    public abstract void speak();

    public void eat() {
        System.out.println(name + " is eating.");
    }
}
