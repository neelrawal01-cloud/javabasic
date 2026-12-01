package com.rays.oop.inheritance;

import java.time.LocalDate;

public class TestPerson {
	public static void main(String[] args) {
		Businessman b = new Businessman();
		b.setAddress("indore");
		b.setDob(LocalDate.of(2000, 12, 4));
		b.setIncome(500);
		b.setName("ram");
		System.out.println(b.getAddress());
		System.out.println(b.getIncome());
		System.out.println(b.getName());
		System.out.println(b.getDob());
		System.out.println("-----------------");
		Doctor d = new Doctor();
		d.setAddress("dewas");
		d.setDob(LocalDate.now());
		d.setName("Mona");
		d.setRegistrationNo("AP123");
		System.out.println(d.getAddress());
		System.out.println(d.getRegistrationNo());
		System.out.println(d.getName());
		System.out.println("-----------------");

		Student s = new Student();
		s.setAddress("bhopal");
		s.setDob(LocalDate.of(1900, 12, 2));
		s.setMarks(100);
		s.setName("Mohan");
		s.setRollNo("12");
		System.out.println(s.getAddress());
		System.out.println(s.getMarks());
		System.out.println(s.getName());
		System.out.println(s.getRollNo());
		System.out.println(s.getDob());

	}
}
