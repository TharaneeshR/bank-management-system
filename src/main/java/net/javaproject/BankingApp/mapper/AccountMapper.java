package net.javaproject.BankingApp.mapper;

import net.javaproject.BankingApp.dto.Accountdto;
import net.javaproject.BankingApp.entity.Account;

public class AccountMapper {

    public static Account mapToAccount(Accountdto accountdto){
        return new Account(
                accountdto.getId(),
                accountdto.getAccountHolderName(),
                accountdto.getBalance()
        );
    }

    public static Accountdto mapToAccountdto(Account account){
        return new Accountdto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
    }
}
