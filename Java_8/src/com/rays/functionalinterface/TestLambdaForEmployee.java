package com.rays.functionalinterface;

public class TestLambdaForEmployee {
	public static void main(String[] args) {

		Employee e1 = () -> {

			System.out.println("this is salary method");
			int amt = 1000;
			int balance = 0;
			for (int i = 1; i <= 12; i++) {

				balance = balance + amt;
				System.out.println("salary:- " + balance);

			}

		};
		e1.salary();
	}

}
