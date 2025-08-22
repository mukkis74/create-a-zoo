public class Tiger extends Animal implements Walk {

    // number of stripes on the tiger
    private int numberOfStripes;

    // running speed (e.g., in km/h)
    private int speed;

    // sound level of roar (e.g., in dB)
    private int soundLevelOfRoar;

    public Tiger() {
        super("Tiger");
    }

    public Tiger(String name, int numberOfStripes, int speed, int soundLevelOfRoar) {
        super(name);
        this.numberOfStripes = numberOfStripes;
        this.speed = speed;
        this.soundLevelOfRoar = soundLevelOfRoar;
    }

    public int getNumberOfStripes() {
        return numberOfStripes;
    }

    public void setNumberOfStripes(int numberOfStripes) {
        this.numberOfStripes = numberOfStripes;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getSoundLevelOfRoar() {
        return soundLevelOfRoar;
    }

    public void setSoundLevelOfRoar(int soundLevelOfRoar) {
        this.soundLevelOfRoar = soundLevelOfRoar;
    }

    @Override
    public void walking() {
        // Walk at the configured speed
        System.out.println("Tiger is walking at speed " + getSpeed() + " km/h");
    }

    @Override
    public void eatingFood() {
        // Optional progress message
        System.out.println("Tiger: I am eating meat");
    }

    @Override
    public void eatingCompleted() {
        // Exact expected completion message
        System.out.println("Tiger: I have eaten meat");
    }

}
