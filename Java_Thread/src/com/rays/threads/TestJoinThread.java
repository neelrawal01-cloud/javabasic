package com.rays.threads;

public class TestJoinThread {
	public static void main(String[] args) {
		JoinThread t1 = new JoinThread("ram");
		JoinThread t2 = new JoinThread("sham");

		t1.start(); // here t1 starts first 
		try {
			t1.join(); // Other thread including main thread Wait for t1 to complete
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		t2.start(); //here t2 starts after t1 

	}
}
