package com.rays.oop;

public class Account {
	private String number;
	private String type;
	private double balance;

	public String getnumber() {
		return number;

	}

	public void setnumber(String number) {
		this.number = number;
	}

	public String gettype() {
		return type;
	}

	public void settype(String type) {
		this.type = type;
	}

	public double getbalance() {
		return balance;
	}

	public void setbalance(double balance) {
		this.balance = balance;
	}

	public void deposite(double amount) {
		balance = balance + amount;
	}

	public void withdraw(double amount) {
		if (amount > balance) {
			System.out.println("insufficent fund transfer");
		} else {
			balance = balance - amount;
		}
	}

}
