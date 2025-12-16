package com.bank_account.module;

public class Bank_Account {

	private String accountNo;
	private String name;
	private String accountType;
	private String phone;
	private double balance;

	public Bank_Account() {
		super();
	}

	public Bank_Account(String accountNo, String name, String accountType, String phone, double balance) {
		super();
		this.accountNo = accountNo;
		this.name = name;
		this.accountType = accountType;
		this.phone = phone;
		this.balance = balance;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

}
