package com.rays.oop.inheritance;

public class TestShape {
	public static void main(String[] args) {

		Rectangle r = new Rectangle();
		r.setColor("red");
		r.setLength(3);
		r.setWidth(5);
		r.setBorderwidth(5);
		r.area();
		System.out.println(r.getBorderwidth());
		System.out.println(r.getColor());
		System.out.println(r.getLength());
		System.out.println(r.getWidth());

		System.out.println("-----------------");

		Circle c = new Circle();
		c.setBorderwidth(3);
		c.setColor("yellow");
		c.setRadius(4);
		c.area();
		System.out.println(c.getBorderwidth());
		System.out.println(c.getColor());
		System.out.println(c.getRadius());

		System.out.println("-----------------");

		Triangle t = new Triangle();
		t.setBase(5);
		t.setBorderwidth(4);
		t.setColor("grren");
		t.setHeight(7);
		t.area();
		System.out.println(t.getBase());
		System.out.println(t.getBorderwidth());
		System.out.println(t.getColor());
		System.out.println(t.getHeight());
	}

}
