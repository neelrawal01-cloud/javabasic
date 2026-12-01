package com.rays.oop.overriding;

public class ICICIBank extends Bank {
	
	@Override
	public double interestRate() {
		// TODO Auto-generated method stub
		return 12.55;
	}

    @Override
    public String getName() {
    	// TODO Auto-generated method stub
    	return "ICICI Bank";
    }
}
