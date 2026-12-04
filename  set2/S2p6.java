


import java.util.HashSet;

class Student2 {
    int regNo;
    String name;

    Student2(int regNo, String name) {
        this.regNo = regNo;
        this.name = name;
    }

    // Compare registration numbers
    public boolean equals(Object obj) {
        Student2 s = (Student2) obj;
        return this.regNo == s.regNo;
    }

    // Generate hash code using registration number
    public int hashCode() {
        return regNo;
    }

    void display() {
        System.out.println(regNo + " " + name);
    }
}

public class S2p6 {
    public static void main(String[] args) {

        HashSet<Student2> students = new HashSet<>();

        Student2 s1 = new Student2(101, "AJAY");
        Student2 s2 = new Student2(101, "AnAR");
        Student2 s3 = new Student2(102, "SHAHIEN");

        students.add(s1);
        students.add(s2);
        students.add(s3);

        System.out.println("Registered Students:");

        for (Student2 s : students) {
            s.display();
        }

        // Check student registration
        Student2 search = new Student2(101, "Any Name");

        if (students.contains(search)) {
            System.out.println("Student already registered");
        } else {
            System.out.println("Student not registered");
        }
    }
}
