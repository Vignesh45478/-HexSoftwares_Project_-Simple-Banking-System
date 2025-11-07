package com.HexSoftware;

//Project 1 - SimpleBankingSystem

import java.util.Scanner;

public class SimpleBankingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Customer customer = null;
		
		System.out.println("====== WELCOME TO HELLO BANK ======");
		
		//Create a new account
		
		System.out.println("Enter your name: ");
		String name=sc.nextLine();
		
		System.out.println("Enter account number: ");
		String accNumber=sc.nextLine();
		
		System.out.println("Enter your Initial Deposit amount: ");
		double initialBalance=sc.nextDouble();
		
		customer = new Customer(name, accNumber, initialBalance);
		System.out.println("\nAccount created sucessfully!");
		
		int choice;
		do {

			System.out.println("\n===== MENU =====");
			System.out.println("1. Deposit Money");
			System.out.println("2. Withdraw Money");
			System.out.println("3. Check balance");
			System.out.println("4. View Account Info");
			System.out.println("5. Exit");
			System.out.println("Enter your Choice: ");
			choice = sc.nextInt();
			
			switch (choice) {
			case 1:
				System.out.print("Enter amount to deposit: ");
				double depositAmount=sc.nextDouble();			
				customer.getAccount().deposit(depositAmount);
				break;
				
			case 2:
				System.out.print("Enter amount to Withdraw: ");
				double withdrawAmount= sc.nextDouble();
				customer.getAccount().withdraw(withdrawAmount);
				break;
				
			case 3:
				System.out.printf("Your Current Balance: $%.2f%n",customer.getAccount().getBalance());
				break;
				
			case 4:
				customer.displayCustomerInfo();
				break;
				
			case 5:
				System.out.println("Thank you for using Hello Banking System!");
				break;
				
			default:
				System.out.println("Invalid choice! Pleace try again");
		    }
			
		}while (choice !=5);
		
		sc.close();
		}

}
	

class BankAccount{
	private double balance;
	
	// Constructor
	public BankAccount(double initialBalance) {
		if(initialBalance>=0) {
			this.balance=initialBalance;
		} else {
			System.out.println("initial balance cannot be negative. Setting balance to 0");
			this.balance=0;
		}
	}
	
	// Deposit money
	public void deposit(double amount) {
		if(amount > 0) {
			balance += amount;
			System.out.println("Successfully deposited: $" + amount);
		} else {
		System.out.println("Deposited amount must be positive!");
		}
	}
	
	// Withdraw money
	public void withdraw(double amount) {
		if(amount <= 0) {
			System.out.println("Withdraw amount must be positive!");
		} else if( amount > balance) {
			System.out.println("Insufficient Funds!");
		} else {
			balance -= amount;
			System.out.println("Successfully withdraw: $" + amount);
		}
	}
	
	// Check balance
	public double getBalance() {
		return balance;
	}
}


// Customer class
class Customer{
	
	private String name;
	private String accountNumber;
	private BankAccount account;
	
	// Constructor
	public Customer(String name,String accountNumber, double initialBalance) {
		this.name=name;
		this.accountNumber=accountNumber;
		this.account=new BankAccount(initialBalance);
	}
	
	//Getters
	public String getName() {
		return name;
	}
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public BankAccount getAccount() {
		return account;
	}
	
	//Display customer info
	public void displayCustomerInfo() {
		System.out.println("\nCustomer Name: " + name);
		System.out.println("AccountNumber: " + accountNumber);
		System.out.printf("Current Balance: $%.2f%n", account.getBalance());
	}
}


