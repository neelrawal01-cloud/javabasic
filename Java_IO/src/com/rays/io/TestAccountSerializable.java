package com.rays.io;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestAccountSerializable {
	public static void main(String[] args) throws Exception {
		Account a = new Account(5000, 1245, 4474833);
		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("E:\\IO\\Account.txt"));

		out.writeObject(a);
		out.close();
		System.out.println("object serialzation sccues");
		System.out.println("-----");
		ObjectInputStream in = new ObjectInputStream(new FileInputStream("E:\\IO\\Account.txt"));
		System.out.println(in.readObject());

		in.close();

	}
}
