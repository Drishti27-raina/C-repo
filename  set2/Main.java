
class Student {
    private int rollNo;
    private String name;
    private int m1, m2, m3;

    Student(int rollNo, String name, int m1, int m2, int m3) {
        this.rollNo = rollNo;
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public int getTotal() {
        return m1 + m2 + m3;
    }

    public double getPercentage() {
        return getTotal() / 3.0;
    }

    public String getGrade() {
        double percentage = getPercentage();

        if (percentage >= 90)
            return "A";
        else if (percentage >= 75)
            return "B";
        else if (percentage >= 60)
            return "C";
        else
            return "D";
    }

    public void display() {
        System.out.println("Roll Number: " + getRollNo());
        System.out.println("Name: " + getName());
        System.out.println("Total Marks: " + getTotal() + "/300");
        System.out.println("Percentage: " + getPercentage() + "%");
        System.out.println("Grade: " + getGrade());
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Aamir", 85, 90, 80);

        s1.display();
    }
}
