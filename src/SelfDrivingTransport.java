public abstract class SelfDrivingTransport extends Transport {
    protected double fuelLevel;
    protected final double fuelConsumption;
    protected final double fuelCapacity;

    public SelfDrivingTransport(int maxCapacity, double fuelConsumption, double fuelCapacity) {
        super(maxCapacity);
        this.fuelConsumption = fuelConsumption;
        this.fuelCapacity = fuelCapacity;
        this.fuelLevel = 0;
    }

    public void refuel(double amount) {
        if (amount <= 0) {
            System.out.println("Количество топлива должно быть положительным");
            return;
        }
        double newFuel = fuelLevel + amount;
        if (newFuel > fuelCapacity) {
            fuelLevel = fuelCapacity;
            System.out.println("Бак заполнен до максимума: " + fuelCapacity + " л");
        } else {
            fuelLevel = newFuel;
            System.out.println("Заправлено " + amount + " л. Топлива: " + fuelLevel + " л");
        }
    }

    @Override
    public void run(int distance) {
        double needed = distance * fuelConsumption;
        if (fuelLevel < needed) {
            System.out.println("Не хватает топлива. Нужно " + needed + " л, есть " + fuelLevel + " л");
            return;
        }
        fuelLevel -= needed;
        System.out.println("Проехали " + distance + " км. Осталось топлива: " + fuelLevel + " л");
    }
}