package com.rays.Collection;
import java.util.SortedMap;
import java.util.TreeMap;

public class TestSortedMap {
public static void main(String[] args) {
	

	SortedMap m = new TreeMap();
	
	m.put('a',35);
	m.put('b',33);
	m.put('c',55);
	m.put('d',66);
	m.put('e',67);
 
	System.out.println(m);
   
}}