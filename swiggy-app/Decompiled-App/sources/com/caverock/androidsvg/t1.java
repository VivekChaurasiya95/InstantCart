package com.caverock.androidsvg;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f15828a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f15829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f15830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15831e = false;

    public t1(float f2, float f3, float f4, float f5) {
        this.f15829c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f15830d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f15828a = f2;
        this.b = f3;
        double dSqrt = Math.sqrt((f5 * f5) + (f4 * f4));
        if (dSqrt != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            this.f15829c = (float) (((double) f4) / dSqrt);
            this.f15830d = (float) (((double) f5) / dSqrt);
        }
    }

    public final void a(float f2, float f3) {
        float f4 = f2 - this.f15828a;
        float f5 = f3 - this.b;
        double dSqrt = Math.sqrt((f5 * f5) + (f4 * f4));
        if (dSqrt != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            f4 = (float) (((double) f4) / dSqrt);
            f5 = (float) (((double) f5) / dSqrt);
        }
        float f6 = this.f15829c;
        if (f4 != (-f6) || f5 != (-this.f15830d)) {
            this.f15829c = f6 + f4;
            this.f15830d += f5;
        } else {
            this.f15831e = true;
            this.f15829c = -f5;
            this.f15830d = f4;
        }
    }

    public final void b(t1 t1Var) {
        float f2 = t1Var.f15829c;
        float f3 = this.f15829c;
        if (f2 == (-f3)) {
            float f4 = t1Var.f15830d;
            if (f4 == (-this.f15830d)) {
                this.f15831e = true;
                this.f15829c = -f4;
                this.f15830d = t1Var.f15829c;
                return;
            }
        }
        this.f15829c = f3 + f2;
        this.f15830d += t1Var.f15830d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.f15828a);
        sb.append(",");
        sb.append(this.b);
        sb.append(" ");
        sb.append(this.f15829c);
        sb.append(",");
        return androidx.activity.a.h(this.f15830d, ")", sb);
    }
}
