package com.crm.java.Listeners;

import java.time.LocalDateTime;

public class GenerateDateAndTime {
	public static String dateAndTime(String name)
	{
		String date=LocalDateTime.now().toString().replace(":", "-");
		String data=name+date;
		return data;
	}

}
