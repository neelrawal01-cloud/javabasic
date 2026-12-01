package com.rays.Collection;
import java.util.ArrayDeque;
import java.util.Queue;


public class TestQueue {
	public static void main(String[] args) {
		Queue qe = new ArrayDeque();

		for (char c = 'a'; c <= 'z'; c++) {
			qe.offer(c);
		}

		System.out.println("q: " + qe);
		System.out.println("this is first element: " + qe.peek());
		System.out.println("q: " + qe);
		System.out.println("first element to be remove: " + qe.poll());
		System.out.println("q: " + qe);

		while (!qe.isEmpty()) {
			System.out.println(qe.poll());
		}

		System.out.println("q: " + qe);
	}
}
