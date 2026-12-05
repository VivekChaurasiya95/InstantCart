package com.google.android.material.textfield;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22479a;
    public final /* synthetic */ o b;

    public /* synthetic */ a(o oVar, int i2) {
        this.f22479a = i2;
        this.b = oVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i2 = this.f22479a;
        o oVar = this.b;
        boolean z2 = false;
        switch (i2) {
            case 0:
                g gVar = (g) oVar;
                if (!TextUtils.isEmpty(((EditText) view).getText()) && z) {
                    z2 = true;
                }
                gVar.d(z2);
                break;
            default:
                n nVar = (n) oVar;
                nVar.f22505a.setEndIconActivated(z);
                if (!z) {
                    nVar.g(false);
                    nVar.f22500i = false;
                }
                break;
        }
    }
}
