class AccDetails{
    int AccNo;
    String name;
    int balance;
AccDetails(){
    this.AccNo = 1234567890;
    this.name = "Akash";
    this.balance = 10000;
}
AccDetails(int AccNo, String name, int balance){
    this.AccNo = AccNo;
    this.name = name;
    this.balance = balance;
}


}

class SavingsAccount extends AccDetails{
    int interest;
    int amount;
    SavingsAccount(){
        super();
    }
    SavingsAccount(int AccNo, String name, int balance){
         super(AccNo,name,balance);
    }
void display(){
    System.out.println("Your Acc No: "+AccNo);
    System.out.println("Your Name: "+name);
    System.out.println("Your Balance is: "+balance);
    System.out.println("Your Interest Percent is: 2%");
}
void creditInterest(){
    interest = (int)(balance * 2.0 / 100);
    System.out.println("Your interest amount: "+ interest);
    balance = balance-interest;
    System.out.println("After your interest amount Your Balance: "+balance);
}
void withdrawl(int amount,int minBalance){
    if(balance-amount>minBalance){
        balance = balance-amount;
        System.out.println("Successfully withdrawl: "+amount);
        System.out.println("Your Balance Amount is: " +balance);
    }
    else{
        System.out.println("Your Withdrawl rejected!(Your balance will below if withdrawl)");
    }
}



}
public class BankAccUpgrade {
    public static void main(String[] args){
        SavingsAccount sa = new SavingsAccount();
        sa.display();
        sa.creditInterest();
        sa.withdrawl(600,500);
        sa.withdrawl(6000,5000);
        
    }
}
