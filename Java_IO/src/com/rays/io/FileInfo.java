package com.rays.io;

import java.io.File;
import java.util.Date;

public class FileInfo {
	public static void main(String[] args) {
		// create object of E:\IO\Hello.txt file
		File f = new File("E:\\IO\\Hello.txt");

		if (f.exists()) {
			System.out.println("Name: " + f.getName()); // name of file
			System.out.println("Path: " + f.getAbsolutePath());
			System.out.println("Access permission");
			System.out.println("Writable: " + f.canWrite());
			System.out.println("Readable: " + f.canRead());
			System.out.println("Is File: " + f.isFile());
			System.out.println("is dir: " + f.isDirectory());

			Date d = new Date(f.lastModified());
			System.out.println("Date Modifeid: " + d);

			Long length = f.length();
			System.out.println("Length: " + length + "bytes");

		} else {
			System.out.println("file not exist");
		}

	}
}
