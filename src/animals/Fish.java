package animals;

public class Fish extends Animal {

    private String waterType; // fresh / salt

    public Fish() {
        super();
    }

    public Fish(String name, String waterType) {
        super(name);
        this.waterType = waterType;
    }

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public void eat() {
        System.out.println(getName() + " eats underwater food.");
    }

    public void getVoice() {
        System.out.println(getName() + " makes no sound.");
    }

    public void swim() {
        System.out.println(getName() + " swims.");
    }

    public String getWaterType() {
        return waterType;
    }

    public void setWaterType(String waterType) {
        this.waterType = waterType;
    }

    public String toString() {
        return super.toString() + ", waterType='" + waterType + "'";
    }
}
