package Phase1;

class User {
    String name;
    String email;
    String phoneNumber;

    User(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
}

class Address {
    String address;
    Address(String address) {
        this.address = address;
    }
}

class DeliveryPatner extends User{
    DeliveryPatner(String name, String email, String phoneNumber) {
        super(name, email, phoneNumber);
    }
}

class Customer extends User {
    Address address;
    Customer(String name, String email, String phoneNumber,String address) {
        super(name, email, phoneNumber);
        this.address = new Address(address);
    }
}

public class Example4 {
    public static void main(String[] args) {
       
    }
}
