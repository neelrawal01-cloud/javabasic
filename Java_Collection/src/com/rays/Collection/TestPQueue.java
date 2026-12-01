package com.rays.Collection;
import java.util.Queue;
import java.util.PriorityQueue;
public class TestPQueue {
public static void main(String[] args) {
	Queue q = new PriorityQueue();
	q.add(5);
	q.add(6);
	q.add("Ram");
	System.out.println(q);
}
}
