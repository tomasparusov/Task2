package animals;

public class Bird extends Animal {

    private String featherColor;

    public Bird() {
        super();
    }

    public Bird(String name, String featherColor) {
        super(name);
        this.featherColor = featherColor;
    }

    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    public void eat() {
        System.out.println(getName() + " pecks grains.");
    }

    public void getVoice() {
        System.out.println(getName() + " whistles.");
    }

    public void buildNest() {
        System.out.println(getName() + " builds a nest.");
    }

    public String getFeatherColor() {
        return featherColor;
    }

    public void setFeatherColor(String featherColor) {
        this.featherColor = featherColor;
    }

    public String toString() {
        return super.toString() + ", featherColor='" + featherColor + "'";
    }
}
