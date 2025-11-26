package animals;

public class Mammal extends Animal {

    private String furColor;

    public Mammal() {
        super();
    }

    public Mammal(String name, String furColor) {
        super(name);
        this.furColor = furColor;
    }

    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }

    public void eat() {
        System.out.println(getName() + " eats like a mammal.");
    }

    public void getVoice() {
        System.out.println(getName() + " makes mammal sounds.");
    }

    public void nurseYoung() {
        System.out.println(getName() + " nurses its young.");
    }

    public String getFurColor() {
        return furColor;
    }

    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }

    public String toString() {
        return super.toString() + ", furColor='" + furColor + "'";
    }
}
