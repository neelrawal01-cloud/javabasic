package com.rays.exceptionHandling;

public class FinallyBlock {
public static void main(String[] args) {
	String s = "hello";
	try {
		System.out.println(s.length());
	  System.out.println(s.charAt(5));
	
	} catch (IndexOutOfBoundsException e) {
		System.out.println("exp=" +e.getMessage());
	} finally {
		System.out.println("this alays excetus and used to prevent cache memory waste and close a file");
	}
 }  
}
