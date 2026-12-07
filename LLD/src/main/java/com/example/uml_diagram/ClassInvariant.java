package com.example.uml_diagram;

// Class Invariant : it states that if a parent class is following some rules then same child class also should follow
//rather it should not be violated
class BankAccount {

    protected double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("so current balance is " + balance);
        }
    }
}

class SavingsAccount extends BankAccount {

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            super.deposit(amount);

        }
    }
}


public class ClassInvariant {
    public static void main(String[] args) {
        BankAccount ac = new SavingsAccount();
        ac.deposit(100.00);
    }
}


