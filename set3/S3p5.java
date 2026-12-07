class Account {

    int accountNumber;
    double balance;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if(amount>0){
        balance += amount;}

        System.out.println("Deposited: " + amount);
    }

    // Overloaded deposit method
    void deposit(double amount, String description) {
        if(amount>0){
        balance += amount;}

        System.out.println(
            "Deposited: " + amount +
            " | Description: " + description
        );
    }

    void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {

            balance -= amount;

            System.out.println("Withdrawal: " + amount);

        } else {

            System.out.println("Invalid withdrawal");
        }
    }

    double calculateInterest() {
        return 0;
    }

    void displayBalance() {

        System.out.println("Account: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {

        if (balance - amount >= 1000 && amount > 0) {

            balance -= amount;

            System.out.println("Savings withdrawal successful");

        } else {

            System.out.println("Minimum balance of 1000 required");
        }
    }

    @Override
    double calculateInterest() {
        return balance * 0.04;
    }
}

class CurrentAccount extends Account {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {

        if (amount > 0 && amount <= balance + 5000) {

            balance -= amount;

            System.out.println("Current account withdrawal successful");

        } else {

            System.out.println("Overdraft limit exceeded");
        }
    }
}

public class S3p5 {

    public static void main(String[] args) {

        Account[] accounts = {

            new SavingsAccount(101, 10000),
            new CurrentAccount(102, 5000)
        };

        accounts[0].deposit(2000);
        accounts[0].deposit(1000, "Salary");

        accounts[0].withdraw(3000);

        accounts[1].withdraw(8000);

        System.out.println("\nAccount Details:");

        for (Account a : accounts) {

            a.displayBalance();
            
            System.out.println(
                "Interest: " + a.calculateInterest()
            );
        }
    }
}
