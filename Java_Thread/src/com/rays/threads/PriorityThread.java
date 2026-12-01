package com.rays.threads;

public class PriorityThread extends Thread {

	// we can set pripority of thread as 1 or 5 or 10
	String name = null;

	public PriorityThread(String name) {
		// TODO Auto-generated constructor stub
		this.name = name;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 10; i++) {
			System.out.println(i + "=" + name);
		}
	}

}
