package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Month f22047a;
    public final Month b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DateValidator f22048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Month f22049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22051f;

    public interface DateValidator extends Parcelable {
        boolean W(long j2);
    }

    public CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3) {
        this.f22047a = month;
        this.b = month2;
        this.f22049d = month3;
        this.f22048c = dateValidator;
        if (month3 != null && month.f22058a.compareTo(month3.f22058a) > 0) {
            com.google.gson.internal.c.t("start Month cannot be after current Month");
            throw null;
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            com.google.gson.internal.c.t("current Month cannot be after end Month");
            throw null;
        }
        this.f22051f = month.h(month2) + 1;
        this.f22050e = (month2.f22059c - month.f22059c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f22047a.equals(calendarConstraints.f22047a) && this.b.equals(calendarConstraints.b) && Objects.equals(this.f22049d, calendarConstraints.f22049d) && this.f22048c.equals(calendarConstraints.f22048c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22047a, this.b, this.f22049d, this.f22048c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeParcelable(this.f22047a, 0);
        parcel.writeParcelable(this.b, 0);
        parcel.writeParcelable(this.f22049d, 0);
        parcel.writeParcelable(this.f22048c, 0);
    }
}
