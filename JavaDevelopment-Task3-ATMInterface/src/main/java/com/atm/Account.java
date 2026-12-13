package com.atm;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer's bank account with their history of transactions and balance
 * @author Olinda Neves
 */
public class Account 
{
	//attributes
   private String userName;
   private String userId;
   private String userPin;
   private double balance;
   private ArrayList<Transaction> transactions;
   
   /**
    * Constructs a new Account with the specified user details and starting balance.
    * @param userId           user's ID
    * @param userPin          user's Pin
    * @param userName         user's name
    * @param availableBalance the initial balance of the account
    */
   public Account(String userId, String userPin, String userName, double availableBalance)
   {
	   this.userId = userId;
	   this.userPin = userPin;
	   this.userName = userName;
	   this.balance = availableBalance;
	   this.transactions = new ArrayList<>();
   }
   
   /**
    * Gets the user ID
    * @return the user ID
    */
   public String getUserId()
   {
	   return userId;
   }
   
   /**
    * Gets the pin of the user.
    * @return the user pin
    */
   public String getUserPin()
   {
	   return userPin;
   }
   
   /**
    * Gets the name of the user.
    * @return the user name
    */
   public String getUserName()
   {
	   return userName;
   }
   
   /**
    * Gets the current available balance of the account.
    * @return the current balance
    */
   public double getBalance()
   {
	   return balance;
   }
   
   /**
    * Gets the list of all transactions recorded during the current session.
    * @return the list of transactions
    */
   public List<Transaction> getTransactions()
   {
	   return transactions;
   }
   

   /**
    * Withdraws a specified amount from the account if it is positive and within the available balance, then logs the transaction.
    * @param amount the amount to withdraw
    * @return true if the withdrawal succeeds; false if the amount is invalid or funds are insufficient
    */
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
   
   /**
    * Deposits amount into the account and logs the transaction.
    * @param amount the monetary amount to deposit
    */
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
   
   /**
    * Transfers amount to a valid recipient account, updating both balances and logging the transaction on both accounts.
    * @param recipient the target Account receiving the funds
    * @param amount    the amount to transfer
    * @return true if the transfer succeeds; false if the recipient is null, amount is invalid, or funds are insufficient
    */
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
   
   /**
    * Verifies whether the entered PIN matches the account's stored PIN.
    * @param pin the PIN entered by the user
    * @return true if the PIN matches; false otherwise
    */
   public boolean validatePin(String pin)
   {
	   return this.userPin.equals(pin);
   }
   
   
}
