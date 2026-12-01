package com.ryas.comparable;

public class Marksheet implements Comparable<Marksheet> {
	private String name;
	private String rollno;
	private int phy;

	public Marksheet(String name, String rollno, int phy) {
		this.name = name;
		this.rollno = rollno;
		this.phy = phy;
	}

	@Override
	public int compareTo(Marksheet o) {
//		return o.phy - this.phy;
		return this.rollno.compareTo(o.rollno);
	}

	public String toString() {
		return "rollno: " + rollno + " name: " + name + " phy: " + phy;
	}
}
