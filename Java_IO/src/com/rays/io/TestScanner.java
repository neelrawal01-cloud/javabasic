package com.rays.io;

import java.util.Scanner;

public class TestScanner {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int intvalue;
		System.out.println("Enter integer: ");
		intvalue = sc.nextInt();
		System.out.println("Entered interger: " + intvalue);
		System.out.println("enter double value: ");
		double doubleValue = sc.nextDouble();
		System.out.println(doubleValue);

		sc.nextLine();
		System.out.println("Please Enter any String (full line)....");
		String lineValue = sc.nextLine();
		System.out.println(lineValue);
		System.out.println("Please Enter any Single Word....");
		String WordValue = sc.next();
		sc.close();
	}
}
