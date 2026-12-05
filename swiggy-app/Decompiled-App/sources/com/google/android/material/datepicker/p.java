package com.google.android.material.datepicker;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22094a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ p(Fragment fragment, int i2) {
        this.f22094a = i2;
        this.b = fragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f22094a;
        Fragment fragment = this.b;
        switch (i2) {
            case 0:
                MaterialDatePicker materialDatePicker = (MaterialDatePicker) fragment;
                Iterator it = materialDatePicker.N.iterator();
                if (!it.hasNext()) {
                    materialDatePicker.dismiss();
                    return;
                } else if (it.next() != null) {
                    defpackage.e.c();
                    return;
                } else {
                    materialDatePicker.S.getClass();
                    throw null;
                }
            case 1:
                MaterialDatePicker materialDatePicker2 = (MaterialDatePicker) fragment;
                Iterator it2 = materialDatePicker2.O.iterator();
                while (it2.hasNext()) {
                    ((View.OnClickListener) it2.next()).onClick(view);
                }
                materialDatePicker2.dismiss();
                return;
            case 2:
                MaterialDatePicker materialDatePicker3 = (MaterialDatePicker) fragment;
                materialDatePicker3.C0.setEnabled(materialDatePicker3.S.W0());
                materialDatePicker3.p0.toggle();
                materialDatePicker3.y1(materialDatePicker3.p0);
                materialDatePicker3.w1();
                return;
            default:
                MaterialCalendar materialCalendar = (MaterialCalendar) fragment;
                MaterialCalendar.CalendarSelector calendarSelector = materialCalendar.S;
                MaterialCalendar.CalendarSelector calendarSelector2 = MaterialCalendar.CalendarSelector.YEAR;
                if (calendarSelector == calendarSelector2) {
                    materialCalendar.v1(MaterialCalendar.CalendarSelector.DAY);
                    return;
                } else {
                    if (calendarSelector == MaterialCalendar.CalendarSelector.DAY) {
                        materialCalendar.v1(calendarSelector2);
                        return;
                    }
                    return;
                }
        }
    }
}
