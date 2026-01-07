package net.javaproject.BankingApp.service.impl;

import net.javaproject.BankingApp.dto.Accountdto;
import net.javaproject.BankingApp.entity.Account;
import net.javaproject.BankingApp.exception.AccountException;
import net.javaproject.BankingApp.mapper.AccountMapper;
import net.javaproject.BankingApp.repository.AccountRepository;
import net.javaproject.BankingApp.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public Accountdto createAccount(Accountdto accountdto) {
        Account account =AccountMapper.mapToAccount(accountdto);
        Account savedAccount= accountRepository.save(account);
        return AccountMapper.mapToAccountdto(savedAccount);

    }

    @Override
    public Accountdto getAccountById(Long id) {
        Account account = accountRepository.findById(id).orElseThrow(() -> new AccountException("Accounts does not exits"));
        return AccountMapper.mapToAccountdto(account);
    }



    @Override
    public Accountdto deposit(Long id, double amount) {
        Account account = accountRepository.findById(id).orElseThrow(() -> new AccountException("Accounts does not exits"));
        double total=account.getBalance()+  amount;
        account.setBalance(total);
       Account savedaccount = accountRepository.save(account);
        return AccountMapper.mapToAccountdto(savedaccount);
    }

    @Override
    public Accountdto withdraw(Long id, double amount) {
        Account account = accountRepository.findById(id).orElseThrow(() -> new AccountException("Accounts does not exits"));
        if(account.getBalance()<amount){
            throw new RuntimeException("Insuffisent bank balance");
        }
        double total=account.getBalance()-  amount;
        account.setBalance(total);
        Account savedaccount = accountRepository.save(account);
        return AccountMapper.mapToAccountdto(savedaccount);
    }

    @Override
    public List<Accountdto> getAllAccounts() {
        List<Account> accounts=accountRepository.findAll();
       return accounts.stream().map(AccountMapper::mapToAccountdto)
               .collect(Collectors.toList());
    }

    @Override
    public void deleted(Long id) {
        Account account = accountRepository.findById(id).orElseThrow(() -> new AccountException("Accounts does not exits"));
        accountRepository.deleteById(id);
    }



}
