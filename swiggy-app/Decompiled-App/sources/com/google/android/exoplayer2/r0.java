package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r0 implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final coil.request.f f18118f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18119a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18122e;

    static {
        new q0().a();
        f18118f = new coil.request.f(18);
    }

    public r0(q0 q0Var) {
        this.f18119a = q0Var.f18114a;
        this.b = q0Var.b;
        this.f18120c = q0Var.f18115c;
        this.f18121d = q0Var.f18116d;
        this.f18122e = q0Var.f18117e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return this.f18119a == r0Var.f18119a && this.b == r0Var.b && this.f18120c == r0Var.f18120c && this.f18121d == r0Var.f18121d && this.f18122e == r0Var.f18122e;
    }

    public final int hashCode() {
        long j2 = this.f18119a;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.b;
        return ((((((i2 + ((int) ((j3 >>> 32) ^ j3))) * 31) + (this.f18120c ? 1 : 0)) * 31) + (this.f18121d ? 1 : 0)) * 31) + (this.f18122e ? 1 : 0);
    }
}
