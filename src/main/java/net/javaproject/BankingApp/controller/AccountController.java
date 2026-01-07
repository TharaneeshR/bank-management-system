package net.javaproject.BankingApp.controller;

import net.javaproject.BankingApp.dto.Accountdto;
import net.javaproject.BankingApp.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    //Add Account
    @PostMapping
    public ResponseEntity<Accountdto> addAccount(@RequestBody Accountdto accountdto){
        return  new ResponseEntity<>(accountService.createAccount(accountdto), HttpStatus.CREATED);
    }

    //Get Account
    @GetMapping("/{id}")
    public ResponseEntity<Accountdto> getAccountById(@PathVariable  Long id){
        Accountdto accountdto = accountService.getAccountById(id);
        return ResponseEntity.ok(accountdto);
    }

    // deposit
    @PutMapping("/{id}/deposit")
    public ResponseEntity<Accountdto> deposit(@PathVariable  Long id, @RequestBody Map<String,Double> request){
        Double amount = request.get("amount");
       Accountdto accountdto= accountService.deposit(id,amount);
       return ResponseEntity.ok(accountdto);
    }
    // withdrawing
    @PutMapping("/{id}/withdraw")
    public ResponseEntity<Accountdto>withdraw(@PathVariable Long id, @RequestBody Map<String,Double> request){
        Double amount= request.get("amount");
        Accountdto accountdto=accountService.withdraw(id,amount);
        return ResponseEntity.ok(accountdto);
    }


    // find all accounts
    @GetMapping
    public ResponseEntity<List<Accountdto>>getAllAccounts(){
        List<Accountdto> accounts= accountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
    }
    //Deleted
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleted(@PathVariable  Long id){
        accountService.deleted(id);
        return ResponseEntity.ok("Account deleted succesfully");
    }
}
