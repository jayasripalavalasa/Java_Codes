import java.util.*;
 abstract class Account{
    long balance;
    String accountNumber;
    String accountHoldersName;
    String address;
    /*Account(){
        balance=500;
 }
   */
    abstract void  withDraw();
    abstract  void deposit();
    void display(long balance){
       this. balance=balance;
        System.out.println("your current balance : " + balance);
}
 }
class SavingsAccount extends Account{
    Scanner sc = new Scanner(System.in);
    float rateOfIntrest;
    SavingsAccount(String accountHoldersName,String accountNumber){
        
        this.accountHoldersName=accountHoldersName;
        this.accountNumber=accountNumber;
       display(70000);
        System.out.println("1 for WithDraw");
        System.out.println("2 for Deposit");
        int n = sc.nextInt();
        if(n==1){
            withDraw();

        }
        else{
            deposit();
        }
    }
    void withDraw(){
        System.out.println("enter amount to withdraw");
        
        long wAmount = sc.nextLong();
        if(wAmount>balance){
            System.out.println("sorry!! you have low balance");
        }
        else{
        balance = balance-wAmount;
        }
        calculateAmount();
        dispaly();

        
    }
    void deposit(){
        System.out.println("enter amount to Deposit");
        int damount = sc.nextInt();
        balance = balance+damount;
        calculateAmount();
        dispaly();
       
        //calculateAmount(damount);
    }
   void   calculateAmount(){
    
    long p=balance;
    int t=3;
    int r =3;
     rateOfIntrest = (p*t*r)/100;
   }
   void dispaly(){
    System.out.println("Name : " + accountHoldersName );
    System.out.println("AccountNumber : " + accountNumber);
    System.out.println("Rate of Intrest " + rateOfIntrest);
    System.out.println("Your Balance After Withdrawal " + super.balance);

   }
}
class CurrentAccount extends Account{
    Scanner sc = new Scanner(System.in);

    int overDreaftLimit=20000;
    CurrentAccount(String accountHoldersName,String accountNumber){
        
        this.accountHoldersName=accountHoldersName;
        this.accountNumber=accountNumber;
        display(50000);
        
        System.out.println("1 for WithDraw");
        System.out.println("2 for Deposit");
        int n = sc.nextInt();
        if(n==1){
            withDraw();

        }
        else{
            deposit();
        }

    }

    void withDraw(){
        
        System.out.println("enter amount to withdraw");
        long wAmount = sc.nextLong();
        
        if(wAmount+overDreaftLimit>balance){
           
          System.out.println("sorry! your withdrawal amount exceeded overdraftlimit ");
        }
        else{
            balance = balance-wAmount;
        }
        dispaly();
    }
    void deposit(){
        System.out.println("enter amount to Deposit");
        
        int damount = sc.nextInt();
      
        balance  = balance+damount;
        dispaly();
    }
       
   void dispaly(){
    System.out.println("Name : " + accountHoldersName );
    System.out.println("AccountNumber : " + accountNumber);
    System.out.println("your overdraft limit is : " + overDreaftLimit);
    System.out.println("Your Balance After Withdrawal " + balance);
   }
}


public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your name and accountNumber");
        String name = sc.nextLine();
        String Anum=sc.nextLine();
        

        System.out.println(" 1 for SavingsAccount");
        System.out.println("2 for CurrentAccount");
        int n= sc.nextInt();
        if(n==1){
            
            SavingsAccount s = new SavingsAccount(name,Anum);
           

        }
        else{
            CurrentAccount c = new CurrentAccount(name,Anum);
           

        }
       

        
    }
}
