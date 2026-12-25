public class Tiger extends Animal {
    private int stripesCount;

    public Tiger(String name, int age, double weight, int stripesCount) {
        super(name, "Tiger", age, weight);
        setStripesCount(stripesCount);
    }

    public int getStripesCount() {
        return stripesCount;
    }

    public void setStripesCount(int stripesCount) {
        if (stripesCount < 0) {
            throw new IllegalArgumentException("Stripes count cannot be negative");
        }
        this.stripesCount = stripesCount;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: GRRR!");
    }

    @Override
    public String toString() {
        return super.toString() + " [stripes=" + stripesCount + "]";
    }
}