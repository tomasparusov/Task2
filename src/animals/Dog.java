package animals;

public class Dog extends Mammal implements AnimalBehavior {

    private String breed;

    public Dog() {
        super();
    }

    public Dog(String name, String breed) {
        super();
        this.breed = breed;
    }

    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }

    public void sleep() {
        System.out.println(getName() + " sleeps in kennel.");
    }

    public void move() {
        System.out.println(getName() + " runs.");
    }

    public void getVoice() {
        System.out.println(getName() + " barks.");
    }

    public void fetch() {
        System.out.println(getName() + " fetches the stick.");
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String toString() {
        return super.toString() + ", breed='" + breed + "'";
    }
}
