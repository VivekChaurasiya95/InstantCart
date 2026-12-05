package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22890a;
    public final long b;

    public m(int i2, long j2) {
        this.f22890a = i2;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f22890a == mVar.f22890a && this.b == mVar.b;
    }

    public final int hashCode() {
        long j2 = this.b;
        return ((this.f22890a ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventRecord{eventType=");
        sb.append(this.f22890a);
        sb.append(", eventTimestamp=");
        return defpackage.w.i(this.b, "}", sb);
    }
}
