package com.student.websitetracker;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class Utilities {
    public static String convertToTimezone(String isoDate) {
        SimpleDateFormat isoDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        isoDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));

        Date date;
        try {
            date = isoDateFormat.parse(isoDate);
        } catch (ParseException e) {
            e.printStackTrace();
            return "Invalid ISO date";
        }

        SimpleDateFormat asiaKolkataDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        asiaKolkataDateFormat.setTimeZone(TimeZone.getDefault());

        return asiaKolkataDateFormat.format(date);
    }
}
