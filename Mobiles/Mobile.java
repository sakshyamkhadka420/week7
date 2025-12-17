package Mobiles;
public class Mobile{
    String brand;
    double price;
    Mobile(String brand, double price){
        this.brand=brand;
        this.price=price;
    }
    void isaffordable(){
        if(price<20000){
        System.out.println(brand + "\tIs affordable");
    } else{
        System.out.println(brand + "\tIs not affordable");
    }
}
}