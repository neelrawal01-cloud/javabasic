package com.rays.oop.overriding;

public class TestShape {
	public static void main(String[] args) {
		Shape s = new Shape();
		s.area();
		Rectangle r = new Rectangle();
		r.setBase(3);
		r.setLength(6);
		r.area();
		Circle c = new Circle();
		c.setRadius(5);
		c.area();
		Triangle t = new Triangle();
		t.setBase(3);
		t.setHeight(5);
		t.area();
	}
}
