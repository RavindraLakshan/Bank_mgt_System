package lk.zestora.controller;

import java.util.Scanner;
import lk.zestora.accountDto.AccountDto;
import lk.zestora.serviceImpl.ServiceImpl;

public class Controller {

    Scanner scan = new Scanner(System.in);
    ServiceImpl service = new ServiceImpl();

    public void createAccount() {
        System.out.println("Enter account number: ");
        int accountNo = scan.nextInt();
        scan.nextLine(); // consume leftover newline

        System.out.println("Enter account holder name: ");
        String holderName = scan.nextLine();

        System.out.println("Enter account type (saving/current): ");
        String accountType = scan.nextLine();

        System.out.println("Enter account amount: ");
        float amount = scan.nextFloat();

        AccountDto accountDto = new AccountDto(accountNo, holderName, accountType, amount);

        boolean success = service.createAccount(accountDto);
        if(success) {
            System.out.println("Account created successfully!");
        } else {
            System.out.println("Failed to create account.");
        }

    }
    public void deposit() {
        System.out.println("Enter account number: ");
        int accountNo = scan.nextInt();

        System.out.println("Enter account type (saving/current): ");
        String accountType = scan.next();

        System.out.println("Enter account amount: ");
        float amount = scan.nextFloat();

        AccountDto accountDto2 = new AccountDto(accountNo, accountType, amount);

        boolean deposit = service.deposit(accountDto2);

        if (deposit) {
            System.out.println("Deposit successfully!");
        }else  {
            System.out.println("Failed to deposit account.");
        }

    }
    public void withdraw() {
        System.out.println("Enter account number: ");
        int accountNo = scan.nextInt();

        System.out.println("Enter account type (saving/current): ");
        String accountType = scan.next();

        System.out.println("Enter account amount: ");
        float amount = scan.nextFloat();

        AccountDto accountDto3 = new AccountDto(accountNo, accountType, amount);
        boolean i = service.withdraw(accountDto3);

        if (i) {
            System.out.println("Withdraw successfully!");
        }else {
            System.out.println("Failed to withdraw account.");
        }
    }
    public void transfer() {

        System.out.println("Enter sender_account number: ");
        int accountNo = scan.nextInt();

        System.out.println("Enter receiver_account type: ");
        int receiverAccountNo = scan.nextInt();

        System.out.println("Enter account amount: ");
        float amount = scan.nextFloat();

        boolean out = service.transferMoney(accountNo,receiverAccountNo,amount);

        if (out) {
            System.out.println("Transfer successfully!");
        }else {
            System.out.println("Failed to transfer account.");
        }



    }
}



