package bankacc;
public class MainClass{
    public static void main(String[]args){
        BankAccount b1=new BankAccount(55464,"John",80000);
        BankAccount b2=new BankAccount(55644,"Alice",90000);
        b1.DepositMoney(80000);
        b1.WithdrawMoney(25);
        b2.DepositMoney(50000);
        b2.WithdrawMoney(20);
        b1.Currentbalance();
        b2.Currentbalance();
    }
}