package com.google.android.material.datepicker;

import android.content.res.Resources;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import j$.util.DesugarTimeZone;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f22070a = new AtomicReference();

    public static long a(long j2) {
        Calendar calendarF = f(null);
        calendarF.setTimeInMillis(j2);
        return b(calendarF).getTimeInMillis();
    }

    public static Calendar b(Calendar calendar) {
        Calendar calendarF = f(calendar);
        Calendar calendarF2 = f(null);
        calendarF2.set(calendarF.get(1), calendarF.get(2), calendarF.get(5));
        return calendarF2;
    }

    public static SimpleDateFormat c() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((SimpleDateFormat) DateFormat.getDateInstance(3, Locale.getDefault())).toLocalizedPattern().replaceAll("\\s+", ""), Locale.getDefault());
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    public static String d(Resources resources, SimpleDateFormat simpleDateFormat) {
        String localizedPattern = simpleDateFormat.toLocalizedPattern();
        return localizedPattern.replaceAll(PayUAnalyticsConstant.PA_CT_DATA_PARAM, resources.getString(com.google.android.material.j.mtrl_picker_text_input_day_abbr)).replaceAll("M", resources.getString(com.google.android.material.j.mtrl_picker_text_input_month_abbr)).replaceAll("y", resources.getString(com.google.android.material.j.mtrl_picker_text_input_year_abbr));
    }

    public static Calendar e() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        return calendar;
    }

    public static Calendar f(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }
}
