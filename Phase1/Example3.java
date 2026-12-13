package Phase1;

abstract class Payment {
    private final double amount;

    Payment(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public abstract void pay();

    public void generateReceipt() {
        System.out.println("Receipt: Rs. " + amount);
    }
}

class UPIPayment extends Payment {
    UPIPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paid using UPI");
    }
}

class CardPayment extends Payment {
    CardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paid using Card");
    }
}

public class Example3 {
    public static void main(String[] args) {
        UPIPayment upi = new UPIPayment(500);
        upi.pay();
        upi.generateReceipt();

        CardPayment card = new CardPayment(1000);
        card.pay();
        card.generateReceipt();
    }
}