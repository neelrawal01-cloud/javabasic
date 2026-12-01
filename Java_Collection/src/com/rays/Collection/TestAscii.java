package com.rays.Collection;

public class TestAscii {
public static void main(String[] args) {
	for(char c = 'A'; c<='Z';c++) {
		System.out.println(c + " = " + (int)c); // type cast character into integer
	}
}
}
