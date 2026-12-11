package com.atm;

import java.util.HashMap;
import java.util.Map;

public class Bank 
{
   private String bankName;
   private Map<String, Account> accounts;
   
   public Bank(String bankName)
   {
	   this.bankName = bankName;
	   this.accounts = new HashMap<>();
	   
   }

  public void addAccount(Account account)
  {
	  accounts.put(account.getUserId(), account);
  }
  
  public Account findAccount(String userId)
  {
	  return accounts.get(userId);
  }
   
  public Account authentication(String userId, String userPin)
  {
	  Account account = accounts.get(userId);
	  
	  if(account != null && account.validatePin(userPin))
	  {
		  return account;
	  }
	  
	  return null;
  }
  
  public String getBankName()
  {
	  return bankName;
  }
}
