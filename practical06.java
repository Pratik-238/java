// Implement a Java program demonstrating the use of abstract classes and  interfaces in a banking application scenario. Define classes Account (abstract class),  SavingsAccount, and CurrentAccount implementing different interfaces for  operations like deposit, withdraw, and calculateInterest.   

import java.util.Scanner;

interface withdrawing {
    void withdraw(double money);
}

interface depositing {
    void deposite(double money);
}

interface calculateInterest {
    void interest();
}

abstract class Account {
    String holderName;
    double accountNumber, balance;

    Account(String holdername, double ac, double bal) {
        this.holderName = holdername;
        this.accountNumber = ac;
        this.balance = bal = 10000;
    }

    void details() {
        System.out.println("account holder :" + holderName);
        System.out.println("account number" + accountNumber);
        System.out.println("balance :" + balance);
    }
}

class Saving_Accounts extends Account implements withdrawing, depositing, calculateInterest {

    Saving_Accounts(String holdername, double ac, double bal) {
        super(holdername, ac, bal);
    }

    public void interest() {
        double interestRate = 0.04;
        double interests = balance * interestRate;
        System.out.println("the interest is " + (interests));
    }

    public void deposite(double money) {
        if (money > 0) {
            balance = balance + money;
            System.out.println(money + "amount is updated to the account..");
        } else {
            System.out.println("amount error");
        }
    }

    public void withdraw(double money) {
        if (money >= balance) {
            balance = balance + money;
            System.out.println(money + "collect your amount");
        } else {
            System.out.println("not enough balance");
        }
    }
}

class Current_Accounts extends Account implements withdrawing, depositing, calculateInterest {
    Current_Accounts(String holdername, double ac, double bal) {
        super(holdername, ac, bal);

    }

    public void interest() {
        double interestRate = 0.10;
        double interests = balance * interestRate;
        System.out.println("the interest is " + (interests));
    }

    public void deposite(double money) {
        if (money > 0) {
            balance = balance + money;
            System.out.println(money + "amount is updated to the account..");
        } else {
            System.out.println("amount error");
        }
    }

    public void withdraw(double money) {
        if (money >= balance + 1000) {
            balance = balance + money;
            System.out.println(money + "collect your amount");
        } else {
            System.out.println("not enough balance");
        }
    }
}

public class practical06 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String type, holderName;
        Double ac, bal = 10000.0;
        System.out.println("Enter Account Type");
        type = s.nextLine();
        System.out.println("enter holder name");
        holderName = s.nextLine();
        System.out.println("enter ac no");
        ac = s.nextDouble();
        Saving_Accounts sa = new Saving_Accounts(holderName, ac, bal);
        Current_Accounts ca = new Current_Accounts(holderName, ac, bal);

        if (type.toLowerCase().equals("saving")) {
            System.out.println("Select 0- deposite \n 1- withdraw");
            int select = s.nextInt();
            if (select == 1) {
                System.out.println("enter amount to withdraw : ");
                double amount = s.nextDouble();
                sa.withdraw(amount);
            } else {
                System.out.println("enter amount to deposite : ");
                double amount = s.nextDouble();
                sa.deposite(amount);
            }
            sa.details();
        } else if (type.toLowerCase().equals("current")) {
            System.out.println("Select 0- deposite \n 1- withdraw");
            int select = s.nextInt();
            if (select == 1) {
                System.out.println("enter amount to withdraw : ");
                double amount = s.nextDouble();
                ca.withdraw(amount);
            } else {
                System.out.println("enter amount to deposite : ");
                double amount = s.nextDouble();
                ca.deposite(amount);
            }
            ca.details();
        }
    }
}
