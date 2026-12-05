package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22092a;
    public final /* synthetic */ v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f22093c;

    public /* synthetic */ o(MaterialCalendar materialCalendar, v vVar, int i2) {
        this.f22092a = i2;
        this.f22093c = materialCalendar;
        this.b = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f22092a;
        v vVar = this.b;
        MaterialCalendar materialCalendar = this.f22093c;
        switch (i2) {
            case 0:
                int iB1 = ((LinearLayoutManager) materialCalendar.V.getLayoutManager()).b1() + 1;
                if (iB1 < materialCalendar.V.getAdapter().e()) {
                    Calendar calendarB = b0.b(vVar.f22104e.f22047a.f22058a);
                    calendarB.add(2, iB1);
                    materialCalendar.u1(new Month(calendarB));
                }
                break;
            default:
                int iD1 = ((LinearLayoutManager) materialCalendar.V.getLayoutManager()).d1() - 1;
                if (iD1 >= 0) {
                    Calendar calendarB2 = b0.b(vVar.f22104e.f22047a.f22058a);
                    calendarB2.add(2, iD1);
                    materialCalendar.u1(new Month(calendarB2));
                }
                break;
        }
    }
}
