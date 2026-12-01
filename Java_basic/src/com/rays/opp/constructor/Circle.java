package com.rays.opp.constructor;

public class Circle extends Shape {
	private int radius;

	public int getRadius() {
		return radius;
	}

	public Circle(int radius, String color, int borderwidth) {
		super(color, borderwidth);
		this.radius = radius;

	}
}
