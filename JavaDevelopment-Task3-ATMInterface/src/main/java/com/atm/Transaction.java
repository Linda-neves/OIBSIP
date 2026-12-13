package com.atm;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Records the transactions of the user 
 * @author Olinda Neves
 */
public class Transaction 
{
	//attributes
   private String transactionType;
   private double amount;
   private double newBalance;
   private String details;
   private String timestamp;
   
   /**
    * Constructs a new Transaction record and automatically captures the current date and time.
    * @param transactionType the type of transaction (e.g., Withdrawal, Deposit, Transfer)
    * @param amount          the amount of the transaction
    * @param newBalance      the updated account balance after the transaction
    * @param details         additional descriptive notes about the transaction
    */
   public Transaction(String transactionType, double amount, double newBalance, String details)
   {
	   this.transactionType = transactionType;
	   this.amount = amount;
	   this.newBalance = newBalance;
	   this.details = details;
	   this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
   }
   
   /**
    * Gets the transaction type the user did(withdrawals,deposit,transfer or received)
    * @return the transaction that was done
    */
   public String getTransactionType()
   {
	   return transactionType;
   }
   
   /**
    * Gets the amount 
    * @return the amount
    */
   public double getAmount()
   {
	   return amount;
   }
   
   /**
    * Gets the updated account balance after the transaction
    * @return the new balance
    */
   public double getNewBalance()
   {
	   return newBalance;
   }
   
   /**
    * Gets the descriptive details of the transaction
    * @return the transaction details
    */
   public String getDetails()
   {
	   return details;
   }
   
   /**
    * Gets the time the transaction was done
    * @return the time
    */
   public String getTimeStamp()
   {
	   return timestamp;
   }
   
   /**
    * Returns a summary of the transaction for the history log
    * @return the formatted transaction record
    */
   @Override 
   public String toString()
   {
	   return String.format("[%s] %-12s | Amount: R%.2f | Balance: R%.2f | %s",timestamp, transactionType, amount, newBalance, details);
   }
}
