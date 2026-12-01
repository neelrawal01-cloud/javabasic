package com.rays.exceptionHandling;

public class Account {
	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public void withdraw(double amount) {
		if (amount > balance) {
			throw new InsufficentFundException();
		} else {
			balance = balance - amount;
			System.out.println("new balance: " + this.balance);
		}
	}

}


