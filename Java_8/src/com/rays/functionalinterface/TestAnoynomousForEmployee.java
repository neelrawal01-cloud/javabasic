package com.rays.functionalinterface;

public class TestAnoynomousForEmployee {
	public static void main(String[] args) {

		Employee e = new Employee() {

			@Override
			public void salary() {
				System.out.println("this is salary method");
				int amt = 0;
				int currSalary = 1000;
				for (int i = 1; i <= 12; i++) {
					amt = amt + currSalary;
					System.out.println("salary:-" + amt);
				}
			}
		};
           e.salary();
	}
}
