package Laptops;
public class Laptop{
    String brand;
    int RAM;
    double price;
    
    Laptop(String brand, int RAM, double price){
        this.brand=brand;
        this.RAM=RAM;
        this.price=price;
    }
    void display(){
        System.out.println("Brand:"+brand);
        System.out.println("RAM:"+RAM);
        System.out.println("Price:"+price);
    }
}