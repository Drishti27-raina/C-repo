


import java.util.PriorityQueue;
import java.util.Comparator;

class Patient {
    int id;
    String name;
    int priority;
    int arrival;

    Patient(int id, String name, int priority, int arrival) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.arrival = arrival;
    }

    void display() {
        System.out.println(name + " - Priority " + priority);
    }
}

public class S2p7 {
    public static void main(String[] args) {

        PriorityQueue<Patient> queue = new PriorityQueue<>(
            Comparator.comparingInt((Patient p) -> p.priority)
                      .thenComparingInt(p -> p.arrival)
        );

        // Add patients
        queue.add(new Patient(1, "A", 1, 1));
        queue.add(new Patient(2, "B", 2, 2));
        queue.add(new Patient(3, "C", 1, 3));
        queue.add(new Patient(4, "D", 3, 4));

        // Process patients
        System.out.println("Patient Processing Order:");

        while (!queue.isEmpty()) {
            Patient p = queue.poll();
            p.display();
        }
    }
}

