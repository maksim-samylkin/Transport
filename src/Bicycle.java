public class Bicycle extends MuscleTransport {
    private final int wheelCount;

    public Bicycle(int maxCapacity, Driver driver, int wheelCount) {
        super(maxCapacity, driver);
        this.wheelCount = wheelCount;
    }

    @Override
    public void run(int distance) {
        System.out.println("Велосипед на " + wheelCount + " колёсах:");
        super.run(distance);
    }

    public void ringBell() {
        System.out.println("Дзынь-дзынь!");
    }
}