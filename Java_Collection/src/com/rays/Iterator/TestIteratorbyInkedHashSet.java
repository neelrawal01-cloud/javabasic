package com.rays.Iterator;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class TestIteratorbyInkedHashSet {
	public static void main(String[] args) {
		LinkedHashSet s = new LinkedHashSet(); // LinkedHashSet puts elements in the same as they are inserted unlike
												// hashSet which disturb the order
		s.add("zero");
		s.add("two");
		s.add("four");
		System.out.println("---");

		Iterator it = s.iterator();
		while (it.hasNext()) {
			String str = (String) it.next();
			System.out.println(str);
		}

	}
}
