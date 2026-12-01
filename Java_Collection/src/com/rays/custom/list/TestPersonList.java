package com.rays.custom.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestPersonList {

	public static void main(String[] args) {

		List<Person> list = new ArrayList<Person>();

		list.add(new Person("Ram", "Indore"));
		list.add(new Person("Shyam", "Bhopal"));
		list.add(new Person("Neel", "Indore"));
		list.add(new Person("Pranjal", "Indore"));
		list.add(new Person("Pawan", "Ujjain"));
		list.add(new Person("Mohan", "Gwaliar"));

		Iterator<Person> it = list.iterator();

		while (it.hasNext()) {
			Person p = it.next();
			System.out.println(p.getName());
			System.out.println(p.getAddress());
			System.out.println("-----------");
		}

	}

}
