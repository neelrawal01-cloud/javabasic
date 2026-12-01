package com.rays.io;
import java.io.BufferedReader;
import java.io.FileReader;
public class ChkecEmail {
public static void main(String[] args) throws Exception {
	 
	BufferedReader file = new BufferedReader(new FileReader("E:\\IO\\email.txt"));
	 
	 String line =file.readLine();
	 while (line != null) {
		 if (line.endsWith("@gmail.com")) {
			 System.out.println(line);
			 line = file.readLine();
			 
		 }
	 }
      file.close();

}
}
