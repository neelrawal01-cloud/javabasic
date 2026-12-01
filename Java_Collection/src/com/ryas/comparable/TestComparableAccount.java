package com.ryas.comparable;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class TestComparableAccount {
	public static void main(String[] args) {

		ArrayList<Account> list = new ArrayList<Account>();

		list.add(new Account("ram", "123"));
		list.add(new Account("sam", "467"));

		list.forEach(System.out::println);
		System.out.println("---");
		Collections.sort(list);
		list.forEach(System.out::println);
	}
}
