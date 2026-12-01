package com.rays.functionalinterface;

public class TestAnoymousForAccount {
	public static void main(String[] args) {

		Account a = new Account() {

			@Override
			public void details() {
				char name;
				int id = 0;

				for (char ch = 'a'; ch <= 'z'; ch++) {
					id++;
					name = ch;
					System.out.println(" name " + name + " id " + id);
				}
			}

		};
		a.details();
	}
}
