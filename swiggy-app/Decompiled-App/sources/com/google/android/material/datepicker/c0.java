package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22076a;
    public final /* synthetic */ e0 b;

    public c0(e0 e0Var, int i2) {
        this.b = e0Var;
        this.f22076a = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MaterialCalendar materialCalendar = this.b.f22077d;
        Month monthB = Month.b(this.f22076a, materialCalendar.R.b);
        CalendarConstraints calendarConstraints = materialCalendar.Q;
        Month month = calendarConstraints.b;
        Month month2 = calendarConstraints.f22047a;
        if (monthB.compareTo(month2) < 0) {
            monthB = month2;
        } else if (monthB.compareTo(month) > 0) {
            monthB = month;
        }
        materialCalendar.u1(monthB);
        materialCalendar.v1(MaterialCalendar.CalendarSelector.DAY);
    }
}
