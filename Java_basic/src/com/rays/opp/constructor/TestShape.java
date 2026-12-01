package com.rays.opp.constructor;

public class TestShape {
	public static void main(String[] args) {
		Shape s = new Shape("blue", 25);
		System.out.println(s.getBorderwidth());
		System.out.println(s.getColor());
	}
}
