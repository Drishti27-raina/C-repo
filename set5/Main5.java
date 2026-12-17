class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}

public class Main5 {
    public static void main(String[] args) {
        // Student Information (Roll Number, Name)
        Pair<Integer, String> student = new Pair<>(101, "Aarav");
        System.out.println("Student -> Roll No: " + student.getKey() + ", Name: " + student.getValue());

        // Employee Information (Employee ID, Salary)
        Pair<String, Double> employee = new Pair<>("EMP502", 65000.0);
        System.out.println("Employee -> ID: " + employee.getKey() + ", Salary: ₹" + employee.getValue());
    }
}

