package com.rays.oop.overloading;

public class TestSum {
	public static void main(String[] args) {
		Sum s = new Sum();
		System.out.println(s.sum(2, 5));
		System.out.println(s.sum(2, 5, 6));
		System.out.println(s.sum(12.5, 15.7));

	}
}
