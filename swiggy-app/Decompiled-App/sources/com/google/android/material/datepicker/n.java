package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i1;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f22090a;
    public final /* synthetic */ MaterialButton b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f22091c;

    public n(MaterialCalendar materialCalendar, v vVar, MaterialButton materialButton) {
        this.f22091c = materialCalendar;
        this.f22090a = vVar;
        this.b = materialButton;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        if (i2 == 0) {
            recyclerView.announceForAccessibility(this.b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        v vVar = this.f22090a;
        CalendarConstraints calendarConstraints = vVar.f22104e;
        MaterialCalendar materialCalendar = this.f22091c;
        RecyclerView recyclerView2 = materialCalendar.V;
        int iB1 = i2 < 0 ? ((LinearLayoutManager) recyclerView2.getLayoutManager()).b1() : ((LinearLayoutManager) recyclerView2.getLayoutManager()).d1();
        Calendar calendarB = b0.b(calendarConstraints.f22047a.f22058a);
        calendarB.add(2, iB1);
        materialCalendar.R = new Month(calendarB);
        Calendar calendarB2 = b0.b(calendarConstraints.f22047a.f22058a);
        calendarB2.add(2, iB1);
        this.b.setText(new Month(calendarB2).g(vVar.f22103d));
    }
}
