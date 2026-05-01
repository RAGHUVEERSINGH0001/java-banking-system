package service;

import entity.Account;

import java.lang.reflect.GenericArrayType;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankingService {
    public BankingService(List<Account> accounts) {
        this.accounts = accounts;
    }

    Scanner sc = new Scanner(System.in);

    List<Account> accounts ;

    public void CreateAcn(){

        System.out.println("Enter the holders name:");
        String holderName = sc.nextLine();
        System.out.println("Enter the balance:");

        int avlBal = sc.nextInt();

       // sc.nextLine();
        System.out.println("enter the 4 digit pin :");
        int pin = sc.nextInt();

        String acn = "ACC" + (accounts.size() +1);

        Account account = new Account(acn,holderName,pin,avlBal);
        accounts.add(account);
        System.out.println("Account created successfully , with account number is : "+acn);
    }


    public void checkbal() {

        System.out.println("Enter the account number :");
        String acn = sc.next();

        System.out.println("enter the pin :");
        int pin = sc.nextInt();

        for (Account account : accounts) {

            if (acn.equals(account.getAccountNumber()) && pin == account.getPin()) {
                System.out.println("available balance is :" + account.getAvlBal());
                return;
            }
        }

        System.out.println("account not found or invalid PIN");
    }






}
