package com.rays.threads.syncronization;

public class RacingForEmployee extends Thread {

	int salary = 0;
	
	public static Employee employee = new Employee();
	
	public RacingForEmployee() {
		this.salary=salary;
	}
	@Override
	public void run() {
		for(int i=1;i<=10;i++) {
			employee.widtraw(salary, 100);
		}
	}
	
}
