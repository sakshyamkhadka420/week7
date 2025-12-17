package Laptops;
public class MainClass{
    public static void main(String[]args){
        Laptop l1=new Laptop("MSI", 4 ,50000.00);
        Laptop l2=new Laptop("Lenovo", 8 ,70000.00);
        Laptop l3=new Laptop("ASUS", 12 ,90000.00);
        
        System.out.println("Laptops with RAM greater than 8 GB");
        if(l1.RAM>8){
            l1.display();
        }
        if(l2.RAM>8){
            l3.display();
        }
        if(l3.RAM>8){
            l3.display();
        }
    }
}