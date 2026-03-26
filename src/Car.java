public class Car extends SelfDrivingTransport {
    private final String fuelType;

    public Car(int maxCapacity, double fuelConsumption, double fuelCapacity, String fuelType) {
        super(maxCapacity, fuelConsumption, fuelCapacity);
        this.fuelType = fuelType;
    }

    @Override
    public void run(int distance) {
        System.out.println("Автомобиль (" + fuelType + "):");
        super.run(distance);
    }

    public void honk() {
        System.out.println("Бип-бип!");
    }
}