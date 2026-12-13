package com.atm;

/**
 * Entry point for the ATM console application.
 * @author Olinda Neves
 */
public class main {

	public static void main(String[] args) 
	{
		Bank bank = new Bank("National Bank");
		
		// Seed sample accounts so you can log in and test transfers
        bank.addAccount(new Account("1001", "1234", "Thabo", 5000.00));
        bank.addAccount(new Account("1002", "4321", "Lerato", 2500.00));
        
		ATM atm = new ATM(bank);
		atm.start();

	}

}
