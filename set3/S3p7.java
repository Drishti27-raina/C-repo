
class Animal {

    Animal reproduce() {
        System.out.println("Animal reproduces");
        return new Animal();
    }

    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog extends Animal {

    @Override
    Dog reproduce() {
        System.out.println("Dog reproduces");
        return new Dog();
    }

    void bark() {
        System.out.println("Dog barks");
    }

    // Method overloading
    void reproduce(String type) {
        System.out.println("Dog reproduces: " + type);
    }
}

public class S3p7 {

    public static void main(String[] args) {

        Animal a = new Dog();
        



        Dog d = new Dog();

        Animal result1 = a.reproduce();
        result1.eat();

        Dog result2 = d.reproduce();

        result2.bark();
        result2.eat();

        d.reproduce("Puppies");
    }
}

