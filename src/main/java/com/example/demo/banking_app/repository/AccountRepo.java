package com.example.demo.banking_app.repository;

import com.example.demo.banking_app.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
//Basically repo creates all the basic methods that are needed and we can directly call those methods, but ew can also
//write our own methods to call in the entity(is it only entity)
//JpaRepository<Account, Long>- provides readymade set of the common data base operations
public interface AccountRepo extends JpaRepository<Account, Long> {
}
//Entity = What data looks like
//Repository = How data is stored/retrieved
//Service = Business logic
//Controller = Handles requests

//dto class next