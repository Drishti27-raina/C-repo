interface Drawable{
    void draw();
}
abstract class Shape{
    abstract double calculateArea();
    void display(){
        System.out.println("Area :"+ calculateArea());
    }
}
class Circle extends Shape implements Drawable{
    double radius;
    Circle(double r){
        radius=r;
    }
    double calculateArea(){
        return 3.14*radius*radius;
    }
  public  void draw(){
        System.out.println("Drwaing a circle");
    }
}
class Rectangle extends Shape implements Drawable{
    double length;
    double width;
    Rectangle(double l,double w){
        length=l;
        width=w;
    }
    double calculateArea(){
        return length*width;
    }
    public void draw(){
        System.out.println("Drwaing a rectangle");
    }
}
public class S4p3{
    public static void main(String[] args){
        Circle c=new Circle(6);
        c.calculateArea();
        c.display();
        c.draw();
        Rectangle r= new Rectangle(7,9);
        r.calculateArea();
        r.display();
        r.draw();
    }
}