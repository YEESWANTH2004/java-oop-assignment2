// Write a Java program to create a class called BankAccount with methods
// deposit() and withdraw(). Create a subclass called SavingsAccount that
// overrides the withdraw() method to prevent withdrawals if the account
// balance falls below one hundred.



package MethodOverriding;

public class BankAccount {

    double balance;
    BankAccount(double balance){
        this.balance = balance;
    }

    void deposit(double amount){
        balance = balance + amount;
        System.out.println("Deposit Amount :" + amount);
        System.out.println("Balance amaount :" + balance);
    }

    void withdraw(double amount){
        balance = balance - amount;
        System.out.println("Withdraw amount :"+ amount);
        System.out.println("Balance amaount :" + balance);


    }
}

class SavingsAccount extends BankAccount{
    SavingsAccount(double balance){
        super(balance);
    }

    void withdraw(double amount){
        if(balance - amount < 1000){
            System.out.println("Denied balance is insuffient");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdraw amount :"+ amount);
            System.out.println("Balance amaount :" + balance);
        }
    }
}

class Main8{
    public static void main(String[] args) {
        SavingsAccount sacc = new SavingsAccount(5000);

        sacc.deposit(2000);
        sacc.withdraw(3000);
        sacc.withdraw(4000);
    }
}
