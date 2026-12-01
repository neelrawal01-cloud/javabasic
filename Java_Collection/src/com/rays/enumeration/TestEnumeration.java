package com.rays.enumeration;

import java.util.Vector;
import java.util.Enumeration;

public class TestEnumeration {
	public static void main(String[] args) {
		Vector v = new Vector();

		v.add("orange");
		v.add("banana");
		v.add("apple");
		v.add("watermelon");

		Enumeration e = v.elements();
		v.add("grapes"); // fail fast it does not exception
		while (e.hasMoreElements()) {
			Object o = e.nextElement();
			System.out.println(o);
		}
		System.out.println(v);
	}
}
