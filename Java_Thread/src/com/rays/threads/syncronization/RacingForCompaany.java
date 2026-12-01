package com.rays.threads.syncronization;

public class RacingForCompaany extends Thread {

	String name = null;

	public static Company company = new Company();

	public RacingForCompaany(String name) {
		this.name = name;
	}

	@Override
	public void run() {

		for (int i = 1; i <= 5; i++) {
			company.details(name);
		}
	}

}
