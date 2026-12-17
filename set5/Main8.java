class BankAccount {
    private int balance = 10000;

    public synchronized void withdraw(String threadName, int amount) {
        System.out.println(threadName + " is trying to withdraw ₹" + amount);

        if (balance >= amount) {
            balance -= amount;
            System.out.println(threadName + " completed withdrawal of ₹" + amount);
        } else {
            System.out.println(threadName + " failed: Insufficient balance!");
        }
    }

    public int getBalance() {
        return balance;
    }
}

public class Main8 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread t1 = new Thread(() -> account.withdraw("Thread-1", 7000));
        Thread t2 = new Thread(() -> account.withdraw("Thread-2", 7000));

        t1.start();
        t2.start();

        // Wait for both threads to finish before displaying remaining balance
        t1.join();
        t2.join();

        System.out.println("Remaining Balance: ₹" + account.getBalance());
    }
}
