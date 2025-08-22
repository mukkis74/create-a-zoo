public class Dolphin extends Animal implements Swim {
    // color of Dolphin
    private int colorOfDolphin;

    // swimming speed (e.g., in km/h)
    private int swimmingSpeed;

    public Dolphin() {
        super("Dolphin");
    }

    public Dolphin(String name, int colorOfDolphin, int swimmingSpeed) {
        super(name);
        this.colorOfDolphin = colorOfDolphin;
        this.swimmingSpeed = swimmingSpeed;
    }

    public int getColorOfDolphin() {
        return colorOfDolphin;
    }

    public void setColorOfDolphin(int colorOfDolphin) {
        this.colorOfDolphin = colorOfDolphin;
    }

    public int getSpeed() {
        return swimmingSpeed;
    }

    public void setSpeed(int speed) {
        this.swimmingSpeed = swimmingSpeed;
    }

    @Override
    public void swimming() {
        System.out.println("Dolphin is swimming at speed " + getSpeed() + " km/h");
    }

    @Override
    public void eatingFood() {
        // Print first half without newline so the next call completes the sentence
        System.out.print("Dolphin: I am eating delicious fish");
    }

    @Override
    public void eatingCompleted() {
        System.out.println(" and I have eaten fish");
    }

}
