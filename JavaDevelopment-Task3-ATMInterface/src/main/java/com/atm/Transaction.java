package com.atm;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction 
{
   private String transactionType;
   private double amount;
   private double newBalance;
   private String details;
   private String timestamp;
   
   public Transaction(String transactionType, double amount, double newBalance, String details)
   {
	   this.transactionType = transactionType;
	   this.amount = amount;
	   this.newBalance = newBalance;
	   this.details = details;
	   this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
   }
   
   public String getTransactionType()
   {
	   return transactionType;
   }
   
   public double getAmount()
   {
	   return amount;
   }
   
   public double getNewBalance()
   {
	   return newBalance;
   }
   
   public String getDetails()
   {
	   return details;
   }
   
   public String getTimeStamp()
   {
	   return timestamp;
   }
   
   @Override 
   public String toString()
   {
	   return String.format("[%s] %-12s | Amount: R%.2f | Balance: R%.2f | %s",timestamp, transactionType, amount, newBalance, details);
   }
}
