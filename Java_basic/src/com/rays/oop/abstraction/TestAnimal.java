package com.rays.oop.abstraction;

public class TestAnimal {
	public static void main(String[] args) {
		Dog d = new Dog();
		d.eat();

		Cat c = new Cat();
		c.eat();
		Lion l = new Lion();
		l.eat();

		Animal a = new Dog(); // here we have created that parent class is holding the reference of child
		a.eat(); // class means throgh it can access methods but only parents methods not child
					// methods

		Animal b = new Cat();
		b.eat();
		Animal v = new Lion();
		v.eat();

	}

}
