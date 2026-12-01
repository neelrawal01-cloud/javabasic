package com.rays.Collection;
import java.util.PriorityQueue;


import java.util.Queue;
public class TestPriorityQueue {
public static void main(String[] args) 
 {
	Queue q = new PriorityQueue();
	try {
	q.add("Ram");
	q.add(5);
	} catch(Exception e) {
		System.out.println(q);
	}
	
}
}
