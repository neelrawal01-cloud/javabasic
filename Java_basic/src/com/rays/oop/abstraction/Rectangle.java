package com.rays.oop.abstraction;

public class Rectangle extends Shape {
private int l;
private int b;
public int getL() {
	return l;
}
public void setL(int l) {
	this.l = l;
}
public int getB() {
	return b;
}
public void setB(int b) {
	this.b = b;
}
@Override
	public void area() {
		System.out.println(l*b);
		
	}
}
