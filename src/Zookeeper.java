import java.util.Objects;

public class Zookeeper {
    private String fullName;
    private int experienceYears;

    public Zookeeper(String fullName, int experienceYears) {
        setFullName(fullName);
        setExperienceYears(experienceYears);
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.equals("")) {
            throw new IllegalArgumentException("Full name cannot be empty");
        }
        this.fullName = fullName;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 0) {
            throw new IllegalArgumentException("Experience cannot be negative");
        }
        this.experienceYears = experienceYears;
    }

    public void feedAnimal(Animal animal) {
        System.out.println(fullName + " is feeding " + animal.getName());
    }

    @Override
    public String toString() {
        return "Zookeeper{fullName='" + fullName + "', experienceYears=" + experienceYears + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Zookeeper that = (Zookeeper) o;
        return experienceYears == that.experienceYears &&
                Objects.equals(fullName, that.fullName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, experienceYears);
    }
}