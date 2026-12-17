class NumberPrinter extends Thread {
    public NumberPrinter(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + ": " + i);
        }
    }
}

public class Main10 {
    public static void main(String[] args) throws InterruptedException {
        NumberPrinter t1 = new NumberPrinter("Thread1");
        NumberPrinter t2 = new NumberPrinter("Thread2");
        NumberPrinter t3 = new NumberPrinter("Thread3");

        t1.start();
        t1.join(); // Main thread waits for Thread1 to finish

        t2.start();
        t2.join(); // Main thread waits for Thread2 to finish

        t3.start();
        t3.join(); // Main thread waits for Thread3 to finish

        System.out.println("All threads have completed execution.");
    }
}
