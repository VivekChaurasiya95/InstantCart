package in.swiggy.android.tejas.utils;

import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    public static final String MONTH_DATE_FORMAT = "MMM dd";
    private static final String TAG = "d";
    public static final String TIME_ZONE_ASIA_KOLKATA = "Asia/Kolkata";
    public static final String TWELVE_HOUR_MINUTE_FORMAT = "hh:mm a";
    public static final String yyyy_MM_dd_HH_mm_ss_SSSS_FORMAT = "yyyy-MM-dd HH:mm:ss.SSSS";
    private static final String UTC_ID = "UTC";
    private static final TimeZone TIMEZONE_Z = DesugarTimeZone.getTimeZone(UTC_ID);

    public static String a(String str, Long l2) {
        try {
            Date date = new Date(l2.longValue());
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone(TIME_ZONE_ASIA_KOLKATA));
            return simpleDateFormat.format(date);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String b(Long l2) {
        String strValueOf;
        String strValueOf2;
        try {
            String[] strArr = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
            Date date = new Date(l2.longValue() * 1000);
            new SimpleDateFormat("dd/MM/yyyy HH:MM:ss").setTimeZone(DesugarTimeZone.getTimeZone(TIME_ZONE_ASIA_KOLKATA));
            int month = date.getMonth();
            int date2 = date.getDate();
            int hours = date.getHours();
            int minutes = date.getMinutes();
            if (hours >= 13) {
                int i2 = hours - 12;
                if (i2 < 10) {
                    strValueOf = "" + String.valueOf(i2);
                } else {
                    strValueOf = String.valueOf(i2);
                }
            } else if (hours < 10) {
                strValueOf = "" + String.valueOf(hours);
            } else {
                strValueOf = String.valueOf(hours);
            }
            if (minutes < 10) {
                strValueOf2 = "0" + String.valueOf(minutes);
            } else {
                strValueOf2 = String.valueOf(minutes);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strValueOf);
            sb.append(":");
            sb.append(strValueOf2);
            sb.append(hours < 12 ? " AM" : " PM");
            return strArr[month] + " " + date2 + ", " + sb.toString();
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return "";
        }
    }
}
