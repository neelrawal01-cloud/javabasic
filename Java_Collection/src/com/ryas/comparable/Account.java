package com.ryas.comparable;

public class Account implements Comparable<Account> {
	String name;
	String password;

	public Account(String name, String password) {
		// TODO Auto-generated constructor stub
		this.name = name;
		this.password = password;
	}

	@Override
	public int compareTo(Account o) {

		return o.name.compareTo(this.name);
	}

	public String toString() {
		return name + " " + password;
	}

}
