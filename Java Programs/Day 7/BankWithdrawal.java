class BankAccount {
    protected String accountNumber;
    protected double balance;
    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public double withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Withdrawal rejected.");
            return balance;
        }
        balance -= amount;
        return balance;
    }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(String number, double balance) {
        super(number, balance);
    }
    public double withdraw(double amount) {
        if (amount <= 0 || balance - amount < 5000) {
            System.out.println("Savings account: minimum balance of Rs. 5000 must be maintained.");
            return balance;
        }
        balance -= amount;
        return balance;
    }
}
class CurrentAccount extends BankAccount {
    private final double overdraftLimit = 50000;
    CurrentAccount(String number, double balance) {
        super(number, balance);
    }
    public double withdraw(double amount) {
        if (amount <= 0 || amount > balance + overdraftLimit) {
            System.out.println("Current account: overdraft limit exceeded.");
            return balance;
        }
        balance -= amount;
        return balance;
    }
}
class SeniorCitizenAccount extends BankAccount {
    SeniorCitizenAccount(String number, double balance) {
        super(number, balance);
    }
    public double withdraw(double amount) {
        double allowedAmount = balance + 2000;
        if (amount <= 0 || amount > allowedAmount) {
            System.out.println("Senior citizen account: additional Rs. 2000 benefit exceeded.");
            return balance;
        }
        balance -= amount;
        return balance;
    }
}
public class BankWithdrawal {
    public static void main(String[] args) {
        BankAccount[] accounts = {
            new SavingsAccount("SA101", 20000),
            new CurrentAccount("CA202", 10000),
            new SeniorCitizenAccount("SC303", 15000)
        };
        double[] amounts = {7000, 30000, 16000};
        for (int i = 0; i < accounts.length; i++) {
            System.out.println(accounts[i].getClass().getSimpleName()+ " remaining balance: Rs. "+ accounts[i].withdraw(amounts[i]));
        }
        System.out.println("\nOverriding rule examples:");
        System.out.println("1. Base double -> derived int return: invalid for overriding.");
        System.out.println("2. Base throws IOException -> derived throws Exception: invalid (broader checked exception).");
        System.out.println("3. Base protected -> derived public: valid (wider access).");
        System.out.println("4. Base parameter double -> derived parameter int: overload, not override.");
    }
}
