package com.bank_account.repository;

import java.util.List;

import com.bank_account.module.Bank_Account;

public interface BankRepository {

	int save(Bank_Account account);
	int update(String accountNo,double amount);
	int delete(String accountNo);
	Bank_Account viewAccById(String accountNo);
	List<Bank_Account> viewAll();
	void transferAmount(String sender,String reciever,double amount);
	
}
