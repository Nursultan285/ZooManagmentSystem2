import java.util.Arrays;
import java.util.Objects;

public class Zoo {
    private String name;
    private String city;
    private int maxCapacity;
    private Animal[] animals;
    private int animalCount;

    public Zoo(String name, String city, int maxCapacity) {
        setName(name);
        setCity(city);
        setMaxCapacity(maxCapacity);
        this.animals = new Animal[maxCapacity];
        this.animalCount = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.equals("")) {
            throw new IllegalArgumentException("Zoo name cannot be empty");
        }
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        if (city == null || city.equals("")) {
            throw new IllegalArgumentException("City cannot be empty");
        }
        this.city = city;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Max capacity must be positive");
        }
        this.maxCapacity = maxCapacity;
    }

    public Animal[] getAnimals() {
        return Arrays.copyOf(animals, animalCount);
    }

    public void addAnimal(Animal animal) {
        if (animalCount >= maxCapacity) {
            System.out.println("Zoo is full!");
            return;
        }
        animals[animalCount] = animal;
        animalCount++;
        System.out.println(animal.getName() + " added to " + name);
    }

    public Animal findByName(String name) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equals(name)) {
                return animals[i];
            }
        }
        return null;
    }

    public Animal[] filterBySpecies(String species) {
        Animal[] temp = new Animal[animalCount];
        int count = 0;
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getSpecies().equals(species)) {
                temp[count] = animals[i];
                count++;
            }
        }
        return Arrays.copyOf(temp, count);
    }

    public Animal[] filterByMinAge(int minAge) {
        Animal[] temp = new Animal[animalCount];
        int count = 0;
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getAge() >= minAge) {
                temp[count] = animals[i];
                count++;
            }
        }
        return Arrays.copyOf(temp, count);
    }

    public void sortByWeight() {
        for (int i = 0; i < animalCount - 1; i++) {
            for (int j = 0; j < animalCount - 1 - i; j++) {
                if (animals[j].getWeight() > animals[j + 1].getWeight()) {
                    Animal temp = animals[j];
                    animals[j] = animals[j + 1];
                    animals[j + 1] = temp;
                }
            }
        }
    }

    public void sortByAge() {
        for (int i = 0; i < animalCount - 1; i++) {
            for (int j = 0; j < animalCount - 1 - i; j++) {
                if (animals[j].getAge() > animals[j + 1].getAge()) {
                    Animal temp = animals[j];
                    animals[j] = animals[j + 1];
                    animals[j + 1] = temp;
                }
            }
        }
    }

    public void printAllAnimals() {
        for (int i = 0; i < animalCount; i++) {
            System.out.println(animals[i]);
        }
    }

    @Override
    public String toString() {
        return "Zoo{name='" + name + "', city='" + city + "', maxCapacity=" + maxCapacity +
                ", animalCount=" + animalCount + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Zoo zoo = (Zoo) o;
        return maxCapacity == zoo.maxCapacity &&
                Objects.equals(name, zoo.name) &&
                Objects.equals(city, zoo.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, city, maxCapacity);
    }
}