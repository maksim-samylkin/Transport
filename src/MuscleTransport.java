public abstract class MuscleTransport extends Transport {
    protected Driver driver;

    public MuscleTransport(int maxCapacity, Driver driver) {
        super(maxCapacity);
        this.driver = driver;
    }

    @Override
    public void run(int distance) {
        System.out.println("Начинается движение на " + distance + " км");
        for (int i = 1; i <= distance; i++) {
            driver.push();
        }
        System.out.println("Пройдено " + distance + " км");
    }
}