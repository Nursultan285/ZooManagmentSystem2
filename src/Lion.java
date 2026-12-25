public class Lion extends Animal {
    private boolean alpha;

    public Lion(String name, int age, double weight, boolean alpha) {
        super(name, "Lion", age, weight);
        this.alpha = alpha;
    }

    public boolean isAlpha() {
        return alpha;
    }

    public void setAlpha(boolean alpha) {
        this.alpha = alpha;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: ROAR!");
    }

    @Override
    public String toString() {
        return super.toString() + " [alpha=" + alpha + "]";
    }
}