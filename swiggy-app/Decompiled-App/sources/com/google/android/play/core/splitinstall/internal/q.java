package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22809a;
    public final long b;

    public q(int i2, long j2) {
        this.f22809a = i2;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f22809a == qVar.f22809a && this.b == qVar.b;
    }

    public final int hashCode() {
        int i2 = this.f22809a ^ 1000003;
        long j2 = this.b;
        return ((int) ((j2 >>> 32) ^ j2)) ^ (i2 * 1000003);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f22809a + ", eventTimestamp=" + this.b + "}";
    }
}
