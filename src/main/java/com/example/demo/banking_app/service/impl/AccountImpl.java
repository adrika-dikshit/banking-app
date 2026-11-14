package com.example.demo.banking_app.service.impl;

import com.example.demo.banking_app.dto.AccountDto;
import com.example.demo.banking_app.entity.Account;
import com.example.demo.banking_app.mapper.AccountMapper;
import com.example.demo.banking_app.repository.AccountRepo;
import com.example.demo.banking_app.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
//implements- reserved keyword which adopts and adheres to an interface
// teh implementing class overrides and writes code for every abstract method present in the inteface
public class AccountImpl implements AccountService{

//  the class needs account repo (repnsibel forsaving account, fetching acc and deleting account) to talk to the database
    private AccountRepo accountRepo; //dependecy injection; this declared dependency on repository

    public AccountImpl(AccountRepo accountRepo) {
        this.accountRepo = accountRepo; // calling of the next step like how it happened for the controller to service
    }

    @Override // this means the method is overriding then method from the interface
    public AccountDto createAccount(AccountDto accountDto) //the data comes from teh controller layer
    {
        // dto is used for api communication, entity is used for DB, repo only understands entity objects
        // hence teh conversion is happening, mapper is used for conversion
        Account account= AccountMapper.mapToAccount(accountDto);
        Account savedAccount= accountRepo.save(account);// saving data to the database
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
        Account account= accountRepo.findById(id).orElseThrow(()-> new RuntimeException("Account does not exist"));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto deposit(Long id, double amount) {
        Account account= accountRepo.findById(id).orElseThrow(()-> new RuntimeException("Account does not exist"));
        double total=account.getBalance()+amount;
        account.setBalance(total);
        Account savedAccount= accountRepo.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccount() {
        List<Account>accounts= accountRepo.findAll(); //we got list of accounts
        return accounts.stream().map((account) -> AccountMapper.mapToAccountDto(account)).collect(Collectors.toList()); //lets convert the list into accountDto
    }

    @Override
    public void deleteAccount(Long id) {
        Account account= accountRepo.findById(id).orElseThrow(()-> new RuntimeException("Account does not exist"));
        accountRepo.deleteById(id);
    }


}
