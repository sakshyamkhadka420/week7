package Results;

public class Result{
    double subject1;
    double subject2;
    double subject3;
    Result(double subject1, double subject2, double subject3){
        this.subject1=subject1;
        this.subject2=subject2;
        this.subject3=subject3;
    }
    double totalmarks(){
        return subject1+subject2+subject3;
    }
    double totalpercentage(){
        return (totalmarks()/300)*100;
    }
    void display(){
        System.out.println("subject1:"+subject1+"\nsubject2:"+subject2+"\nsubject3:"+subject3+"\nTotal Marks:"+totalmarks()+"\nTotal percentage:"+totalpercentage());
    }
}