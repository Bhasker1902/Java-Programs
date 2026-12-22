abstract class BankAccount {
    final int accountNumber;
    final double minimumBalance = 1000;
    double balance;
    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }
    abstract void withdraw(double amount);
    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(int accNo, double balance) {
        super(accNo, balance);
    }
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance required");
        }
    }
}
class CurrentAccount extends BankAccount {
    CurrentAccount(int accNo, double balance) {
        super(accNo, balance);
    }
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}
public class BankAcc {
    public static void main(String[] args) {
        BankAccount a = new SavingsAccount(101, 5000);
        a.deposit(1000);
        a.withdraw(2000);
        a.displayBalance();
        BankAccount b = new CurrentAccount(102, 3000);
        b.withdraw(2500);
        b.displayBalance();
    }
}
