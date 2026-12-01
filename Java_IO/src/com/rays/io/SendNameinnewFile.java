package com.rays.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.File;

public class SendNameinnewFile {
	public static void main(String[] args) throws Exception {

		File file = new File("E:\\IO\\Name.txt");
		BufferedReader filetocount = new BufferedReader(new FileReader(file));

		int count = 0;
		String s = filetocount.readLine();
		while (s != null) {
			count++;
			s = filetocount.readLine();
		}

		System.out.println("Total Lines in the file: " + count);

		BufferedReader br = new BufferedReader(new FileReader(file));
        for(int i =0;i<count;i++) { 
		String line = br.readLine();
		System.out.println("create file " + i+ " for line: " + line);
        BufferedWriter bw = new BufferedWriter(new FileWriter("E:\\IO\\Name.txt" + i + ".txt"));
        bw.write(line);
        bw.close();
        }

	    br.close();
	    filetocount.close();
	    System.out.println("File split into " + count + " parts.");
	}
}