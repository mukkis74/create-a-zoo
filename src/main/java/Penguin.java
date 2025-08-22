public class Penguin extends Animal implements Swim, Walk {

    // Indicates whether the penguin is currently swimming (true) or walking (false)
    private boolean isSwimming;

    // Swimming speed (e.g., in km/h)
    private int swimSpeed;

    // Walking speed (e.g., in km/h)
    private int walkSpeed;

    public Penguin() {
        super("Penguin");
        this.isSwimming = false;
        this.swimSpeed = 0;
        this.walkSpeed = 0;
    }

    public Penguin(String name, int swimSpeed, int walkSpeed) {
        super(name);
        this.isSwimming = false;
        this.swimSpeed = swimSpeed;
        this.walkSpeed = walkSpeed;
    }

    // Getter and setter for isSwimming
    public boolean isSwimming() {
        return isSwimming;
    }

    public void setSwimming(boolean swimming) {
        this.isSwimming = swimming;
    }

    // Getter and setter for swimSpeed
    public int getSwimSpeed() {
        return swimSpeed;
    }

    public void setSwimSpeed(int swimSpeed) {
        this.swimSpeed = swimSpeed;
    }

    // Getter and setter for walkSpeed
    public int getWalkSpeed() {
        return walkSpeed;
    }

    public void setWalkSpeed(int walkSpeed) {
        this.walkSpeed = walkSpeed;
    }

    @Override
    public void walking() {
        // Update state to reflect walking
        this.isSwimming = false;
        System.out.println("Penguin is walking at speed " + walkSpeed + " km/h");
    }

    @Override
    public void swimming() {
        // Update state to reflect swimming
        this.isSwimming = true;
        System.out.println("Penguin is swimming at speed " + swimSpeed + " km/h");
    }

    @Override
    public void eatingFood() {
        // Same style as Dolphin: split the message across two calls
        System.out.print("Penguin: I am eating delicious fish");
    }

    @Override
    public void eatingCompleted() {
        System.out.println(" and I have eaten fish");
    }
}


