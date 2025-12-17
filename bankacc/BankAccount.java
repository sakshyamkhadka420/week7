package bankacc;
public class BankAccount{
    int AccNo;
    String HolderName;
    double Balance;
    BankAccount(int AccNo, String HolderName, double Balance){
        this.AccNo=AccNo;
        this.HolderName=HolderName;
        this.Balance=Balance;
    }
    void DepositMoney(double Amount){
        Balance+=Amount;
    }
    void WithdrawMoney(double Amount){
        Balance-=Amount;
    }
    void Currentbalance(){
        System.out.println(Balance);
    }
}