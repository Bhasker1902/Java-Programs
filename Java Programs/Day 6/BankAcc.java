class BankAccount {
    int accountNumber;
    double balance;
    static double interestRate = 6.0;
    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    static void changeRate(double rate) {
        interestRate = rate;
    }
    static void calculateInterest(double balance) {
        double interest = balance * interestRate / 100;
        System.out.println("Interest: " + interest);
    }
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        calculateInterest(balance);
        System.out.println();
    }
}
public class BankAcc {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);
        System.out.println("Before Rate Change");
        a1.display();
        a2.display();
        BankAccount.changeRate(8.0);
        System.out.println("After Rate Change");
        a1.display();
        a2.display();
    }
}


 