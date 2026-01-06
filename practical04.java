// Design a class hierarchy for bank accounts. Create a base class BankAccount with  properties like accountNumber and balance. Then, create two subclasses:  SavingsAccount and CurrentAccount. Implement methods to deposit and withdraw  money, and override a method to display account details specific to each account  type.

import java.util.Scanner;

class BankAccount {
    String accountNumber;
    double balance = 0;
}

class SavingAccount extends BankAccount {
    void deposite(double money) {
        if (money > 0) {
            balance = balance + money;
            System.out.println(money + "amount deposited successfully...");
        } else {
            System.out.println("wrong amount !");
        }
    }

    void withdraw(double money) {
        if (money < balance) {
            balance = balance - money;
            System.out.println(money + " collect your cash...");
        } else {
            System.out.println("not enough balance");
        }
    }

    void display() {
        System.out.println("saving account \n account number :" + accountNumber);
    }
}

class CurrentAccount extends BankAccount {
    void deposite(double money) {
        if (money > 0) {
            balance = balance + money;
            System.out.println(money + "amount deposited successfully...");
        } else {
            System.out.println("wrong amount !");
        }
    }

    void withdraw(double money) {
        if (money < balance) {
            balance = balance - money;
            System.out.println(money + " collect your cash...");
        } else {
            System.out.println("not enough balance");
        }
    }

    void display() {
        System.out.println("Current account \n account number :" + accountNumber);
    }
}

public class practical04 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter account type : \n 1- savingAccount \n 2- currentAccount");
        int type = s.nextInt();
        switch (type) {
            case 1:
                SavingAccount sa = new SavingAccount();
                System.out.println("enter account number : ");
                sa.accountNumber = s.next();
                System.out.println("1- deposite or 2- withdraw");
                int action = s.nextInt();

                if (action == 1) {
                    System.out.println("enter amount :- ");
                    double amount = s.nextInt();
                    sa.deposite(amount);
                    sa.display();
                } else if (action == 2) {
                    System.out.println("enter amount :- ");
                    double amount = s.nextInt();
                    sa.withdraw(amount);
                    sa.display();
                }
                break;
            case 2:
                CurrentAccount ca = new CurrentAccount();
                System.out.println("enter account number : ");
                ca.accountNumber = s.next();
                System.out.println("1- deposite or 2- withdraw");
                int actions = s.nextInt();
                if (actions == 1) {
                    System.out.println("enter amount :- ");
                    double amount = s.nextInt();
                    ca.deposite(amount);
                    ca.display();
                } else if (actions == 2) {
                    System.out.println("enter amount :- ");
                    double amount = s.nextInt();
                    ca.withdraw(amount);
                    ca.display();
                }
                break;
            default:
                System.out.println("something went wrong........");
        }
    }
}
