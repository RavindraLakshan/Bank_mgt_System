package lk.zestora.accountDto;

import lk.zestora.controller.Controller;

public class AccountDto {

    private int accountNo;
    private String holderName;
    private String accountType;

    public AccountDto(int accountNo, String accountType, float balance) {
        this.accountNo = accountNo;
        this.accountType = accountType;
        this.balance = balance;
    }

    private float balance;

    public AccountDto(int accountNo, String holderName, String accountType, float balance) {

        this.setAccountNo(accountNo);
        this.setHolderName(holderName);
        this.setAccountType(accountType);
        this.setBalance(balance);
    }

    public int getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        if (balance > 500) {
            this.balance = balance;
        }else {
            System.out.println("cant add balance its less than 500");

        }

    }
}
