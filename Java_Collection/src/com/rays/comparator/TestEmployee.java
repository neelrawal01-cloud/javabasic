package com.rays.comparator;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class TestEmployee {
	public static void main(String[] args) {
		List<Employee> list = new ArrayList<Employee>();
		list.add(new Employee(1, "ram", 50000, "tcs"));
		list.add(new Employee(5, "sam", 60000, "google"));
		list.add(new Employee(4, "manny", 40000, "bsnl"));
		list.forEach(System.out::println);

		System.out.println("---");
		OrderById byId = new OrderById();
		OrderByName byname = new OrderByName();

		Collections.sort(list, byname);
		list.forEach(System.out::println);
		System.out.println("---");

		Collections.sort(list, byId);
		list.forEach(System.out::println);

	}
}
