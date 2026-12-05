package com.caverock.androidsvg;

import android.graphics.Path;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f15839a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f15840c = new Path();

    public u1(h2 h2Var) {
        if (h2Var == null) {
            return;
        }
        h2Var.n(this);
    }

    @Override // com.caverock.androidsvg.k0
    public void a(float f2, float f3, float f4, float f5) {
        ((Path) this.f15840c).quadTo(f2, f3, f4, f5);
        this.f15839a = f4;
        this.b = f5;
    }

    @Override // com.caverock.androidsvg.k0
    public void b(float f2, float f3) {
        ((Path) this.f15840c).moveTo(f2, f3);
        this.f15839a = f2;
        this.b = f3;
    }

    @Override // com.caverock.androidsvg.k0
    public void c(float f2, float f3, float f4, float f5, float f6, float f7) {
        ((Path) this.f15840c).cubicTo(f2, f3, f4, f5, f6, f7);
        this.f15839a = f6;
        this.b = f7;
    }

    @Override // com.caverock.androidsvg.k0
    public void close() {
        ((Path) this.f15840c).close();
    }

    @Override // com.caverock.androidsvg.k0
    public void d(float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        a2.a(this.f15839a, this.b, f2, f3, f4, z, z2, f5, f6, this);
        this.f15839a = f5;
        this.b = f6;
    }

    @Override // com.caverock.androidsvg.k0
    public void e(float f2, float f3) {
        ((Path) this.f15840c).lineTo(f2, f3);
        this.f15839a = f2;
        this.b = f3;
    }
}
