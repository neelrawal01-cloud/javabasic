package com.rays.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestAccountComparator {
	public static void main(String[] args) {
		List<Account> list = new ArrayList<Account>();
		list.add(new Account(1, 245));
		list.add(new Account(2, 567));
		list.add(new Account(3, 890));
		list.forEach(System.out::println);
		System.out.println("-----");

		OrderofID byId = new OrderofID();
		OrderofPassword byP = new OrderofPassword();
		Collections.sort(list, byId);
		list.forEach(System.out::println);
		Collections.sort(list, byP);
		list.forEach(System.out::println);
	}
}
