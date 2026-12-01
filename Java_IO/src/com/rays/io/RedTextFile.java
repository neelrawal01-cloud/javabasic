package com.rays.io;

import java.io.FileReader;

public class RedTextFile {
	public static void main(String[] args) throws Exception {
		FileReader file = new FileReader("E:\\IO\\Hello.txt");
		int i = file.read();
		while (i != -1) {
			System.out.print((char) i);
		//	System.out.println((char) i+ "=" +i);  for Ascii value also
			i = file.read();
		}
       file.close();
	}
}
