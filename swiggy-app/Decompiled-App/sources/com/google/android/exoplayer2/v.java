package com.google.android.exoplayer2;

import android.view.View;
import androidx.core.view.k2;
import in.swiggy.android.categoryTab.TopNavigationTabBarV2;
import in.swiggy.android.view.DineoutToolbar;
import in.swiggy.matchhours.ui.MatchHourFloatyView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements com.google.android.exoplayer2.util.h, com.airbnb.lottie.value.d, androidx.core.view.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19771a;
    public final /* synthetic */ int b;

    public /* synthetic */ v(int i2, int i3) {
        this.f19771a = i3;
        this.b = i2;
    }

    @Override // com.airbnb.lottie.value.d
    public Object e(com.airbnb.lottie.value.b bVar) {
        int i2 = this.f19771a;
        int i3 = this.b;
        switch (i2) {
            case 1:
                return Integer.valueOf(i3);
            case 2:
                int i4 = TopNavigationTabBarV2.B;
                return Integer.valueOf(i3);
            case 3:
            default:
                int i5 = MatchHourFloatyView.f85148l;
                return Integer.valueOf(i3);
            case 4:
                int i6 = DineoutToolbar.A0;
                return new com.airbnb.lottie.i0(i3);
        }
    }

    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        view.getClass();
        androidx.core.graphics.c cVarG = k2Var.f9964a.g(519);
        cVarG.getClass();
        int i2 = cVarG.b;
        int i3 = this.b;
        view.setPadding(i3, i2 + i3, view.getPaddingRight(), view.getPaddingBottom());
        return k2Var;
    }

    @Override // com.google.android.exoplayer2.util.h
    public void invoke(Object obj) {
        ((m1) obj).onRepeatModeChanged(this.b);
    }
}
