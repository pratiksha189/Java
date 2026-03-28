package Assignments.BankManagement;

import Day07.BankApp.Operation;

import java.util.Scanner;

public class TestBankManagement {

    public static void main(String[] args) {
        System.out.println("Welcome to Bank Management System");
        Scanner sc = new Scanner(System.in);
        operations op = new operations();

        int choice;
        do{
            System.out.println("1. Create and add  Account\n 2. transfer Money\n 3.Credit Money \n 4. Debit Money");
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();
            switch(choice){
                case 1:op.addUsersData();break;
                case 2:op.transferMoney();break;
                case 3:op.CreditMoney();break;
                case 4:op.DebitMoney();break;
                case 0:System.exit(0);break;
                default:System.out.println("Invalid choice");
            }
        }while(choice!=0);
    }
}
