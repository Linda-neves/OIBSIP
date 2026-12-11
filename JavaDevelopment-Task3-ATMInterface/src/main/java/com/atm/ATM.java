package com.atm;

import java.util.List;
import java.util.Scanner;

public class ATM
{
	private static int maxAttempts = 3;
	private Bank bank;
	private  Scanner scanner;
	
	public ATM(Bank bank)
	{
		this.bank = bank;
		this.scanner = new Scanner(System.in);
	}
	
	public void start()
	{
		System.out.println(bank.getBankName() + " ATM");
		
		Account userAccount = login();
		
		if(userAccount == null)
		{
			System.out.println("Too many failed attempts. Your session has been locked.");
            return;
		}
		
		System.out.println("Login successful! Welcome, " + userAccount.getUserName() + ".");
        mainMenu(userAccount);
        scanner.close();
	}
	
	private Account login()
	{
		int attempts = 0;
		
		while(attempts < maxAttempts)
		{
			System.out.println("Enter User ID: ");
			String userId = scanner.nextLine().trim();
			
			System.out.println("Enter Pin: ");
			String userPin = scanner.nextLine().trim();
			
			Account account = bank.authentication(userId, userPin);
			
			if(account != null)
			{
				return account;
			}
			
			attempts++;
			int remainingAttempts = maxAttempts - attempts;
			
			if(remainingAttempts > 0)
			{
				System.out.println("Invalid User ID or PIN. Attempts remaining: " + remainingAttempts);
			}
		}
		
		return null;
	}
	
	public void mainMenu(Account account)
	{
		boolean running;
		running = true;
		
		while(running)
		{
			System.out.printf("Account: %s (%s) | Current Balance: R%.2f%n", account.getUserName(), account.getUserId(), account.getBalance());
			System.out.println("1. Transaction History");
	        System.out.println("2. Withdraw");
	        System.out.println("3. Deposit");
	        System.out.println("4. Transfer");
	        System.out.println("5. Quit");
	        System.out.print("Select an option (1-5): ");
	        
	        String choice = scanner.nextLine().trim();
	        
	        switch(choice)
	        {
	          case "1":
	        	  transactionHistory(account);
	              break;
	          case "2":
	              withdraw(account);
	              break;
	          case "3":
	              deposit(account);
	              break;
	          case "4":
	              transfer(account);
	              break;
	          case "5":
	              System.out.println("\nThank you for banking with " + bank.getBankName() + ". Goodbye!");
	              running = false;
	              break;
	          default:
	        	  System.out.println("Invalid option. Please enter a number between 1 and 5.");
	        }
		}
		
	}
	
	private void transactionHistory(Account account)
	{
		System.out.println("TRANSACTIONS");
		
		List<Transaction> history = account.getTransactions();
		
		if(history.isEmpty())
		{
			System.out.println("No transactions");
			return;
		}
		
		for(int i = 0; i < history.size(); i++)
		{
			System.out.println((i + 1) + ". " + history.get(i));
		}
	}
	
	private void withdraw(Account account)
	{
		double amount = readAmount("Enter withdrawal amount: R");
		
		if(amount <= 0)
		{
			System.out.println("Withdrawal amount must be greater than zero.");
            return;
		}
		
		if (account.withdraw(amount)) {
            System.out.printf("Withdrawal successful! New balance: R%.2f%n", account.getBalance());
        } else {
            System.out.println("Insufficient Funds.");
        }
	}
	
	private void deposit(Account account)
	{
		double amount = readAmount("Enter deposit amount: R");
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }

        account.deposit(amount);
        System.out.printf("Deposit successful! New balance: R%.2f%n", account.getBalance());
	}
	
	private void transfer(Account account)
	{
		System.out.print("Enter recipient Account ID: ");
		
        String recipientId = scanner.nextLine().trim();

        if (recipientId.equals(account.getUserId())) {
            System.out.println("You cannot transfer funds to your own account.");
            return;
        }

        Account recipient = bank.findAccount(recipientId);
        if (recipient == null) {
            System.out.println("Recipient account not found.");
            return;
        }

        double amount = readAmount("Enter transfer amount " + recipient.getUserName() + ": R");
        
        if (amount <= 0) 
        {
            System.out.println("Transfer amount must be greater than zero.");
            return;
        }
        
        if (account.transfer(recipient, amount)) {
            System.out.printf("Successfully transferred R%.2f to %s. New balance: R%.2f%n",
                    amount, recipient.getUserName(), account.getBalance());
        } else {
            System.out.println("Insufficient Funds.");
        }
	}
	
	private double readAmount(String message)
	{
		System.out.print(message);
		
		String input = scanner.nextLine().trim();
		
		try 
		{
			return Double.parseDouble(input);
		}
		catch(NumberFormatException ex)
		{
			System.err.println("Invalid amount. Please enter a numeric value.");
			return -1;
		}
	}
}