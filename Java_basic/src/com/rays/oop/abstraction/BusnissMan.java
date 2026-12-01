package com.rays.oop.abstraction;

public class BusnissMan implements SocialWorker,RichMan {

	
@Override
public void donation() {
	System.out.println("help others");
	
}
@Override
	public void earnMoney() {
		// TODO Auto-generated method stub
	System.out.println("get a job");	
	}
@Override
	public void party() {
		// TODO Auto-generated method stub
		System.out.println("then party");
	}
@Override
	public void helpToOthers() {
		// TODO Auto-generated method stub
System.out.println("then help others");		
	}
}
