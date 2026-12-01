package com.rays.oop;

import java.time.LocalDate;

public class TestPerson {
	public static void main(String[] args) {
		Person p1 = new Person();
		p1.setaddress("indore");
		p1.setdob(LocalDate.of(2000, 12, 23));
		p1.setname("ram");

		System.out.println(p1.getaddress());
		System.out.println(p1.getname());
		System.out.println(p1.getdob());

	}
}
