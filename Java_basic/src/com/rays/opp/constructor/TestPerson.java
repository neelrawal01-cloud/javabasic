package com.rays.opp.constructor;

public class TestPerson {

	public static void main(String[] args) {

		Person p = new Person("4444445252222", "saving", 5220.0);

		System.out.println(p.getAccNumber());
		System.out.println(p.getAccType());
		System.out.println(p.getBalance());

	}

}
