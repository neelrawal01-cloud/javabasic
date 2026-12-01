package com.rays.threads.syncronization;

public class Company {
	private String name;

	public void setName(String name) {
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		this.name = name;
	}

	public String getName() {
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		return name;
	}

	public synchronized void details(String name) {
		setName(name);
		System.out.println(getName());
	}

}
