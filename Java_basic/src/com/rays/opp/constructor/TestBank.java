package com.rays.opp.constructor;

public class TestBank {
	public static void main(String[] args) {
		AxisBank a = new AxisBank("Ram");
		System.out.println(a.getName());
		System.out.println(a.interestRate());

		HDFCBank b = new HDFCBank("Mohan");
		System.out.println(b.getName());
		System.out.println(b.interestRate());

		ICICIBank c = new ICICIBank("sam");
		System.out.println(c.getName());
		System.out.println(c.interestRate());
	}
}
