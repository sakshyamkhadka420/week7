package Mobiles;
public class MainClass{
    public static void main(String[]args){
        Mobile m1=new Mobile("Samsung", 15000);
        Mobile m2=new Mobile("iPhone", 100000);
        Mobile m3=new Mobile("Xiaomi", 12000);
        m1.isaffordable();
        m2.isaffordable();
        m3.isaffordable();
    }
}
