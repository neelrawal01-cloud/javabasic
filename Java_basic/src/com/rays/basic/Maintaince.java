package com.rays.basic;

import java.util.Calendar;
import java.util.Date;

public class Maintaince {
	public static void main(String[] args) {

		Calendar cal = Calendar.getInstance(); // gets a calender instance inilized with current time zone, , time and
												// date ex if today is 1/10/26 then cal starts with cal starts with same
												// date
		for (int i = 1; i <= 12; i++) {

			cal.add(Calendar.MONTH, 2); // modifies the existing calender the cledner.date,30 tells calendar to move
										// excatly 30 in each iteration

			Date neww = cal.getTime();

			System.out.println(neww);

		}

	}
}
