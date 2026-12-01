package com.rays.oop.abstraction;

public class TestShape {
	public static void main(String[] args) {
		Rectangle r = new Rectangle();
		r.setB(5);
		r.setL(2);
		r.area();

		Triangle t = new Triangle();
		t.setBase(5);
		t.setH(12);
		t.area();

		Circle c = new Circle();
		c.setR(3);
		c.area();

	}

}
