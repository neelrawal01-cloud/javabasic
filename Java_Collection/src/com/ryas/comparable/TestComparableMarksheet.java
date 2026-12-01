package com.ryas.comparable;

import java.util.ArrayList;
import java.util.Collections;

public class TestComparableMarksheet {
	public static void main(String[] args) {

		ArrayList<Marksheet> list = new ArrayList<Marksheet>();
		list.add(new Marksheet("ram", "1", 35));
		list.add(new Marksheet("sammy", "3", 89));
		list.add(new Marksheet("ranny", "4", 37));
		list.add(new Marksheet("sam", "2", 67));

		list.forEach(System.out::println);

		System.out.println("--------------");

		Collections.sort(list); // use comparable interface
		list.forEach(System.out::println);

	}
}
