package com.rays.threads;

public class TestPriorityThread {
	public static void main(String[] args) {

		PriorityThread t1 = new PriorityThread("ram");
		PriorityThread t2 = new PriorityThread("sham");
		t1.setPriority(Thread.MAX_PRIORITY);
		t2.setPriority(Thread.MIN_PRIORITY);
		t1.start();
		t2.start();

	}
}
