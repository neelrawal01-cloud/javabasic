package com.rays.functionalinterface;

public class TestAnoynomusFunction {
	public static void main(String[] args) {

		HelloFunctionalInterface i1 = new HelloFunctionalInterface() {
			@Override
			public void deposite(int a,int b,int c) {
				System.out.println("this is deposite method");
			     c = a*b;
			     System.out.println(c);
			}
		    
		
		};
		 i1.deposite(5, 7, 8);
	}
}
