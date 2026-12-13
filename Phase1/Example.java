package Phase1;

class Mobile {
    private final String brand;
    private final String model;
    private   int battery = 50;
    
    Mobile(String brand, String model, int battery) {
        if (battery < 0 || battery > 100) {
            throw new IllegalArgumentException("Invalid battery level");
        }

        this.brand = brand;
        this.model = model;
        this.battery = battery;
    }

    public void charge(int amount) {
        if (amount < 0)
            return;

        battery += Math.min(amount, 100 - battery);
    }

    public void useBattery(int amount) {
        if (amount < 0)
            return;

        battery = Math.max(0, battery - amount);
    }

    public void getBattery() {
        System.out.println(battery);
    }

    public void displayDetails() {
        System.out.println("Brand "+brand);
        System.out.println("Model "+model);
    }

   
}

public class Example {
    public static void main(String[] args) {
        Mobile m = new Mobile("Apple", "iPhone",23);
        m.getBattery();
        m.charge(49);
        m.getBattery();
        m.useBattery(99);
        m.getBattery();
        m.useBattery(99);
        m.getBattery();
        m.displayDetails();
        
    }
}
