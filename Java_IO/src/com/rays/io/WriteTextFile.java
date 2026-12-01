package com.rays.io;
import java.io.FileWriter;
public class WriteTextFile {
public static void main(String[] args) throws Exception {
	FileWriter file = new FileWriter("E:\\IO\\Hello.txt",true);
	file.write("\nhello rays");
	System.out.println("file write succes");
   file.close();
}
}
