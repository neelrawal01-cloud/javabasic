package com.ryas.comparable;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class TestComparableEmployee {
	public static void main(String[] args) {
		ArrayList<Employee> list = new ArrayList<Employee>();
		list.add(new Employee(1, "ram"));
		list.add(new Employee(5, "sam"));
		list.add(new Employee(3, "manny"));

		list.forEach(System.out::println);
		System.out.println("-----");
		Collections.sort(list);
		list.forEach(System.out::println);

	}
}
