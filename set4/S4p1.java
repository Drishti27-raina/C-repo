abstract class Employee{
    String emp_name;
    int emp_id;
    Employee(String name,int id){
        emp_name=name;
        emp_id=id;
    }
    abstract double calculate_salary();
    void displayDetails(){
        System.out.println("Employee name :"+emp_name);
        System.out.println("Employee id :"+emp_id);
        
    }
}
class ContractEmployee extends Employee{
   
    double rate_per_hours;
    int hours;
    ContractEmployee(String name,int id,double r,int h){
        super(name,id);
       rate_per_hours=r;
        hours=h;}
    double calculate_salary(){
        return rate_per_hours*hours;
    }        
}
class PermanentEmployee extends Employee{
   
    double basic_salary;
    double hra;
    double da;
    
    PermanentEmployee(String name,int id,double s,double h,double d){
        super(name,id);
        basic_salary=s;
        hra=h;
        da=d;}
    double calculate_salary(){
        return basic_salary+hra+da;
    }        
}
public class S4p1{
    public static void main(String[] args){
        PermanentEmployee p= new PermanentEmployee("Dr",10,400000,3000,600);
        p.displayDetails();
        System.out.println("Salary of Permanent Employee:"+p.calculate_salary());
        ContractEmployee c= new ContractEmployee("Raghav",16,400,30);
        c.displayDetails();
        System.out.println("Salary of Contract Employee:"+c.calculate_salary());
    }
}



