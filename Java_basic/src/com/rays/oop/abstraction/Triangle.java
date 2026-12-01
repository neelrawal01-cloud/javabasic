package com.rays.oop.abstraction;

public class Triangle extends Shape {
 private int h;
private int base;
public int getH() {
	return h;
}
public void setH(int h) {
	this.h = h;
}
public int getBase() {
	return base;
}
public void setBase(int base) {
	this.base = base;
}
@Override
	public void area() {
		// TODO Auto-generated method stub
		System.out.println((base*h)/2);
	}
}
