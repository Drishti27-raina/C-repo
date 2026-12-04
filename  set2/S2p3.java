


class Employee {
    private int id;
    private String name;
    private double basicSalary;

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public double calculateGrossSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;
        double bonus = 0;

        if (basicSalary > 50000) {
            bonus = basicSalary * 0.05;
        }

        return basicSalary + hra + da + bonus;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Gross Salary: " + calculateGrossSalary());
    }

    public static Employee compare(Employee e1, Employee e2) {
        if (e1.calculateGrossSalary() > e2.calculateGrossSalary()) {
            return e1;
        } else {
            return e2;
        }
    }
}

public class S2p3 {
    public static void main(String[] args) {

        Employee e1 = new Employee(1, "Aamir", 60000);
        Employee e2 = new Employee(2, "Sara", 40000);
        Employee e3 = new Employee(3, "Rahul", 70000);

        e1.display();
        e2.display();
        e3.display();

        Employee highest = Employee.compare(e1, e2);

        System.out.println("Higher Salary Employee:");
        highest.display();
    }
}
