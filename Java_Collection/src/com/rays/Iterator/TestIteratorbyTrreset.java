package com.rays.Iterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.Iterator;
public class TestIteratorbyTrreset {
public static void main(String[] args) {
	TreeSet s = new TreeSet(); // it similar to hashset except that it sorts elements in asending order
	s.add(1);
	s.add(3);
	s.add(2);
	s.add(4);
	System.out.println(s);
	System.out.println("---");

	Iterator it = s.iterator();
	while(it.hasNext()) {
		int i = (int) it.next();
		System.out.println(i);
	}

}
}
