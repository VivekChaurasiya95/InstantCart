package com.google.android.exoplayer2;

import android.view.View;
import androidx.core.view.h2;
import androidx.core.view.k2;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x implements com.google.android.exoplayer2.util.h, androidx.core.view.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19911a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ x(boolean z, int i2) {
        this.f19911a = i2;
        this.b = z;
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        view.getClass();
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        androidx.core.view.o0.m(view, null);
        h2 h2Var = k2Var.f9964a;
        androidx.core.graphics.c cVarG = h2Var.g(519);
        androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 128);
        boolean z = this.b;
        int iMax = z ? Math.max(cVarG.b, cVarD.b) : 0;
        androidx.core.graphics.c cVarG2 = h2Var.g(2);
        cVarG2.getClass();
        view.setPadding(view.getPaddingLeft(), iMax, view.getPaddingRight(), z ? cVarG2.f9753d : 0);
        return k2Var;
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        int i2 = this.f19911a;
        boolean z = this.b;
        m1 m1Var = (m1) obj;
        switch (i2) {
            case 0:
                m1Var.onShuffleModeEnabledChanged(z);
                break;
            default:
                m1Var.onSkipSilenceEnabledChanged(z);
                break;
        }
    }
}
