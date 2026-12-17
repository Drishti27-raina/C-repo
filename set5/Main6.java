class AscendingThread extends Thread {
    public AscendingThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(getName() + ": " + i);
        }
    }
}

class DescendingThread extends Thread {
    public DescendingThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 10; i >= 1; i--) {
            System.out.println(getName() + ": " + i);
        }
    }
}

public class Main6 {
    public static void main(String[] args) {
        AscendingThread t1 = new AscendingThread("Thread-1 (1 to 10)");
        DescendingThread t2 = new DescendingThread("Thread-2 (10 to 1)");

        t1.start();
        t2.start();
    }
}

