import java.util.ArrayList;
import java.util.HashMap;

class Student{
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Course {
    String code;
    String name;
    int capacity;

    Course(String code, String name, int capacity) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
    }
}

public class S2p8 {

    static HashMap<String, Course> courses = new HashMap<>();

    static HashMap<String, ArrayList<Student>> registrations =
            new HashMap<>();

    // Add course
    static void addCourse(Course c) {
        courses.put(c.code, c);
        registrations.put(c.code, new ArrayList<Student>());
    }

    // Register student
    static void registerStudent(String code, Student s) {

        if (!courses.containsKey(code)) {
            System.out.println("Course not found");
            return;
        }

        ArrayList<Student> list = registrations.get(code);

        // Check duplicate
        for (Student st : list) {
            if (st.id == s.id) {
                System.out.println("Already registered");
                return;
            }
        }

        // Check capacity
        if (list.size() >= courses.get(code).capacity) {
            System.out.println("Course is full");
            return;
        }

        list.add(s);
        System.out.println("Registration successful");
    }

    // Display students
    static void displayStudents(String code) {

        if (!courses.containsKey(code)) {
            System.out.println("Course not found");
            return;
        }

        System.out.println("Students in " + code);

        for (Student s : registrations.get(code)) {
            System.out.println(s.id + " " + s.name);
        }
    }

    public static void main(String[] args) {

        addCourse(new Course("JAVA", "Java Programming", 2));
        addCourse(new Course("SQL", "Database", 3));

        Student s1 = new Student(101, "Aamir");
        Student s2 = new Student(102, "Sara");
        Student s3 = new Student(103, "Rahul");

        registerStudent("JAVA", s1);
        registerStudent("JAVA", s2);

        // Duplicate registration
        registerStudent("JAVA", s1);

        // Course is full
        registerStudent("JAVA", s3);

        // Same student can register for another course
        registerStudent("SQL", s1);

        displayStudents("JAVA");
        displayStudents("SQL");
    }
}
