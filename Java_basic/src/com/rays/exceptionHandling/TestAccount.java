package com.rays.exceptionHandling;

public class TestAccount {
	public static void main(String[] args) {
		Account a = new Account();
		a.setBalance(50.0);
		System.out.println("currbal-" + a.getBalance());
		a.withdraw(15.5);

	}
}
