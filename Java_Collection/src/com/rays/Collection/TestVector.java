package com.rays.Collection;

import java.util.Vector;

public class TestVector {
	public static void main(String[] args) {
		Vector v = new Vector();

		v.addElement("Ram");
		v.addElement(35);
		System.out.println(v.elementAt(1));
		System.out.println(v.get(1));

	}
}
