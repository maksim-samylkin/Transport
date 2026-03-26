public class Motorcycle extends SelfDrivingTransport {
    private final boolean hasSidecar;

    public Motorcycle(int maxCapacity, double fuelConsumption, double fuelCapacity, boolean hasSidecar) {
        super(maxCapacity, fuelConsumption, fuelCapacity);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void run(int distance) {
        System.out.println("Мотоцикл" + (hasSidecar ? " с коляской" : "") + ":");
        super.run(distance);
    }

    public void wheelie() {
        System.out.println("Вилли!");
    }
}