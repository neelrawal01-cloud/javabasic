package com.rays.oop;

public class Automoile {
	private String color;
	private int speed;
	private int gear;
	private String make;

	public String getcolor() {
		return color;
	}

	public void setcolor(String color) {
		this.color = color;
	}

	public int getspeed() {
		return speed;
	}

	public void setspeed(int speed) {
		this.speed = speed;
	}

	public int getgear() {
		return gear;

	}

	public void setgear(int gear) {
		this.gear = gear;
	}

	public String getmake() {
		return make;
	}

	public void setmake(String make) {
		this.make = make;
	}

	public void Break(int debreak) {
		if (speed >= 50) {
			speed = speed - debreak;
                 
		} else {
			System.out.println("not high speed");
		}
	}

	public void Acclerator(int acc) {
		if (speed < 100) {
			speed = speed + acc;
		} else {
			System.out.println("not less speed");
		}

	}

	public void ChangeGear(int geartochange) {
		if (speed > 400) {
		gear = gear -geartochange ;
		} else if (speed < 200 || speed > 50) {
		gear = gear + geartochange;
		} else {
			System.out.println("enough speed");
		}
	}

}
