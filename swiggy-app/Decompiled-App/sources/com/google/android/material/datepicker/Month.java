package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new r(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f22058a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f22062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f22063g;

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = b0.b(calendar);
        this.f22058a = calendarB;
        this.b = calendarB.get(2);
        this.f22059c = calendarB.get(1);
        this.f22060d = calendarB.getMaximum(7);
        this.f22061e = calendarB.getActualMaximum(5);
        this.f22062f = calendarB.getTimeInMillis();
    }

    public static Month b(int i2, int i3) {
        Calendar calendarF = b0.f(null);
        calendarF.set(1, i2);
        calendarF.set(2, i3);
        return new Month(calendarF);
    }

    public static Month c(long j2) {
        Calendar calendarF = b0.f(null);
        calendarF.setTimeInMillis(j2);
        return new Month(calendarF);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(Month month) {
        return this.f22058a.compareTo(month.f22058a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int e() {
        Calendar calendar = this.f22058a;
        int firstDayOfWeek = calendar.get(7) - calendar.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f22060d : firstDayOfWeek;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.b == month.b && this.f22059c == month.f22059c;
    }

    public final long f(int i2) {
        Calendar calendarB = b0.b(this.f22058a);
        calendarB.set(5, i2);
        return calendarB.getTimeInMillis();
    }

    public final String g(Context context) {
        if (this.f22063g == null) {
            long timeInMillis = this.f22058a.getTimeInMillis();
            this.f22063g = DateUtils.formatDateTime(context, timeInMillis - ((long) TimeZone.getDefault().getOffset(timeInMillis)), 36);
        }
        return this.f22063g;
    }

    public final int h(Month month) {
        if (this.f22058a instanceof GregorianCalendar) {
            return (month.b - this.b) + ((month.f22059c - this.f22059c) * 12);
        }
        com.google.gson.internal.c.t("Only Gregorian calendars are supported.");
        return 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.f22059c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f22059c);
        parcel.writeInt(this.b);
    }
}
