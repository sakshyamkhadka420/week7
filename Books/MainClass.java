package Books;
public class MainClass{
    public static void main(String[]args){
        
        book book1=new book();
        book1.title="The Prince";
        book1.author="Niccolo Machiavelli";
        book1.price=500.00;
        book book2=new book();
        book2.title="Never split the difference";
        book2.author="Chris Voss";
        book2.price=600.00;
        System.out.println("Title:"+book1.title);
        System.out.println("Author:"+book1.author);
        System.out.println("Price:"+book1.price);
        System.out.println("Title:"+book2.title);
        System.out.println("Author:"+book2.author);
        System.out.println("Price:"+book2.price);
    }
}