package com.atm;

import java.util.HashMap;
import java.util.Map;

/**
 *  Manages registered customer accounts and handles user authentication
 *  @author Olinda Neves
 */
public class Bank 
{
	//attributes
   private String bankName;
   private Map<String, Account> accounts;
   
   /**
    *Constructs a new Bank instance with the specified name and initializes an empty collection of customer accounts.
    * @param bankName the name of the bank
    */
   public Bank(String bankName)
   {
	   this.bankName = bankName;
	   this.accounts = new HashMap<>();
	   
   }

   /**
    * Adds a customers account when registered
    * @param account the users account
    */
  public void addAccount(Account account)
  {
	  accounts.put(account.getUserId(), account);
  }
  
  /**
   * Finds the registered users account  
   * @param userId The account ID of the user
   * @return The account of the user
   */
  public Account findAccount(String userId)
  {
	  return accounts.get(userId);
  }
   
  /**
   * Checks if the users ID and Pin are valid
   * @param userId The user's ID
   * @param userPin The user's Pin
   * @return the account of the user if the details are correct
   */
  public Account authentication(String userId, String userPin)
  {
	  Account account = accounts.get(userId);
	  
	  if(account != null && account.validatePin(userPin))
	  {
		  return account;
	  }
	 
	  return null;
  }
  
  /**
   * Gets the name of the bank
   * @return the bank name
   */
  public String getBankName()
  {
	  return bankName;
  }
}
