public class Boat extends MuscleTransport {
    private final String type;

    public Boat(int maxCapacity, Driver driver, String type) {
        super(maxCapacity, driver);
        this.type = type;
    }

    @Override
    public void run(int distance) {
        System.out.println("Лодка (" + type + "):");
        super.run(distance);
    }

    public void anchor() {
        System.out.println("Якорь брошен");
    }
}