abstract class Payment {
    final int transactionId;
    double amount;
    Payment(int id, double amount) {
        transactionId = id;
        this.amount = amount;
    }
    void validate() {
        if (amount > 0)
            System.out.println("Transaction Valid");
        else
            System.out.println("Invalid Amount");
    }
    abstract void processPayment();
}
class CreditCard extends Payment {
    CreditCard(int id, double amount) {
        super(id, amount);
    }
    void processPayment() {
        System.out.println("Credit Card Payment: " + amount);
    }
}
class UPI extends Payment {
    UPI(int id, double amount) {
        super(id, amount);
    }
    void processPayment() {
        System.out.println("UPI Payment: " + amount);
    }
}
class NetBanking extends Payment {
    NetBanking(int id, double amount) {
        super(id, amount);
    }
    void processPayment() {
        System.out.println("Net Banking Payment: " + amount);
    }
}
public class PaymentDet {
    public static void main(String[] args) {
        Payment p1 = new CreditCard(101, 5000);
        p1.validate();
        p1.processPayment();
        Payment p2 = new UPI(102, 2000);
        p2.validate();
        p2.processPayment();
        Payment p3 = new NetBanking(103, 3000);
        p3.validate();
        p3.processPayment();
    }
}
