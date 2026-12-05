package com.swiggy.lynx.plugin.core.locationrequest;

import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f26980a;
    public final double b;

    public f(int i2, double d2, double d3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, d.b);
            throw null;
        }
        this.f26980a = d2;
        this.b = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Double.compare(this.f26980a, fVar.f26980a) == 0 && Double.compare(this.b, fVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.f26980a) * 31);
    }

    public final String toString() {
        return "LocationResponsePayload(longitude=" + this.f26980a + ", latitude=" + this.b + ')';
    }

    public f(double d2, double d3) {
        this.f26980a = d2;
        this.b = d3;
    }
}
