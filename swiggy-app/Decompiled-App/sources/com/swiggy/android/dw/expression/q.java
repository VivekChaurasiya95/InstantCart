package com.swiggy.android.dw.expression;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25454a;

    public q(long j2) {
        this.f25454a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && this.f25454a == ((q) obj).f25454a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f25454a);
    }

    public final String toString() {
        return defpackage.w.h(this.f25454a, "IntegerValue(value=", ")");
    }
}
