package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.h0 f17085a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f17090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f17092i;

    public b1(com.google.android.exoplayer2.source.h0 h0Var, long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        com.google.android.exoplayer2.util.c.e(!z4 || z2);
        com.google.android.exoplayer2.util.c.e(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        com.google.android.exoplayer2.util.c.e(z5);
        this.f17085a = h0Var;
        this.b = j2;
        this.f17086c = j3;
        this.f17087d = j4;
        this.f17088e = j5;
        this.f17089f = z;
        this.f17090g = z2;
        this.f17091h = z3;
        this.f17092i = z4;
    }

    public final b1 a(long j2) {
        if (j2 == this.f17086c) {
            return this;
        }
        return new b1(this.f17085a, this.b, j2, this.f17087d, this.f17088e, this.f17089f, this.f17090g, this.f17091h, this.f17092i);
    }

    public final b1 b(long j2) {
        if (j2 == this.b) {
            return this;
        }
        return new b1(this.f17085a, j2, this.f17086c, this.f17087d, this.f17088e, this.f17089f, this.f17090g, this.f17091h, this.f17092i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b1.class == obj.getClass()) {
            b1 b1Var = (b1) obj;
            if (this.b == b1Var.b && this.f17086c == b1Var.f17086c && this.f17087d == b1Var.f17087d && this.f17088e == b1Var.f17088e && this.f17089f == b1Var.f17089f && this.f17090g == b1Var.f17090g && this.f17091h == b1Var.f17091h && this.f17092i == b1Var.f17092i && com.google.android.exoplayer2.util.x.a(this.f17085a, b1Var.f17085a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f17085a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.f17086c)) * 31) + ((int) this.f17087d)) * 31) + ((int) this.f17088e)) * 31) + (this.f17089f ? 1 : 0)) * 31) + (this.f17090g ? 1 : 0)) * 31) + (this.f17091h ? 1 : 0)) * 31) + (this.f17092i ? 1 : 0);
    }
}
