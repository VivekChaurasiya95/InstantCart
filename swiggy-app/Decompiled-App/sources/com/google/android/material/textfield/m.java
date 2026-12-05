package com.google.android.material.textfield;

import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements AutoCompleteTextView.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f22494a;

    public m(n nVar) {
        this.f22494a = nVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public final void onDismiss() {
        n nVar = this.f22494a;
        nVar.f22500i = true;
        nVar.f22502k = System.currentTimeMillis();
        nVar.g(false);
    }
}
