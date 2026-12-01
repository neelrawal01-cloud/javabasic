package com.rays.oop.polymorphism;

public class TestPolymorphismByArray {

	public static void main(String[] args) {

		Shape[] shapes = new Shape[3];

		shapes[0] = new Circle();
		shapes[1] = new Rectangle();
		shapes[2] = new Triangle();

		// parent can't call child method so we cast parent object to it's child class
		// object
		Circle c = (Circle) shapes[0];
		c.setRadius(5);

		Rectangle r = (Rectangle) shapes[1];
		r.setLenght(7);
		r.setWidth(10);

		Triangle t = (Triangle) shapes[2];
		t.setBase(7);
		t.setHight(6);
		
		getArea(shapes);

	}

	public static void getArea(Shape[] shapes) {
		for (Shape s : shapes) {
			s.area();
			System.out.println("---------");
		}

	}

}
