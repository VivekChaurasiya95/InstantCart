package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;
import java.util.Calendar;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f22088a = b0.f(null);
    public final Calendar b = b0.f(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f22089c;

    public m(MaterialCalendar materialCalendar) {
        this.f22089c = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void d(Canvas canvas, RecyclerView recyclerView, s1 s1Var) {
        if ((recyclerView.getAdapter() instanceof e0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            e0 e0Var = (e0) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            MaterialCalendar materialCalendar = this.f22089c;
            for (androidx.core.util.b bVar : materialCalendar.P.s0()) {
                Object obj = bVar.f9858a;
                if (obj != null && bVar.b != null) {
                    long jLongValue = ((Long) obj).longValue();
                    Calendar calendar = this.f22088a;
                    calendar.setTimeInMillis(jLongValue);
                    long jLongValue2 = ((Long) bVar.b).longValue();
                    Calendar calendar2 = this.b;
                    calendar2.setTimeInMillis(jLongValue2);
                    int i2 = calendar.get(1) - e0Var.f22077d.Q.f22047a.f22059c;
                    int i3 = calendar2.get(1) - e0Var.f22077d.Q.f22047a.f22059c;
                    View viewC = gridLayoutManager.C(i2);
                    View viewC2 = gridLayoutManager.C(i3);
                    int i4 = gridLayoutManager.F;
                    int i5 = i2 / i4;
                    int i6 = i3 / i4;
                    for (int i7 = i5; i7 <= i6; i7++) {
                        View viewC3 = gridLayoutManager.C(gridLayoutManager.F * i7);
                        if (viewC3 != null) {
                            int top = viewC3.getTop() + ((Rect) ((c) materialCalendar.T.f9032e).b).top;
                            int bottom = viewC3.getBottom() - ((Rect) ((c) materialCalendar.T.f9032e).b).bottom;
                            canvas.drawRect(i7 == i5 ? (viewC.getWidth() / 2) + viewC.getLeft() : 0, top, i7 == i6 ? (viewC2.getWidth() / 2) + viewC2.getLeft() : recyclerView.getWidth(), bottom, (Paint) materialCalendar.T.f9036i);
                        }
                    }
                }
            }
        }
    }
}
