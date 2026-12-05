package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u0 f19319f = new u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19320a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f19322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f19323e;

    public u0(long j2, long j3, long j4, float f2, float f3) {
        this.f19320a = j2;
        this.b = j3;
        this.f19321c = j4;
        this.f19322d = f2;
        this.f19323e = f3;
    }

    public final t0 a() {
        t0 t0Var = new t0();
        t0Var.f18975a = this.f19320a;
        t0Var.b = this.b;
        t0Var.f18976c = this.f19321c;
        t0Var.f18977d = this.f19322d;
        t0Var.f18978e = this.f19323e;
        return t0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f19320a == u0Var.f19320a && this.b == u0Var.b && this.f19321c == u0Var.f19321c && this.f19322d == u0Var.f19322d && this.f19323e == u0Var.f19323e;
    }

    public final int hashCode() {
        long j2 = this.f19320a;
        long j3 = this.b;
        int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f19321c;
        int i3 = (i2 + ((int) ((j4 >>> 32) ^ j4))) * 31;
        float f2 = this.f19322d;
        int iFloatToIntBits = (i3 + (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.f19323e;
        return iFloatToIntBits + (f3 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.floatToIntBits(f3) : 0);
    }
}
