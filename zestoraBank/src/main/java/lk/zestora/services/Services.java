package lk.zestora.services;

import lk.zestora.accountDto.AccountDto;

public interface Services {
    boolean createAccount(AccountDto accountDto);
    boolean deposit(AccountDto accountDto2);
    boolean withdraw(AccountDto accountDto2);
    boolean transferMoney(int accountNo,int receiverAccountNo, float amount);



}
