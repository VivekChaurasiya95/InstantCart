package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.x0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f21952a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f21954d;

    public d(BottomSheetBehavior bottomSheetBehavior, View view, int i2) {
        this.f21954d = bottomSheetBehavior;
        this.f21952a = view;
        this.f21953c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BottomSheetBehavior bottomSheetBehavior = this.f21954d;
        androidx.customview.widget.e eVar = bottomSheetBehavior.G;
        if (eVar == null || !eVar.f()) {
            bottomSheetBehavior.M(this.f21953c);
        } else {
            WeakHashMap weakHashMap = x0.f10008a;
            this.f21952a.postOnAnimation(this);
        }
        this.b = false;
    }
}
