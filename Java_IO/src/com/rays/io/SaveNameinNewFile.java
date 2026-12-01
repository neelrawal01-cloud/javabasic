package com.rays.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;

public class SaveNameinNewFile {
	public static void main(String[] args) throws Exception {
		BufferedReader file = new BufferedReader(new FileReader("E:\\IO\\Name.txt"));
		BufferedWriter file1 = new BufferedWriter(new FileWriter("E:\\IO\\email.txt"));
		BufferedWriter file2 = new BufferedWriter(new FileWriter("E:\\IO\\Hello.txt"));
		BufferedWriter file3 = new BufferedWriter(new FileWriter("E:\\IO\\Name2.txt"));
		String line = file.readLine();
		while (line != null) {
			// line.split("E:\\\\IO\\\\Name.txt");
			System.out.println(line);
           
			file1.write(line);

			line = file.readLine();
			file2.write(line);
			line = file.readLine();
			file3.write(line);
			line = file.readLine();
		}
		file.close();
		file1.close();
		file2.close();
		file3.close();
	}
}
