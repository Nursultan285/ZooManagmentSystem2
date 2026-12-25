import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("Astana Zoo", "Astana", 50);

        Animal lion1 = new Lion("Simba", 5, 190.5, true);
        Animal lion2 = new Lion("Mufasa", 9, 210.0, false);
        Animal tiger1 = new Tiger("Shere Khan", 7, 220.0, 95);
        Animal tiger2 = new Tiger("Rajah", 4, 180.0, 88);

        Zookeeper keeper = new Zookeeper("Alex", 6);

        zoo.addAnimal(lion1);
        zoo.addAnimal(lion2);
        zoo.addAnimal(tiger1);
        zoo.addAnimal(tiger2);

        System.out.println("\n--- Polymorphism (makeSound) ---");
        for (Animal a : zoo.getAnimals()) {
            a.makeSound();
        }

        System.out.println("\n--- Feeding ---");
        keeper.feedAnimal(lion1);

        System.out.println("\n--- Search by name (Simba) ---");
        System.out.println(zoo.findByName("Simba"));

        System.out.println("\n--- Filter by species (Lion) ---");
        System.out.println(Arrays.toString(zoo.filterBySpecies("Lion")));

        System.out.println("\n--- Filter by min age (>= 6) ---");
        System.out.println(Arrays.toString(zoo.filterByMinAge(6)));

        System.out.println("\n--- Sort by weight ---");
        zoo.sortByWeight();
        zoo.printAllAnimals();

        System.out.println("\n--- equals() and hashCode() ---");
        Animal lionCopy = new Lion("Simba", 5, 190.5, true);
        System.out.println("lion1.equals(lionCopy): " + lion1.equals(lionCopy));
        System.out.println("lion1 hashCode: " + lion1.hashCode());
        System.out.println("lionCopy hashCode: " + lionCopy.hashCode());

        System.out.println("\n--- Validation check ---");
        try {
            lion1.setAge(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}