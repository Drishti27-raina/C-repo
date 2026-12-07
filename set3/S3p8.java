import java.util.Arrays;
import java.util.Comparator;

abstract class Shape {

    abstract double area();

    abstract double perimeter();

    // Overloaded comparison method
    void compareArea(Shape other) {

        if (this.area() > other.area()) {

            System.out.println("First shape has larger area");

        } else if (this.area() < other.area()) {

            System.out.println("Second shape has larger area");

        } else {

            System.out.println("Both shapes have equal area");
        }
    }

    // Overloaded comparison method
    void compareArea(double value) {

        if (this.area() > value) {

            System.out.println("Shape area is greater");

        } else {

            System.out.println("Shape area is smaller or equal");
        }
    }
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    // Overloaded constructor
    Circle(int diameter) {
        this.radius = diameter / 2.0;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {

    double length;
    double width;

    Rectangle(double length, double width) {

        this.length = length;
        this.width = width;
    }

    Rectangle(double side) {

        this.length = side;
        this.width = side;
    }

    @Override
    double area() {
        return length * width;
    }

    @Override
    double perimeter() {
        return 2 * (length + width);
    }
}

class Triangle extends Shape {

    double a, b, c;

    Triangle(double a, double b, double c) {

        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    double area() {

        double s = (a + b + c) / 2;

        return Math.sqrt(
            s * (s-a) * (s-b) * (s-c)
        );
    }

    @Override
    double perimeter() {

        return a + b + c;
    }
}

public class S3p8 {

    public static void main(String[] args) {

        Shape[] shapes = {

            new Circle(5.0),

            new Rectangle(10, 5),

            new Triangle(3, 4, 5)
        };

        System.out.println("Before sorting:");

        for (Shape s : shapes) {

            System.out.println(s.area());
        }

        // Sort in descending order of area
        Arrays.sort(
            shapes,
            Comparator.comparingDouble(Shape::area).reversed()
        );

        System.out.println("\nAfter sorting:");

        for (Shape s : shapes) {

            System.out.println(
                "Area: " + s.area() +
                " | Perimeter: " + s.perimeter()
            );
        }

        System.out.println("\nComparison:");

        shapes[0].compareArea(shapes[1]);

        shapes[0].compareArea(50);
    }
}
