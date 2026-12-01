package com.rays.oop.inheritance;

public class TestVehicle {
	public static void main(String[] args) {
		Car c = new Car();
		c.drive();
		c.start();
		ElectricCar e = new ElectricCar();
		e.Charge();
		e.drive();
		e.start();

	}

}
