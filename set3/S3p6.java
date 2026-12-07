abstract class Employee{
    int emp_id;
    String emp_name;
    Employee(int id,String name){
        emp_id=id;
        emp_name=name;
    }
    abstract  double calculateSalary();
    void display(){
        System.out.println("Employee name:"+emp_name);
        System.out.println("Employee ID:"+emp_id);
        System.out.println("Salary is :"+calculateSalary ());
        
    }
    
}
class PermanentEmployee extends Employee{
    double fixedSalary;
    PermanentEmployee(int id,String name,double s){
        super(id,name);
        fixedSalary=s;
    }
    double calculateSalary(){
        return fixedSalary;
    }
}
class ContractEmployee extends Employee{
    double salaryPerHour;
    int hours;
    ContractEmployee(int id,String name,double s,int h){
        super(id,name);
        salaryPerHour=s;
        hours=h;
}
double calculateSalary(){
    return salaryPerHour*hours;
}}
class CommissionEmployee extends Employee{
    double salary;
    double commission;
    CommissionEmployee(int id,String name,double s,double c){
        super(id,name);
        salary=s;
        commission=c;
}
double calculateSalary(){
    return salary+commission;
}
double calculateSalary(double bonus){
    return salary+commission+bonus;
}
}
public class S3p6{
    public static void main(String[] args){
      Employee[] employees = {

    new PermanentEmployee(101,"Rahul",  40000),

    new ContractEmployee(102,"Aman",  200, 6),

    new CommissionEmployee(103,"Priya",  25000, 5000)
};  
for(Employee e:employees){
    e.display();
}
CommissionEmployee c =
            new CommissionEmployee(103, "Priya", 25000, 5000);

        System.out.println(
            "Salary with bonus: " + c.calculateSalary(3000)
        );
    }
}

