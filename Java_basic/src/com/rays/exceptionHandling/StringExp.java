package com.rays.exceptionHandling;

public class StringExp {
	public static void main(String[] args) {
		String s = "hello";
		try {
			System.out.println(s.length());
			System.out.println(s.charAt(6));
		} catch (NullPointerException e) {
			System.out.println("exp1=" + e.getMessage());
		} catch (IndexOutOfBoundsException e) {
			System.out.println("exp2=" + e.getMessage());
		}

	}
}
