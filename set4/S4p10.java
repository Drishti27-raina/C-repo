
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}


class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    
    public void checkEligibility() throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Invalid Age (" + age + "): " + name + " must be at least 18 years old.");
        } else {
            System.out.println(name + ": Student is Eligible");
        }
    }
}


public class S4p10 {
    public static void main(String[] args) {
        Student student1 = new Student("Munna", 20);
        Student student2 = new Student("Bhai", 16);

        
        try {
            student1.checkEligibility();
        } catch (InvalidAgeException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }

        
        try {
            student2.checkEligibility();
        } catch (InvalidAgeException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }
    }
}

