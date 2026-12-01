package com.example.demo.banking_app.controller;

import com.example.demo.banking_app.dto.AccountDto;
import com.example.demo.banking_app.entity.Account;
import com.example.demo.banking_app.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

//HANDLES HTTP request and delegates work to the SERVICE

//what is requestbody- converts the json into java object
@RestController // to show that this class handles REST API requests, whatever is returned to it, gets converted to JSON
@RequestMapping("/api/accounts") // this is written to avoid class level(@GetMapping, @PostMapping) prefix repetition
public class AccountController { // defines controller class
    private AccountService accountService; // this declared dependency on the service
    //will use constructor based dependency injection to inject the service here
    // right click generate constructor
    public AccountController(AccountService accountService) { //spring sees account controller needs account service and calls the constructor automatically
        this.accountService = accountService;// assign injected service inject to controller variable
    }

    //Add account
    //we create a method and then we make it rest api by using annotations
    //@RequestBody- converts the JSON to DTO
    @PostMapping
//    ResponseEntity <AccountDto>- this means the response sends the method returns the full HTTP response
//    AccountDto- not in the brackets- this is the response body type, spring converts it into JSON automatically
//    @RequestBody tells spring take the incoming request body and convert it into java object
//    and after the conversion- AccountDto accountDto java object gets created
//    creating custom HTTP response and the inner bracket part- controller delegates work to the service
    public ResponseEntity <AccountDto> addAccount(@RequestBody AccountDto accountDto){
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
//    public  ResponseEntity<AccountDto> getAccountById(- Returns HTTP response containing account data.
//    @PathVariable Long id- extracts value from the url path

    public  ResponseEntity<AccountDto> getAccountById(@PathVariable Long id){
        AccountDto accountDto= accountService.getAccountById(id); // controller delegates to the service
        return ResponseEntity.ok(accountDto);
    }
    //Deposit
    @PutMapping("/{id}/deposit")
    public ResponseEntity<AccountDto> deposit(@PathVariable Long id, @RequestBody Map<String, Double> request){
        AccountDto accountDto =accountService.deposit(id, request.get("amount"));
        return ResponseEntity.ok(accountDto);
    }
    //get all accounts
    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccounts(){
        List<AccountDto> accounts= accountService.getAllAccount();
        return ResponseEntity.ok(accounts);
    }
    //delete account
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
        accountService.deleteAccount(id);
        return ResponseEntity.ok("Account is deleted");
    }

//    ResponseEntity- gives control over the http response- 201, 401 etc and response Body, headers
}
