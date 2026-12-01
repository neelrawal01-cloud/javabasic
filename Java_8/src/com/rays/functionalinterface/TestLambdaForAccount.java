package com.rays.functionalinterface;

public class TestLambdaForAccount {
	public static void main(String[] args) {
		Account a1 = () -> {
			System.out.println("this is details method");
			char name;
			int id = 0;

			for (char ch = 'a'; ch <= 'z'; ch++) {
				id++;
				name = ch;
				System.out.println(" name " + name + " id " + id);
			}

		};
		a1.details();
	}
}
