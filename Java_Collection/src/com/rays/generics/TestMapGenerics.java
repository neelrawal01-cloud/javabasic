package com.rays.generics;

import java.util.HashMap;
import java.util.Map;

public class TestMapGenerics {
	
	public static void main(String[] args) {
		
		Map<Integer, String> m = new HashMap<Integer, String>();
		
		m.put(1, "one");
//		m.put("two", 2); // Compilation error
		
	}

}
