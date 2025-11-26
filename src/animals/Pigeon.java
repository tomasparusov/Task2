package animals;

public class Pigeon extends Bird implements AnimalBehavior {

    private String species;

    public Pigeon() {
        super();
    }

    public Pigeon(String name, String species) {
        super();
        this.species = species;
    }

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public void eat() {
        System.out.println(getName() + " eats seeds.");
    }

    public void getVoice() {
        System.out.println(getName() + " coos.");
    }

    public void sleep() {
        System.out.println(getName() + " sleeps on a branch.");
    }

    public void move() {
        System.out.println(getName() + " flies.");
    }

    public void flyInCircle() {
        System.out.println(getName() + " flies in circles.");
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String toString() {
        return super.toString() + ", species='" + species + "'";
    }
}
