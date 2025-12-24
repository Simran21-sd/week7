package main;


/**
 * Write a description of class bankacc here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class bankacc
{
    int accountnumber;
    String accountholder;
    double balance;
    
    bankacc(int accountno,String name,double balance){
    this.accountnumber=accountnumber;
    this.accountholder=name;
    this.balance=balance;
    
        }
        void deposit(){
            System.out.println("accountnumber" +this.accountnumber);
            System.out.println("holdername" +this.accountholder);
            this.balance=20000;
            System.out.println("balance" +this.balance);
            System.out.println("deposit amount: 8000");
            System.out.println("balance" +(this.balance+8000));
        }
         void withdraw(){
             System.out.println("withdraw amount: 5000");
             System.out.println("balance" +((this.balance+8000)-5000));
         }
}