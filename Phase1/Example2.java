package Phase1;

abstract class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
        System.out.println("Vehicle constructor");
    }
    abstract void start();

    public void stop() {
        System.out.println("Vehicle stopped");
    }
}

class Car extends Vehicle {
    Car(String brand) {
        super(brand);
        System.out.println("Car constructor");
    }
    @Override
    void start() {
        System.out.println("Push button start");
    }
}

class Bike extends Vehicle {
    Bike(String brand) {
        super(brand);
        System.out.println("Car constructor");
    }
    @Override
    void start() {
        System.out.println("Kick start");
    }
}

public class Example2 {
    public static void main(String[] args) {
        Car c = new Car("Audi");
        c.start();
        c.stop();
    }
}
