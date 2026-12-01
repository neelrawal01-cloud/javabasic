package com.rays.Collection;

import java.util.Stack;

public class TestStack {
	public static void main(String[] args) {
		Stack s = new Stack();

		for (char c = 'a'; c <= 'z'; c++) {
			s.push(c);
		}

		System.out.println(s);
		System.out.println(s.peek());
		for (char c = 'a'; c <= 'z'; c++) {
			System.out.println(s.pop());
		}

	}
}
