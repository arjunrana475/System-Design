package Phase1;

abstract class Vehicle {
    private String registrationNumber;
    private String brand;
    private double rentalPrice;

    Vehicle(String registrationNumber, String brand, double rentalPrice) {
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentalPrice = rentalPrice;
    }
    
    public void getRentalPrice() {
        System.out.println(rentalPrice);
    }

    public abstract void start();

    public abstract void stop();
}

interface Chargeable {
    void charge();
}

class Car extends Vehicle {
    Car(String registrationNumber, String brand, double rentalPrice) {
        super(registrationNumber, brand, rentalPrice);
    }
    @Override
    public void start() {
        System.out.println("Car started");
    }
    @Override
    public void stop() {
        System.out.println("Car stopped");
    }
}
class Bike extends Vehicle {
    Bike(String registrationNumber, String brand, double rentalPrice) {
        super(registrationNumber, brand, rentalPrice);
    }
    @Override
    public void start() {
        System.out.println("Bike started");
    }
    @Override
    public void stop() {
        System.out.println("Bike stopped");
    }
}
class ElectricCar extends Vehicle implements  Chargeable{
    ElectricCar(String registrationNumber, String brand, double rentalPrice) {
        super(registrationNumber, brand, rentalPrice);
    }
    @Override
    public void start() {
        System.out.println("ElectricCar started");
    }
    @Override
    public void stop() {
        System.out.println("ElectricCar stopped");
    }
    @Override
    public void charge() {
        System.out.println("ElectricCar Charging");
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {
        Vehicle c = new Car("rtyu", "ghjk", 1234);
        c.start();
        c.stop();
        c.getRentalPrice();
        ElectricCar v = new ElectricCar("DL1234", "Tata", 1500);
        v.start(); // Statement 1
        v.stop(); // Statement 2
        v.getRentalPrice();
        v.charge(); // Statement 3
        
    }
}
