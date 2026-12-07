
class A {

    void show(Object x) {
        System.out.println("A-object");
    }
}

class B extends A {

    @Override
    void show(Object x) {
        System.out.println("B-object");
    }

    // Overloaded method
    void show(String x) {
        System.out.println("B-string");
    }
}

public class S3p4 {

    public static void main(String[] args) {

        // in case 1 parent class is refering to obj of child class so can only access those methods which are present
       //in parent class or overridden in child class
       //parent reference child object
        System.out.println("CASE 1: A a = new B();");
        A a1 = new B();
        Object obj1 = "HI doraemon";
        String s1 = "how are u";

        a1.show(obj1);
        a1.show(s1);
        a1.show(null);


        // CASE 2: Child reference, child object

        System.out.println("\nCASE 2: B b = new B();");

        B b = new B();

        Object obj2 = "HI doraemon";
        String s2 = "how are u";

        b.show(obj2);
        b.show(s2);
        b.show(null);//it will choose string over object because string also extends object class so more specific
    }
}
