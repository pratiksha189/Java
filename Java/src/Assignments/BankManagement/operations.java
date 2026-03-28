package Assignments.BankManagement;

import java.util.ArrayList;

public class operations {
    public void addUsersData(){
        ArrayList<Accounts> accountsArraylist = new ArrayList<Accounts>();
        accountsArraylist.add(new Accounts(101,"Vijay",93000));
        accountsArraylist.add(new Accounts(102,"pratiksha",93400));
        accountsArraylist.add(new Accounts(104,"Ashish",93400));
        accountsArraylist.add(new Accounts(105,"pranita",93400));
        accountsArraylist.add(new Accounts(103,"anhad",93400));
        accountsArraylist.add(new Accounts(103,"pranay",93400));
        accountsArraylist.add(new Accounts(106,"adesh",93400));
        accountsArraylist.add(new Accounts(107,"prathmesh",93400));
    }


    public void transferMoney() {
        System.out.println("Transfer Money");
    }


    public void CreditMoney(){
        System.out.println("Credit Money");
    }


    public void DebitMoney(){
        System.out.println("Debit Money");
    }


}
