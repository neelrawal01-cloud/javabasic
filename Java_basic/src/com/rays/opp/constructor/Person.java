package com.rays.opp.constructor;

public class Person {

	private String accNumber;
	private String accType;
	private double balance;
	
	public Person() {
	}

	public Person(String accNumger, String accType, double balance) {
		this.accNumber = accNumger;
		this.accType = accNumger;
		this.balance = balance;
	}

	public String getAccNumber() {
		return accNumber;
	}

	public String getAccType() {
		return accType;
	}

	public double getBalance() {
		return balance;
	}

}
