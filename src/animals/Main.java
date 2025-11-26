package animals;

public class Main {
    public static void main(String[] args) {

        Animal[] animalsArray = {
                new Dog("Rex", 5, 20.5, "Brown", "Shepherd"),
                new Pigeon("Sky", 2, 0.3, "Grey", "Rock"),
                new Blowfish("Bubu", 1, 0.5, "Saltwater", true)
        };

        System.out.println("=== ALL ANIMALS ===");
        for (Animal a : animalsArray) {
            System.out.println(a);
        }

        System.out.println("\n=== EAT & VOICE ===");
        for (Animal a : animalsArray) {
            a.eat();
            a.getVoice();
        }

        System.out.println("\n=== MOVEMENT BEHAVIOR ===");
        for (Animal a : animalsArray) {
            a.move();
        }

        System.out.println("\n=== ANIMAL NAMES ===");
        for (Animal a : animalsArray) {
            AnimalName.name(a.getName());
        }

        System.out.println("\n=== SLEEP BEHAVIOR ===");
        for (Animal a : animalsArray) {
            ((AnimalBehavior) a).sleep();
        }
    }
}
