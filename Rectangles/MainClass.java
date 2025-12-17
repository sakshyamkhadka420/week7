package Rectangles;
public class MainClass{
    public static void main(String[]args){
        Rectangle rectangle1=new Rectangle();
        rectangle1.length=10.00;
        rectangle1.breadth=20.00;
        Rectangle rectangle2=new Rectangle();
        rectangle2.length=9.00;
        rectangle2.breadth=150.00;
        System.out.println("Length of first rectangle:"+rectangle1.length);
        System.out.println("Breadth of first rectangle:"+rectangle1.breadth);
        System.out.println("Area of first rectangle:"+rectangle1.length*rectangle1.breadth);
        System.out.println("Length of Second rectangle:"+rectangle2.length);
        System.out.println("Breadth of Second rectangle:"+rectangle2.breadth);
        System.out.println("Area of Second rectangle:"+rectangle2.length*rectangle2.breadth);
    }
}