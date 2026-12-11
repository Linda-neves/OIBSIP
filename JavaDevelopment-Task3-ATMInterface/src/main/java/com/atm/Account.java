package com.atm;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 */
public class Account 
{
   private String userName;
   private String userId;
   private String userPin;
   private double balance;
   private ArrayList<Transaction> transactions;
   
   public Account(String userId, String userPin, String userName, double availableBalance)
   {
	   this.userId = userId;
	   this.userPin = userPin;
	   this.userName = userName;
	   this.balance = availableBalance;
	   this.transactions = new ArrayList<>();
   }
   
   public String getUserId()
   {
	   return userId;
   }
   
   public String getUserPin()
   {
	   return userPin;
   }
   
   public String getUserName()
   {
	   return userName;
   }
   
   public double getBalance()
   {
	   return balance;
   }
   
   public List<Transaction> getTransactions()
   {
	   return transactions;
   }
   
   public boolean withdraw(double amount)
   {
	   if(amount <= 0 || amount > balance)
	   {
		   return false;
	   }
	   
	   balance -= amount;
	   transactions.add(new Transaction("Withdrawal", amount, balance, "ATM cash withdrawal"));
	   return true;
   }
   
   public boolean deposit(double amount)
   {
	   if(amount <= 0)
	   {
		   return false;
	   }
	   
	   balance += amount;
	   transactions.add(new Transaction("Deposit", amount, balance, "Cash deposit"));
	   return true;
   }
   
   public boolean transfer(Account recipient, double amount)
   {
	   if(recipient == null || amount <= 0 || amount > balance)
	   {
		   return false;
	   }
	   
	   balance -= amount;
	   recipient.balance += amount;
	   
	   transactions.add(new Transaction("Transfered Amount", amount, balance, "Transferred to " + recipient.getUserId() + " (" + recipient.getUserName() + ")"));
	   
	   recipient.transactions.add(new Transaction("Received Amount", amount, recipient.balance,"Received from " + userId + " (" + userName + ")"));
	   
	   return true;
   }
   
   public boolean validatePin(String pin)
   {
	   return this.userPin.equals(pin);
   }
   
   
}
