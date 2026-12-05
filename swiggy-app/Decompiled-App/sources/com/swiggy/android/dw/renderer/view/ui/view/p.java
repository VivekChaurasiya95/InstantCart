package com.swiggy.android.dw.renderer.view.ui.view;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f25764a;

    public p(q qVar) {
        this.f25764a = qVar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEvent(View view, int i2) {
        view.getClass();
        super.sendAccessibilityEvent(view, i2);
        if (i2 == 32768) {
            q qVar = this.f25764a;
            qVar.d(true);
            qVar.e(true);
        }
    }
}
