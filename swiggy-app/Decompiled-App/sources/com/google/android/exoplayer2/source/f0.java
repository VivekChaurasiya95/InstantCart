package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: classes3.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18409a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18412e;

    public f0(f0 f0Var) {
        this.f18409a = f0Var.f18409a;
        this.b = f0Var.b;
        this.f18410c = f0Var.f18410c;
        this.f18411d = f0Var.f18411d;
        this.f18412e = f0Var.f18412e;
    }

    public final boolean a() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f18409a.equals(f0Var.f18409a) && this.b == f0Var.b && this.f18410c == f0Var.f18410c && this.f18411d == f0Var.f18411d && this.f18412e == f0Var.f18412e;
    }

    public final int hashCode() {
        return ((((((((this.f18409a.hashCode() + 527) * 31) + this.b) * 31) + this.f18410c) * 31) + ((int) this.f18411d)) * 31) + this.f18412e;
    }

    public f0(Object obj, int i2, int i3, long j2, int i4) {
        this.f18409a = obj;
        this.b = i2;
        this.f18410c = i3;
        this.f18411d = j2;
        this.f18412e = i4;
    }
}
