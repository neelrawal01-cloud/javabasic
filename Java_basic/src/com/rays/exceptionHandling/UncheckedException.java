package com.rays.exceptionHandling;

public class UncheckedException {
public static void main(String[] args) {
	try {
		 dad();
	 } catch(RuntimeException e) {
		 System.out.println("exp-" +e.getMessage());
	 } }
		
public static void dad()  {
			mom();
		}
		public static void mom() 
		{
			son();
		}
		public static void son() {
			throw new RuntimeException("I made mistake");
		}
		
			
}

