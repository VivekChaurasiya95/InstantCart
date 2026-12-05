package org.xbill.DNS;

import j$.util.DesugarTimeZone;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes8.dex */
abstract class FormattedTime {
    private static NumberFormat w2;
    private static NumberFormat w4;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        w2 = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(2);
        DecimalFormat decimalFormat2 = new DecimalFormat();
        w4 = decimalFormat2;
        decimalFormat2.setMinimumIntegerDigits(4);
        w4.setGroupingUsed(false);
    }

    public static String format(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(DesugarTimeZone.getTimeZone("UTC"));
        StringBuffer stringBuffer = new StringBuffer();
        gregorianCalendar.setTime(date);
        stringBuffer.append(w4.format(gregorianCalendar.get(1)));
        stringBuffer.append(w2.format(gregorianCalendar.get(2) + 1));
        stringBuffer.append(w2.format(gregorianCalendar.get(5)));
        stringBuffer.append(w2.format(gregorianCalendar.get(11)));
        stringBuffer.append(w2.format(gregorianCalendar.get(12)));
        stringBuffer.append(w2.format(gregorianCalendar.get(13)));
        return stringBuffer.toString();
    }
}
