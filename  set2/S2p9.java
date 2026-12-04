
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Employee implements Comparable<Employee> {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Sort by salary ascending
    public int compareTo(Employee e) {
        return Double.compare(this.salary, e.salary);
    }

    void display() {
        System.out.println(id + " " + name + " "
                + department + " " + salary);
    }
}

public class S2p9 {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1, "Aamir", "IT", 40000));
        employees.add(new Employee(2, "Sara", "HR", 50000));
        employees.add(new Employee(3, "Rahul", "IT", 70000));
        employees.add(new Employee(4, "Neha", "Sales", 60000));

        // Sort by salary ascending
        Collections.sort(employees);

        System.out.println("Salary Ascending:");

        for (Employee e : employees) {
            e.display();
        }

        // Sort by name
        Collections.sort(employees,
                Comparator.comparing(e -> e.name));

        System.out.println("\nAlphabetical Order:");

        for (Employee e : employees) {
            e.display();
        }

        // Search by department
        System.out.println("\nIT Department:");

        for (Employee e : employees) {
            if (e.department.equals("IT")) {
                e.display();
            }
        }

        // Sort by salary descending
        Collections.sort(employees,
                Comparator.comparingDouble((Employee e) -> e.salary)
                          .reversed());

        System.out.println("\nTop Three Highest Paid:");

        for (int i = 0; i < 3 && i < employees.size(); i++) {
            employees.get(i).display();
        }
    }
}
