package com.google.android.material.datepicker;

import android.R;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ContextThemeWrapper f22103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CalendarConstraints f22104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DateSelector f22105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f22106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f22107h;

    public v(ContextThemeWrapper contextThemeWrapper, DateSelector dateSelector, CalendarConstraints calendarConstraints, l lVar) {
        Month month = calendarConstraints.f22047a;
        Month month2 = calendarConstraints.b;
        Month month3 = calendarConstraints.f22049d;
        if (month.compareTo(month3) > 0) {
            com.google.gson.internal.c.t("firstPage cannot be after currentPage");
            throw null;
        }
        if (month3.compareTo(month2) > 0) {
            com.google.gson.internal.c.t("currentPage cannot be after lastPage");
            throw null;
        }
        int dimensionPixelSize = contextThemeWrapper.getResources().getDimensionPixelSize(com.google.android.material.d.mtrl_calendar_day_height) * s.f22097f;
        int dimensionPixelSize2 = MaterialDatePicker.v1(contextThemeWrapper, R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(com.google.android.material.d.mtrl_calendar_day_height) : 0;
        this.f22103d = contextThemeWrapper;
        this.f22107h = dimensionPixelSize + dimensionPixelSize2;
        this.f22104e = calendarConstraints;
        this.f22105f = dateSelector;
        this.f22106g = lVar;
        if (this.f11568a.a()) {
            defpackage.e.f("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            throw null;
        }
        this.b = true;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f22104e.f22051f;
    }

    @Override // androidx.recyclerview.widget.v0
    public final long f(int i2) {
        Calendar calendarB = b0.b(this.f22104e.f22047a.f22058a);
        calendarB.add(2, i2);
        return new Month(calendarB).f22058a.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        u uVar = (u) w1Var;
        CalendarConstraints calendarConstraints = this.f22104e;
        Calendar calendarB = b0.b(calendarConstraints.f22047a.f22058a);
        calendarB.add(2, i2);
        Month month = new Month(calendarB);
        uVar.u.setText(month.g(uVar.f11577a.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) uVar.v.findViewById(com.google.android.material.f.month_grid);
        if (materialCalendarGridView.a() == null || !month.equals(materialCalendarGridView.a().f22098a)) {
            s sVar = new s(month, this.f22105f, calendarConstraints);
            materialCalendarGridView.setNumColumns(month.f22060d);
            materialCalendarGridView.setAdapter((ListAdapter) sVar);
        } else {
            materialCalendarGridView.invalidate();
            s sVarA = materialCalendarGridView.a();
            DateSelector dateSelector = sVarA.b;
            Iterator it = sVarA.f22099c.iterator();
            while (it.hasNext()) {
                sVarA.d(materialCalendarGridView, ((Long) it.next()).longValue());
            }
            if (dateSelector != null) {
                Iterator it2 = dateSelector.d1().iterator();
                while (it2.hasNext()) {
                    sVarA.d(materialCalendarGridView, ((Long) it2.next()).longValue());
                }
                sVarA.f22099c = dateSelector.d1();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new t(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(com.google.android.material.h.mtrl_calendar_month_labeled, viewGroup, false);
        if (!MaterialDatePicker.v1(viewGroup.getContext(), R.attr.windowFullscreen)) {
            return new u(linearLayout, false);
        }
        linearLayout.setLayoutParams(new e1(-1, this.f22107h));
        return new u(linearLayout, true);
    }
}
