package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16786a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f16787c;

    public b(long j2, long j3, Set set) {
        this.f16786a = j2;
        this.b = j3;
        this.f16787c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f16786a == bVar.f16786a && this.b == bVar.b && this.f16787c.equals(bVar.f16787c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f16786a;
        int i2 = (((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003;
        long j3 = this.b;
        return this.f16787c.hashCode() ^ ((i2 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003);
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f16786a + ", maxAllowedDelay=" + this.b + ", flags=" + this.f16787c + "}";
    }
}
