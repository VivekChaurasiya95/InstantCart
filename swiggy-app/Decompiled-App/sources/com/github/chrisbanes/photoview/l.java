package com.github.chrisbanes.photoview;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f16493a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f16494c = System.currentTimeMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f16495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f16496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f16497f;

    public l(n nVar, float f2, float f3, float f4, float f5) {
        this.f16497f = nVar;
        this.f16493a = f4;
        this.b = f5;
        this.f16495d = f2;
        this.f16496e = f3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float fCurrentTimeMillis = (System.currentTimeMillis() - this.f16494c) * 1.0f;
        n nVar = this.f16497f;
        float interpolation = nVar.f16502a.getInterpolation(Math.min(1.0f, fCurrentTimeMillis / nVar.b));
        float f2 = this.f16495d;
        nVar.w.Z(a1.a(this.f16496e, f2, interpolation, f2) / nVar.d(), this.f16493a, this.b);
        if (interpolation < 1.0f) {
            nVar.f16508h.postOnAnimation(this);
        }
    }
}
