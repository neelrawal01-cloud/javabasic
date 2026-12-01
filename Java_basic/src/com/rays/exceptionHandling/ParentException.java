package com.rays.exceptionHandling;

public class ParentException {
	public static void main(String[] args) {
		String s = null;
		int a = 5;
		int b = 0;

		try {
			System.out.println(a % b);
			System.out.println(s.length());
		} catch (Exception e) {
			System.out.println(" catch (Exception e)= this is use to prevent multiple try and catch");
		}
	}
}
		