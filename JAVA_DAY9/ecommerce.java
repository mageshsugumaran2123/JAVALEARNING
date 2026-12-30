abstract class Payment {

    final String transactionId;
    double amount;

    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    final boolean validate() {
        return amount > 0;
    }

    abstract void processPayment();
}

class CreditCard extends Payment {

    CreditCard(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        if (validate()) {
            System.out.println("Credit card payment: " + amount);
        }
    }
}

class UPI extends Payment {

    UPI(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        if (validate()) {
            System.out.println("UPI payment: " + amount);
        }
    }
}

class NetBanking extends Payment {

    NetBanking(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        if (validate()) {
            System.out.println("Net banking payment: " + amount);
        }
    }
}

public class ecommerce {
    public static void main(String[] args) {

        Payment p1 = new CreditCard("TX101", 1000);
        Payment p2 = new UPI("TX102", 500);
        Payment p3 = new NetBanking("TX103", 2000);

        p1.processPayment();
        p2.processPayment();
        p3.processPayment();
    }
}