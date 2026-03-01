package com.vn.vipassana.util;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;

public class DateUtils {
    private DateUtils() {

    }
    public static Date localDateToDate(LocalDate localDate, int hours) {
        var localDateTime = LocalDateTime.of(localDate, LocalTime.of(hours, 0));
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    public static Date localDateToDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay()
                .atZone(ZoneId.systemDefault())
                .toInstant());
    }

    public static String toString(Date date, String s) {
        if (date == null || s == null) {
            return null;
        }
        SimpleDateFormat format = new SimpleDateFormat(s);
        return format.format(date);
    }
}
