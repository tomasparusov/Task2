package animals;

public class Blowfish extends Fish implements AnimalBehavior {

    private boolean poisonous;

    public Blowfish() {
        super();
    }

    public Blowfish(String name, String waterType, boolean poisonous) {
        super(name, waterType);
        this.poisonous = poisonous;
    }

    public Blowfish(String name, int age, double weight, String waterType, boolean poisonous) {
        super(name, age, weight, waterType);
        this.poisonous = poisonous;
    }

    public void sleep() {
        System.out.println(getName() + " sleeps near seabed.");
    }

    public void move() {
        System.out.println(getName() + " slowly swims near the bottom.");
    }

    public void eat() {
        System.out.println(getName() + " eats small crustaceans.");
    }

    public void getVoice() {
        System.out.println(getName() + " is silent.");
    }

    public void inflate() {
        System.out.println(getName() + " inflates to defend itself.");
    }

    public boolean isPoisonous() {
        return poisonous;
    }

    public void setPoisonous(boolean poisonous) {
        this.poisonous = poisonous;
    }

    public String toString() {
        return super.toString() + ", poisonous=" + poisonous;
    }
}
