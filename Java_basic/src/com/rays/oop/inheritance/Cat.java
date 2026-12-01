package com.rays.oop.inheritance;

public class Cat extends Animal {
	private int age;

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
		;
	}

	public void dance() {
		System.out.println("dancing");
	}

}
