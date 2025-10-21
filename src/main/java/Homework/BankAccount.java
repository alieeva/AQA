package Homework;

public class BankAccount {
    String owner;
    double balance;

    BankAccount(String someOwner, double someBalance){
        this.owner = someOwner;
        this.balance = someBalance;
    }
    String getOwner(){
        return owner;
    }
    double getBalance(){
        return  balance;
    }
    void setOwner(String newOwner){
        this.owner = newOwner;
    }

    public double deposit(double amount){
        return balance += amount;
    }
    public double withdraw(double amount){
        return balance -= amount;
    }

    void printBalance(){
        System.out.println("Текущий баланс: " + balance );
    }
}
