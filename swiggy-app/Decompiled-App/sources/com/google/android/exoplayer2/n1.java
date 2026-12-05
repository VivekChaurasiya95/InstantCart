package com.google.android.exoplayer2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18070a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x0 f18071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f18072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f18076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f18077i;

    public n1(Object obj, int i2, x0 x0Var, Object obj2, int i3, long j2, long j3, int i4, int i5) {
        this.f18070a = obj;
        this.b = i2;
        this.f18071c = x0Var;
        this.f18072d = obj2;
        this.f18073e = i3;
        this.f18074f = j2;
        this.f18075g = j3;
        this.f18076h = i4;
        this.f18077i = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n1.class == obj.getClass()) {
            n1 n1Var = (n1) obj;
            if (this.b == n1Var.b && this.f18073e == n1Var.f18073e && this.f18074f == n1Var.f18074f && this.f18075g == n1Var.f18075g && this.f18076h == n1Var.f18076h && this.f18077i == n1Var.f18077i && com.google.common.base.n.b(this.f18070a, n1Var.f18070a) && com.google.common.base.n.b(this.f18072d, n1Var.f18072d) && com.google.common.base.n.b(this.f18071c, n1Var.f18071c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18070a, Integer.valueOf(this.b), this.f18071c, this.f18072d, Integer.valueOf(this.f18073e), Long.valueOf(this.f18074f), Long.valueOf(this.f18075g), Integer.valueOf(this.f18076h), Integer.valueOf(this.f18077i)});
    }
}
