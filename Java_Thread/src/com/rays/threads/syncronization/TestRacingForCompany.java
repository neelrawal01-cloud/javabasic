package com.rays.threads.syncronization;

public class TestRacingForCompany {
public static void main(String[] args) {
	RacingForCompaany t1 = new RacingForCompaany("ram");
	RacingForCompaany t2 = new RacingForCompaany("sham");
	
	t1.start();
	t2.start();
}
}
