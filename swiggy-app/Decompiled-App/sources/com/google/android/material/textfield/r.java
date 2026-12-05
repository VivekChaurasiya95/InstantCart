package com.google.android.material.textfield;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.d2;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f22523a;

    public r(s sVar) {
        this.f22523a = sVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        Object item;
        s sVar = this.f22523a;
        d2 d2Var = sVar.f22524e;
        if (i2 < 0) {
            item = !d2Var.y.isShowing() ? null : d2Var.f648c.getSelectedItem();
        } else {
            item = sVar.getAdapter().getItem(i2);
        }
        s.a(sVar, item);
        AdapterView.OnItemClickListener onItemClickListener = sVar.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i2 < 0) {
                view = !d2Var.y.isShowing() ? null : d2Var.f648c.getSelectedView();
                i2 = !d2Var.y.isShowing() ? -1 : d2Var.f648c.getSelectedItemPosition();
                j2 = !d2Var.y.isShowing() ? Long.MIN_VALUE : d2Var.f648c.getSelectedItemId();
            }
            onItemClickListener.onItemClick(d2Var.f648c, view, i2, j2);
        }
        d2Var.dismiss();
    }
}
