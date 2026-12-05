package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18939a;
    public final boolean b;

    public w0(int i2, boolean z) {
        this.f18939a = i2;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w0.class != obj.getClass()) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return this.f18939a == w0Var.f18939a && this.b == w0Var.b;
    }

    public final int hashCode() {
        return (this.f18939a * 31) + (this.b ? 1 : 0);
    }
}
