class BankAccount {
    private String accountNumber;
    private double balance;

    
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

   
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance! Available balance: " + balance);
        }
        
        balance -= amount;
        System.out.println("Successfully withdrew: " + amount);
        System.out.println("Remaining balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}

public class S4p8 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC12345", 5000.0);

        // 1. Valid withdrawal
        try {
            account.withdraw(1500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();

        // 2. Withdrawal greater than balance (throws exception)
        try {
            account.withdraw(4000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();

        // 3. Zero or negative withdrawal (throws exception)
        try {
            account.withdraw(-200.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
