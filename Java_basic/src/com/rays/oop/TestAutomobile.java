package com.rays.oop;

public class TestAutomobile {
	public static void main(String[] args) {
		Automoile a = new Automoile();
		a.setcolor("blue");
		a.setgear(4);
		a.setmake("engine");
		a.setspeed(100);

		System.out.println(a.getcolor());
		System.out.println(a.getgear());
		System.out.println(a.getspeed());
		System.out.println(a.getmake());
		for (int i = 0; i < a.getspeed(); i++) {
			a.Break(10);
			System.out.println(a.getspeed());
		}
		
		a.Acclerator(400);
		System.out.println(a.getspeed());
		for (int i = 0; i <= a.getgear(); i++) {
			a.ChangeGear(1);
			System.out.println(a.getgear());
		}
	}
}
