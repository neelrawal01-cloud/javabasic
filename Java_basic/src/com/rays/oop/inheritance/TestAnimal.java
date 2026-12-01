package com.rays.oop.inheritance;

public class TestAnimal {
	public static void main(String[] args) {
		Dog d = new Dog();
		d.setBreed("local");
		d.setName("rick");

		System.out.println(d.getBreed());
		System.out.println(d.getName());
		d.bark();
		d.eat();
		System.out.println("-------");
		Cat c = new Cat();
		c.setAge(10);
		c.setName("mick");
		System.out.println(c.getAge());
		System.out.println(c.getName());
		c.dance();

	}
}
