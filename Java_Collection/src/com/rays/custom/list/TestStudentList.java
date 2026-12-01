package com.rays.custom.list;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class TestStudentList {
	public static void main(String[] args) {

		List<Student> list = new ArrayList<Student>();
		list.add(new Student("ram", 1));
		list.add(new Student("mohan", 2));
		list.add(new Student("shyam", 4));
		list.add(new Student("sam", 5));

		Iterator<Student> it = list.iterator();
		while (it.hasNext()) {
			Student s = it.next();
			System.out.println(s.getName());
			System.out.println(s.getNumber());
		}

	}
}
