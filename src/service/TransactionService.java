package service;

import entity.Account;
import lombok.Getter;

import java.util.ArrayList;import java.util.List;import java.util.Scanner;
import java.util.concurrent.locks.ReentrantLock;

public class TransactionService {

    public TransactionService(List<Account> accounts) {

    this.accounts = accounts;

}



    List<Account> accounts ;
    Scanner sc = new Scanner(System.in);
    public void deposit() {

        System.out.println("enter the account number :");
        String acn = sc.next();
        System.out.println("enter the pin :");
        int pin = sc.nextInt();

        System.out.println("enter the amount:");
        int amount = sc.nextInt();

        for (Account account : accounts) {

            if (acn.equals(account.getAccountNumber())&& pin == account.getPin()) {
                account.getLock().lock();
            try {
                int bal = account.getAvlBal();
                bal = bal + amount;

                account.setAvlBal(bal);
                System.out.println("Money deposited , available balance is :" + bal);
            }finally {
                account.getLock().unlock();
            }

                //System.out.println("Money Deposited, total balance is: " + bal);
                return; // 🔥 IMPORTANT FIX
            }
        }

        System.out.println("Account not found");
    }

    public void withdraw(){
        System.out.println("Enter the account number :");
        String acn = sc.next();
        System.out.println("enter the pin :");
        int pin = sc.nextInt();
        for(Account account : accounts){
            if(acn.equals(account.getAccountNumber())&& pin == account.getPin()){

                System.out.println("Enter the amount to withdraw");
                int amount = sc.nextInt();
                account.getLock().lock();
                try {
                int bal = account.getAvlBal();


                    if (bal >= amount) {

                        int update_bal = bal - amount;
                        account.setAvlBal(update_bal);
                        System.out.println("withdraw successful , available balance is :" + update_bal);

                    } else {
                        System.out.println("insufficient balance");
                    }
                }finally {
                    account.getLock().unlock();
                }
                return;
            }
        }
        System.out.println("Account not found");
    }
    public void transfer() {

        System.out.println("enter your account number:");
        String acn = sc.next();

        System.out.println("enter the pin:");
        int pin = sc.nextInt();

        for (Account sender : accounts) {

            if (acn.equals(sender.getAccountNumber())
                    && pin == sender.getPin()) {

                System.out.println("you successfully logged in");

                System.out.println("enter the amount:");
                int amount = sc.nextInt();

                System.out.println("enter the account number where to transfer:");
                String receiverAcc = sc.next();

                boolean found = false;

                for (Account receiver : accounts) {

                    if (receiverAcc.equals(receiver.getAccountNumber())) {

                        found = true;

                        // 🔐 DEADLOCK SAFE LOCKING
                        if (sender.getAccountNumber()
                                .compareTo(receiver.getAccountNumber()) < 0) {

                            sender.getLock().lock();
                            receiver.getLock().lock();

                        } else {

                            receiver.getLock().lock();
                            sender.getLock().lock();
                        }

                        try {

                            int bal1 = sender.getAvlBal();
                            int bal2 = receiver.getAvlBal();

                            if (bal1 >= amount) {

                                sender.setAvlBal(bal1 - amount);
                                receiver.setAvlBal(bal2 + amount);

                                System.out.println("Transfer successful!");
                                System.out.println("Your new balance: "
                                        + sender.getAvlBal());

                            } else {
                                System.out.println("Insufficient funds");
                            }

                        } finally {

                            receiver.getLock().unlock();
                            sender.getLock().unlock();
                        }

                        return;
                    }
                }

                if (!found) {
                    System.out.println("Receiver account not found");
                }

                return;
            }
        }

        System.out.println("Account not found or invalid PIN");
    }

}
