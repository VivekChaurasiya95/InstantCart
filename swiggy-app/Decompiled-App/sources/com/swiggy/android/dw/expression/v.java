package com.swiggy.android.dw.expression;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f25458a;
    public final Long b;

    public v(double d2, Long l2) {
        this.f25458a = d2;
        this.b = l2;
    }

    public final u a() {
        Long l2 = this.b;
        return l2 != null ? new q(l2.longValue()) : new p(this.f25458a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Double.compare(this.f25458a, vVar.f25458a) == 0 && Intrinsics.e(this.b, vVar.b);
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.f25458a) * 31;
        Long l2 = this.b;
        return iHashCode + (l2 == null ? 0 : l2.hashCode());
    }

    public final String toString() {
        return "NumericValue(double=" + this.f25458a + ", long=" + this.b + ")";
    }
}
