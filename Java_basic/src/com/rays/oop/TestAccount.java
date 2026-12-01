package com.rays.oop;

public class TestAccount {
	public static void main(String[] args) {
		Account a1 = new Account();
		a1.setbalance(12.50);
		a1.setnumber("12");
		a1.settype("saving");
		System.out.println(a1.getbalance());
		System.out.println(a1.getnumber());
		System.out.println(a1.gettype());

		a1.deposite(15.50);
		System.out.println(a1.getbalance());
		a1.withdraw(88);
		System.out.println(a1.getbalance());
	}
}
