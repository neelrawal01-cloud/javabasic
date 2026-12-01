package com.rays.functionalinterface;

public class TestLmbdaExpression {
	public static void main(String[] args) {
		HelloFunctionalInterface n1 = (a, b, c) -> {
			System.out.println("this is deposite method");
			c = a * b;
			System.out.println(c);

			// we create lambda and anoynomoys because we want to create instance of the
			// interface and so we dont want have to create the concreate class for it and
			// make code shorter
		};
		n1.deposite(5, 3, 2);
	}
}
