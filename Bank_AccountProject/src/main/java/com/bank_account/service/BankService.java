package com.bank_account.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bank_account.module.Bank_Account;
import com.bank_account.repository.BankRepository;

@Service
public class BankService {

	private BankRepository repository;

	public BankService(BankRepository repository) {
		super();
		this.repository = repository;
	}
	
	public void addBankAccount(Bank_Account bank) {
		int row = repository.save(bank);
		if(row>0) {
			System.out.println("Data Inserted Successfull...");
		}else {
			System.out.println("Data Failed To Insert...");
		}
	}
	
	public void updateAccountBalance(String accNo,double amount) {
		int row = repository.update(accNo, amount);
		if(row>0) {
			System.out.println("Balance Update Successfull...");
		}else {
			System.out.println("Account Not Found...");
		}
	}
	
	public void deleteAccount(String accNo) {
		int row = repository.delete(accNo);
		if(row>0) {
			System.out.println("Account Deleted Successfull...");
		}else {
			System.out.println("Account Not Found...");
		}
	}
	
	public void viewAccount(String accNo) {
		Bank_Account bank = repository.viewAccById(accNo);
		if(bank != null) {
			System.out.println(bank.getAccountNo()+" | "
							+bank.getName()+" | "
							+bank.getAccountType()+" | "
							+bank.getPhone()+" | "
							+bank.getBalance()
					);
		}
		else {
			System.out.println("data Not Found");
		}
	}
	
	public void viewAllUsers() {
		List<Bank_Account> list = repository.viewAll();
		list.forEach(bank->System.out.println(bank.getAccountNo()+" | "
				+bank.getName()+" | "
				+bank.getAccountType()+" | "
				+bank.getPhone()+" | "
				+bank.getBalance()
		));
	}
	
	public void transferMoney(String send,String recieve,double amount) {
		try {
			repository.transferAmount(send, recieve, amount);
			System.out.println("Money Transfer Successfully..");
		}catch(RuntimeException e) {
			if("INSUFFICIENT_AMOUNT".equals(e.getMessage())) {
				System.out.println("Insufficient Amount");
			}else {
				System.out.println("Account Not Found.");
			}
		}
	}
	
	
}






























