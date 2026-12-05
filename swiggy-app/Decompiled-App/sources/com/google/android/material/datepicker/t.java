package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f22102a;
    public final /* synthetic */ v b;

    public t(v vVar, MaterialCalendarGridView materialCalendarGridView) {
        this.b = vVar;
        this.f22102a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        MaterialCalendarGridView materialCalendarGridView = this.f22102a;
        s sVarA = materialCalendarGridView.a();
        if (i2 < sVarA.f22098a.e() || i2 > sVarA.b()) {
            return;
        }
        l lVar = this.b.f22106g;
        long jLongValue = materialCalendarGridView.a().getItem(i2).longValue();
        MaterialCalendar materialCalendar = lVar.f22087a;
        if (materialCalendar.Q.f22048c.W(jLongValue)) {
            materialCalendar.P.r1(jLongValue);
            Iterator it = materialCalendar.N.iterator();
            while (it.hasNext()) {
                ((q) it.next()).b(materialCalendar.P.i1());
            }
            materialCalendar.V.getAdapter().h();
            RecyclerView recyclerView = materialCalendar.U;
            if (recyclerView != null) {
                recyclerView.getAdapter().h();
            }
        }
    }
}
