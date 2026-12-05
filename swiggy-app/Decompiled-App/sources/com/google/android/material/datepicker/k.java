package com.google.android.material.datepicker;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s1;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends LinearLayoutManager {
    public final /* synthetic */ int E;
    public final /* synthetic */ MaterialCalendar F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(MaterialCalendar materialCalendar, Context context, int i2, int i3) {
        super(context, i2, false);
        this.F = materialCalendar;
        this.E = i3;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void N0(RecyclerView recyclerView, s1 s1Var, int i2) {
        z zVar = new z(recyclerView.getContext(), 0);
        zVar.f11538a = i2;
        O0(zVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q0(s1 s1Var, int[] iArr) {
        int i2 = this.E;
        MaterialCalendar materialCalendar = this.F;
        if (i2 == 0) {
            iArr[0] = materialCalendar.V.getWidth();
            iArr[1] = materialCalendar.V.getWidth();
        } else {
            iArr[0] = materialCalendar.V.getHeight();
            iArr[1] = materialCalendar.V.getHeight();
        }
    }
}
