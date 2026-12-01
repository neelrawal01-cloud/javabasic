package com.rays.oop.polymorphism;

public class TestBankbyMethodArguments {
	public static void main(String[] args) {

		Bank[] banks = new Bank[3];
		banks[0] = new AxisBank();
		banks[1] = new HDFCBank();
		banks[2] = new ICICIBank();

		AxisBank a = (AxisBank) banks[0];
		HDFCBank h = (HDFCBank) banks[1];
		ICICIBank c = (ICICIBank) banks[2];
		                                
		getEveryMethod(banks);

	}

	public static void getEveryMethod(Bank[] banks) {

		for (Bank b : banks) {
			System.out.println(b.getName());
			System.out.println(b.interestRate());

		}

	}

}