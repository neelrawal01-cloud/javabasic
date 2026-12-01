package com.rays.oop.inheritance;

public class Animal {
	protected String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void eat() {
		System.out.println("eatting");

	}

	public void sleep() {
		System.out.println("Sleeping");
	}
}
