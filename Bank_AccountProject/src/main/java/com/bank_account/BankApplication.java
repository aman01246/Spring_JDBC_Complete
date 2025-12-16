package com.bank_account;

import java.util.Scanner;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.bank_account.module.Bank_Account;
import com.bank_account.service.BankService;

public class BankApplication {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		ConfigurableApplicationContext ctx = new AnnotationConfigApplicationContext(BankConfig.class);
		BankService service = ctx.getBean(BankService.class);

		while (true) {
			System.out.println("""
					1) press 1 for Add Bank Details
					2) press 2 for Update Bank Details
					3) press 3 for Delte Bank Details
					4) press 4 for View Account By AccountNo
					5) press 5 for View All Accounts
					6) press 6 for Transfer Amount
					7) press 7 for exit
					Enter Your Choice :
					""");
			int ch = Integer.parseInt(sc.nextLine());
			switch (ch) {
			case 1 -> {
				System.out.print("Enter Account Number :");
				String acc = sc.nextLine();

				System.out.print("Enter Account Holder :");
				String name = sc.nextLine();

				System.out.print("Enter Account Type[Saving/Current] :");
				String acctype = sc.nextLine();

				System.out.print("Enter Account Phone :");
				String phone = sc.nextLine();

				System.out.print("Enter Account Balance :");
				double amt = Double.parseDouble(sc.nextLine());

				Bank_Account bank = new Bank_Account(acc, name, acctype, phone, amt);
				service.addBankAccount(bank);
				System.out.println("\n==============================================\n");

			}
			case 2 -> {

				System.out.print("Enter Account Number :");
				String acc = sc.nextLine();

				System.out.print("Enter Account Balance :");
				double amt = Double.parseDouble(sc.nextLine());

				service.updateAccountBalance(acc, amt);
				System.out.println("\n==============================================\n");
			}

			case 3 -> {
				System.out.print("Enter Account Number :");
				String acc = sc.nextLine();

				service.deleteAccount(acc);
				System.out.println("\n==============================================\n");

			}
			case 4 -> {
				System.out.print("Enter Account Number :");
				String acc = sc.nextLine();

				service.viewAccount(acc);
				System.out.println("\n==============================================\n");

			}
			case 5 -> {

				System.out.println("Please wait data fetching...");
				service.viewAllUsers();
				System.out.println("\n==============================================\n");

			}
			case 6 -> {

				System.out.print("Enter Sender Account Number :");
				String send = sc.nextLine();

				System.out.print("Enter Reciever Account Number :");
				String reciever = sc.nextLine();

				System.out.print("Enter Transfer Amount :");
				double balance = Double.parseDouble(sc.nextLine());

				service.transferMoney(send, reciever, balance);
				System.out.println("\n==============================================\n");

			}
			case 7 -> {
				System.out.println("ThankYou for using our service . Visit Again....");
				ctx.close();
				sc.close();
				System.exit(0);

			}
			default -> System.out.println("Invalid Choice.");

			}
		}

	}

}
