package com.rays.threads.syncronization;

public class Employee {
	private int salary = 0;

	public void setSalary(int salary) {
		try {
			Thread.sleep(200);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		this.salary = salary;
	}

	public int getSalary() {
		try {
			Thread.sleep(200);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		return salary;
	}

	public synchronized void widtraw(int salary, int balance) {

		int total = getSalary() + balance;
		setSalary(total);
		System.out.println(getSalary());
	}

}
