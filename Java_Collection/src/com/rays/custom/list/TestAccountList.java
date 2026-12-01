package com.rays.custom.list;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class TestAccountList {
	public static void main(String[] args) {

		List<Account> list = new ArrayList<Account>();

		list.add(new Account(1, 123));
		list.add(new Account(2, 5798));
		list.add(new Account(3, 5687));

		Iterator<Account> it = list.iterator();
		while (it.hasNext()) {
			Account a = it.next();
			System.out.println(a.getAccono());
			System.out.println(a.getPassword());

		}

	}
}
