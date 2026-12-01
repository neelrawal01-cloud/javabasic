package com.ryas.comparable;

public class Employee implements Comparable<Employee> {
	private String name;
	private int id;

	public Employee(int id, String name) {
		this.id = id;
		this.name = name;
	}

	@Override
	public int compareTo(Employee o) { // in this method only one attribute can return at a time
		// return this.id - o.id; // assending order
		// return o.id - this.id; // descending order
		return o.name.compareTo(this.name); //

	}

	public String toString() {
		return " id " + id + " name " + name;
	}

}
