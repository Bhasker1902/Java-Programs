class BankAccount {
    String accountNumber;
    String holderName;
    double balance;
    BankAccount(String number, String name, double balance) {
        this.accountNumber = number;
        this.holderName = name;
        this.balance = balance;
    }
    BankAccount(BankAccount obj) {
        this(obj.accountNumber, obj.holderName, obj.balance);
    }
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Invalid withdrawal");
        }
    }
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}
class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;
    SavingsAccount(BankAccount obj, double rate, double min) {
        super(obj);
        interestRate = rate;
        minimumBalance = min;
    }
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful: " + amount);
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }
    void creditInterest() {
        balance = balance + (balance * interestRate / 100);
    }
}
public class BankProblem {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(
            "AC1001", "Kumar", 10000
        );
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);
        s1.withdraw(3000);
        s1.withdraw(6000);
        s1.creditInterest();
        System.out.println("\nSavings Account Details:");
        s1.display();
    }
}
