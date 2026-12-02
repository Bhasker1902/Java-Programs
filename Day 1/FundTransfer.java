class FundTransfer
{
    double balance = 50000;
    void Transfer(long accountNumber, double amount)
    {
        balance = balance - amount;
        System.out.println("NEFT Transfer Successful");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Transferred Amount: " + amount);
        System.out.println("Transaction Fee: Rs.0");
    }
    void Transfer(String upiId, double amount)     
    {
        if(amount > 100000)
        {
            System.out.println("Amount Rejected");
        }
        else
        {
            balance = balance - amount;
            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Transferred Amount: " + amount);
        }
    }
    void Transfer(long accountNo, double amount, boolean isImmediate)
    {
        if(isImmediate)
        {
            double fee = 5 + (5 * 18 / 100.0);
            balance = balance - amount - fee;
            System.out.println("IMPS Transfer Successful");
            System.out.println("Transferred Amount: " + amount);
            System.out.println("Transaction Fee: " + fee);
        }
        else
        {
            Transfer(accountNo, amount);
        }
    }
    void Transfer(String mobileNo, int amount)
    {
        balance = balance - amount;
        System.out.println("Mobile Wallet Transfer Successful");
        System.out.println("Mobile Number: " + mobileNo);
        System.out.println("Transferred Amount: " + amount);
    }
    public static void main(String args[])
    {
        FundTransfer obj = new FundTransfer();
        obj.Transfer(123456789L, 5000.0);
        obj.Transfer("bhasker@upi", 2000.0);
        obj.Transfer(987654321L, 3000.0, true);
        obj.Transfer("8967452310", 1000);
        System.out.println("Remaining Balance: " + obj.balance);
    }
}