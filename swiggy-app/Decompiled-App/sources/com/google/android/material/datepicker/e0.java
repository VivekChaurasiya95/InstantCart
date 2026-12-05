package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MaterialCalendar f22077d;

    public e0(MaterialCalendar materialCalendar) {
        this.f22077d = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f22077d.Q.f22050e;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        MaterialCalendar materialCalendar = this.f22077d;
        int i3 = materialCalendar.Q.f22047a.f22059c + i2;
        TextView textView = ((d0) w1Var).u;
        String string = textView.getContext().getString(com.google.android.material.j.mtrl_picker_navigate_to_year_description);
        textView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i3)));
        textView.setContentDescription(String.format(string, Integer.valueOf(i3)));
        androidx.constraintlayout.core.motion.utils.f fVar = materialCalendar.T;
        Calendar calendarE = b0.e();
        c cVar = (c) (calendarE.get(1) == i3 ? fVar.f9034g : fVar.f9032e);
        Iterator it = materialCalendar.P.d1().iterator();
        while (it.hasNext()) {
            calendarE.setTimeInMillis(((Long) it.next()).longValue());
            if (calendarE.get(1) == i3) {
                cVar = (c) fVar.f9033f;
            }
        }
        cVar.d(textView);
        textView.setOnClickListener(new c0(this, i3));
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        return new d0((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(com.google.android.material.h.mtrl_calendar_year, viewGroup, false));
    }
}
