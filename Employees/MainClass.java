package Employees;
public class MainClass{
    public static void main(String[]args){
    Employee employee1=new Employee();
    employee1.id=1;
    employee1.name="John";
    employee1.salary=20000.00;
    Employee employee2=new Employee();
    employee2.id=2;
    employee2.name="Alice";
    employee2.salary=19000.00;
    Employee employee3=new Employee();
    employee3.id=3;
    employee3.name="Jane";
    employee3.salary=21000.00;
    System.out.println("ID of the first Employee:"+employee1.id);
    System.out.println("Name of the first Employee:"+employee1.name);
    System.out.println("Salary of the first Employee:"+employee1.salary);
    System.out.println("ID of the second Employee:"+employee2.id);
    System.out.println("Name of the second Employee:"+employee2.name);
    System.out.println("Salary of the second Employee:"+employee2.salary);
    System.out.println("ID of the third Employee:"+employee3.id);
    System.out.println("Name of the third Employee:"+employee3.name);
    System.out.println("Salary of the third Employee:"+employee3.salary);
    
    System.out.println("The details of the highest earning employee: ");
    if(employee1.salary>employee2.salary && employee1.salary>employee3.salary){
    System.out.println("ID of the first Employee:"+employee1.id);
    System.out.println("Name of the first Employee:"+employee1.name);
    System.out.println("Salary of the first Employee:"+employee1.salary);
    }else if(employee2.salary>employee1.salary && employee2.salary>employee3.salary){
    System.out.println("ID of the second Employee:"+employee2.id);
    System.out.println("Name of the second Employee:"+employee2.name);
    System.out.println("Salary of the second Employee:"+employee2.salary);
    }else{System.out.println("ID of the third Employee:"+employee3.id);
    System.out.println("Name of the third Employee:"+employee3.name);
    System.out.println("Salary of the third Employee:"+employee3.salary);
    } 
}
}