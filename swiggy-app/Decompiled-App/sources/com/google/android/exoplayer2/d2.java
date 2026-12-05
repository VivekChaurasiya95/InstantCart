package com.google.android.exoplayer2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class d2 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.l1 f17130a;
    public final int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean[] f17132d;

    public d2(com.google.android.exoplayer2.source.l1 l1Var, int[] iArr, int i2, boolean[] zArr) {
        int i3 = l1Var.f18629a;
        com.google.android.exoplayer2.util.c.e(i3 == iArr.length && i3 == zArr.length);
        this.f17130a = l1Var;
        this.b = (int[]) iArr.clone();
        this.f17131c = i2;
        this.f17132d = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d2.class == obj.getClass()) {
            d2 d2Var = (d2) obj;
            if (this.f17131c == d2Var.f17131c && this.f17130a.equals(d2Var.f17130a) && Arrays.equals(this.b, d2Var.b) && Arrays.equals(this.f17132d, d2Var.f17132d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f17132d) + ((((Arrays.hashCode(this.b) + (this.f17130a.hashCode() * 31)) * 31) + this.f17131c) * 31);
    }
}
