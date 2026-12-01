package com.rays.Collection;

import java.util.ArrayList;
import java.util.List;

public class TestArrayList {
	public static void main(String[] args) {
		ArrayList list = new ArrayList();

		list.add("Ram");
		list.add(5);
		list.add("Ram");
		list.add(true);
		list.add(true);
		list.add(6);

		System.out.println(list.subList(1, 3));
		System.out.println(list.get(2));
		System.out.println(list);
		System.out.println("-------");

		for (int i = 0; i < list.size(); i++) {
			if (list.get(i).equals("Ram")) {

				System.out.println(i);
			}

		}
		list.remove(2);
		System.out.println(list);
		System.out.println(list.indexOf(5));
		System.out.println(list.lastIndexOf(true));
        
	}
}
