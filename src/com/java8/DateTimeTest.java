package com.java8;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class DateTimeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalDate localDate=LocalDate.now();
		System.out.println(localDate);
		LocalTime localTime=LocalTime.now();
		System.out.println(localTime.format(DateTimeFormatter.ISO_LOCAL_TIME));
		Date date=new Date(18, 03, 2019);
        System.out.println(date);
        LocalTime asiaKuwaitZone=LocalTime.now(ZoneId.of("Asia/Kuwait"));
        System.out.println(asiaKuwaitZone);
	}
	

}
