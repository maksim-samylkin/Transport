public class TransportDemo {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Иван");
        Driver driver2 = new Driver("Пётр");

        Bicycle bike = new Bicycle(1, driver1, 2);
        Boat boat = new Boat(3, driver2, "весельная");
        Car car = new Car(4, 0.1, 50, "бензин");
        Motorcycle moto = new Motorcycle(2, 0.08, 15, false);

        Transport[] transports = {bike, boat, car, moto};

        //Посадка/высадка
        System.out.println("=== Посадка/высадка ===");
        for (Transport t : transports) {
            System.out.println(t.getClass().getSimpleName() + ":");
            t.boardPassenger();
            t.boardPassenger();
            t.disembarkPassenger();
            System.out.println();
        }

        //заправка(только SelfDrivingTransport)
        System.out.println("=== Заправка ===");
        for (Transport t : transports) {
            if (t instanceof SelfDrivingTransport) {
                SelfDrivingTransport s = (SelfDrivingTransport) t;
                s.refuel(20);
            }
        }
        System.out.println();

        // Движение
        System.out.println("=== Движение ===");
        for (Transport t : transports) {
            t.run(3);
            System.out.println();
        }

        // Специфические методы
        System.out.println("=== Специфические методы ===");
        bike.ringBell();
        boat.anchor();
        car.honk();
        moto.wheelie();
    }
}