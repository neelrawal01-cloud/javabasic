package com.rays.io;

import java.io.Serializable;

public class Account implements Serializable{

	private int balance;
	private transient int pin;
	private int ifsc;
	
	public Account(int balance,int pin, int ifsc) {
		this.balance=balance;
		this.pin=pin;
		this.ifsc=ifsc;
	}
		@Override
		public String toString() {
			return "balance:" + balance + ",pin: " + pin + ",ifsc:" +ifsc;
		}

}
