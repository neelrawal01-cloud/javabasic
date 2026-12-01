package com.rays.oop;
import java.time.LocalDate;
public class Person {
	
private	String name;
private	String address;
private	LocalDate dob;
	
	public String getname() {
		return name;
	}
 public void setname(String name) {
	 this.name=name;
 }
 public String getaddress() {
	 return address;
 }
public void setaddress(String address) {
	this.address=address;
}
public LocalDate getdob() {
	return dob;
}
public void setdob(LocalDate dob) {
	this.dob = dob;
 }
}

