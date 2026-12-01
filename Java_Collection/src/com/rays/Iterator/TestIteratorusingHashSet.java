package com.rays.Iterator;

import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;

public class TestIteratorusingHashSet {
	public static void main(String[] args) {
		HashSet s = new HashSet(); // in hashSet it does not allow duplicate elements and can have only one null
									// value and does not maintain any order while iterating elements from it
		s.add("one");
		s.add("two");  
		s.add("four");
		s.add("three");
		Iterator it = s.iterator();
		while (it.hasNext()) {
			Object str = it.next(); // direct way
			// String str = (String) it.next(); // type casting into string second way
			System.out.println(str); // elements iterate are fail fast
		}
	}
}
