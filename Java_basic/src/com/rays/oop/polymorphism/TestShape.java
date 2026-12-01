package com.rays.oop.polymorphism;

public class TestShape {

	public static void main(String[] args) {

		Circle c = new Circle();

		c.setRadius(2);
		c.area();

		System.out.println("-----------");

		Rectangle r = new Rectangle();

		r.setLenght(5);
		r.setWidth(12);
		r.area();

		System.out.println("-----------");

		Triangle t = new Triangle();

		t.setBase(5);
		t.setHight(4);
		t.area();

	}

}
