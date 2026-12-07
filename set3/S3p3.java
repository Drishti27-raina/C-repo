class Vehicle{
   
    public double calculateRent(int days){
        return days*300;
    }
}
class Car extends Vehicle{
   public double calculateRent(int days){
        return super.calculateRent(days)+1000;
    }}
    class LuxuryCar extends Vehicle{
   public double calculateRent(int days){
        return super.calculateRent(days)+2000;
    }
}
public class S3p3{
    public static void main(String[] args){
        Vehicle[] vehicles={
            new Vehicle(),new Car(),new LuxuryCar() };
        int days=9;
        for(Vehicle v:vehicles){
            System.out.println(v.getClass() + "Rent :"+v.calculateRent(days));
        }
    }
}
