package com.rays.io;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ReadandWriteBinaryFile {
public static void main(String[] args) throws Exception {
	 
	String source = "E:\\IO\\New folder\\image.jpg";
	String target = "E:\\IO\\photots\\image.jpg";
	
	FileInputStream in = new FileInputStream(source);
	FileOutputStream out = new FileOutputStream(target);
	
	int i = in.read();
	
	while(i != -1) {
		System.out.println(i);
		out.write(i);
	    i = in.read();
	    
	
	}
     in.close();
     out.close();
     System.out.println("succes");
      }
}
