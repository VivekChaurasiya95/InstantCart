package com.google.android.exoplayer2.trackselection;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19232a;
    public final long b;

    public a(long j2, long j3) {
        this.f19232a = j2;
        this.b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f19232a == aVar.f19232a && this.b == aVar.b;
    }

    public final int hashCode() {
        return (((int) this.f19232a) * 31) + ((int) this.b);
    }
}
