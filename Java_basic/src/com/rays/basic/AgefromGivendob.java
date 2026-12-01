package com.rays.basic;
//import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
 //import java.text.SimpleDateFormat;
public class AgefromGivendob {
	
	public static void main(String[] args)  {
		Date d = new Date();
		//System.out.println(c);
		String dob = " 01/02/2009";	
		
		  SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");
		 String s = sdf.format(d);
		 
		 System.out.println(s);
		 System.out.println(dob);	
		
	
	}
	
	
	
}
