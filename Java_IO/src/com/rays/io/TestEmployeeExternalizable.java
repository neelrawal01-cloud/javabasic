package com.rays.io;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestEmployeeExternalizable {
	public static void main(String[] args) throws Exception {
		Employee e = new Employee(1, 5000);
		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("E:\\IO\\employee.txt"));
		out.writeObject(e);
		out.close();
		System.out.println("object serialzed succes");
		System.out.println("---------");
		ObjectInputStream in = new ObjectInputStream(new FileInputStream("E:\\IO\\employee.txt"));
		System.out.println(in.readObject());
		in.close();

	}

}
