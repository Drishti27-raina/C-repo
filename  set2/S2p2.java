


class BankAccount {
    private int accountNo;
    private String name;
    private double balance;

    // Constructor 1
    BankAccount(int accountNo, String name) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = 0;
    }

    // Constructor 2
    BankAccount(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited");
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance = balance - amount;
            System.out.println("Amount withdrawn");
        }
    }

    public void displayBalance() {
        System.out.println("Account No: " + accountNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class S2p2 {
    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(1001, "Dr");

        BankAccount a2 = new BankAccount(1002, "Raghav", 5000);

        a1.deposit(2000);
        a2.withdraw(1500);

        a1.displayBalance();
        a2.displayBalance();
    }
}

