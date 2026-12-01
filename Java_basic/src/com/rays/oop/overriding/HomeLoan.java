package com.rays.oop.overriding;

public class HomeLoan {
	public static void main(String[] args) {
		AxisBank a = new AxisBank();
		System.out.println(a.getName());
		System.out.println(a.interestRate());
		
		ICICIBank b = new ICICIBank();
		System.out.println(b.getName());
		System.out.println(b.interestRate());
		
		HDFCBank c = new HDFCBank();
		System.out.println(c.getName());
		System.out.println(c.interestRate());
	}
}
