package com.rays.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class MergeFiles {
public static void main(String[] args) throws Exception {
	BufferedReader file = new BufferedReader(new FileReader("E:\\IO\\Name.txt1.txt"));
	BufferedReader file1 = new BufferedReader(new FileReader("E:\\IO\\Name.txt0.txt"));
	BufferedReader file2 = new BufferedReader(new FileReader("E:\\IO\\Name.txt2.txt"));
	BufferedWriter file3 = new BufferedWriter(new FileWriter("E:\\IO\\Name.txt3.txt"));
	
	String line = file.readLine();
	String line1 = file1.readLine();
	String line2 = file2.readLine();
	
	while ( line != null && line2 != null && line1 != null ) {
		
		file3.write(line);
	    line = file.readLine();
		file3.write(line1);
		line1 = file1.readLine();
	    file3.write(line2);
		line2 = file2.readLine();
		
	}
	file.close();
	file1.close();
	file2.close();
	file3.close();
	System.out.println("success");
	
}
}
