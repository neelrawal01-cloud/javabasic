package com.rays.oop.polymorphism;

public class ICICIBank extends Bank {

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return "ICICIBANK";
	}

	@Override
	public double interestRate() {
		return 24.6;
	}

}
