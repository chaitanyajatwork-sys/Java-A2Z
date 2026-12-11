class Employee{
    double salary;
    Employee(double salary){
        this.salary=salary;
    }
    void CalculateSalary(){
        System.out.println("Salary="+salary);
    }
}
class Manager extends Employee{
    Manager(double salary){
        super(salary);
    }
    @Override
    void CalculateSalary(){
        System.out.println("Manager salary"+(salary+1000));
    }
}
class Developer extends Employee{
    Developer(double salary){
        super(salary);
    }
    @Override
    void CalculateSalary(){
        System.out.println("Dveloper salary"+(salary+5000));
    }
}
public class Main {
    public static void main(String[] args) {
        Employee e;

        e=new Manager(50000);
        e.CalculateSalary();

        e= new Developer(40000);
        e.CalculateSalary();
    }
    
}
