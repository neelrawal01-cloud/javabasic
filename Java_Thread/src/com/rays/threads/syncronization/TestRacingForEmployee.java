package com.rays.threads.syncronization;

public class TestRacingForEmployee {

public static void main(String[] args) {
	RacingForEmployee t1 = new RacingForEmployee();
	RacingForEmployee t2 = new RacingForEmployee();
 
  t1.start();
  t2.start();
}
	
	
}
