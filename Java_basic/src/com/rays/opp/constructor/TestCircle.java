package com.rays.opp.constructor;

public class TestCircle {
	public static void main(String[] args) {
		Circle c = new Circle(12, "blue", 15);
		System.out.println(c.getBorderwidth());
		System.out.println(c.getColor());
		System.out.println(c.getRadius());

	}
}
