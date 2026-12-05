package com.google.android.material.textfield;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f22493a;
    public final /* synthetic */ n b;

    public l(n nVar, AutoCompleteTextView autoCompleteTextView) {
        this.b = nVar;
        this.f22493a = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            n nVar = this.b;
            long j2 = jCurrentTimeMillis - nVar.f22502k;
            if (j2 < 0 || j2 > 300) {
                nVar.f22500i = false;
            }
            n.d(nVar, this.f22493a);
        }
        return false;
    }
}
