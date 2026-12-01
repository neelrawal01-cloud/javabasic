package com.rays.Collection;
import java.util.Set;
import java.util.HashSet;
public class TestHashSet {
public static void main(String[] args) {
	Set s = new HashSet();

	s.add(null);
	s.add("ram");
	s.add("Spider");
	s.add(true);
	s.add(3.55);
	
	System.out.println(s);
	
	
	
}
}
