package com.rays.stream;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;

public class TestStresm {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();

		list.add("Tarun");
		list.add("Raman");
		list.add("Bahubali");
		list.add("Karan");
		list.add("Karan");

		list.forEach(System.out::println);
		System.out.println("--------");
		list.stream().sorted().forEach(System.out::println);
		System.out.println("--------------");
		list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		System.out.println("------");
		list.stream().sorted().distinct().forEach(System.out::println);
		System.out.println("-----map method------");
		list.stream().map(e -> e.toLowerCase()).distinct().forEach(System.out::println);
		System.out.println("-----------------");
		list.stream().map(e -> e.toUpperCase()).forEach(System.out::println);
		System.out.println("----");
		list.stream().filter(e -> e.startsWith("K")).distinct().forEach(System.out::println);

	}
}
