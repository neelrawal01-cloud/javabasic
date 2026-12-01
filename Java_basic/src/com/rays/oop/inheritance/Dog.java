package com.rays.oop.inheritance;

public class Dog extends Animal {
	private String breed;

	public String getBreed() {
		return breed;

	}

	public void setBreed(String breed) {
		this.breed = breed;
	}

	public void bark() {
		System.out.println("barking");
	}

	@Override
	public void eat() {
		System.out.println("dog on fast");
	}
}
