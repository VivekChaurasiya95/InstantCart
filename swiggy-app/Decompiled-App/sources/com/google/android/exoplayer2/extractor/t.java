package com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f17534c = new t(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17535a;
    public final long b;

    public t(long j2, long j3) {
        this.f17535a = j2;
        this.b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            if (this.f17535a == tVar.f17535a && this.b == tVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f17535a) * 31) + ((int) this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(60);
        sb.append("[timeUs=");
        sb.append(this.f17535a);
        sb.append(", position=");
        return defpackage.w.i(this.b, "]", sb);
    }
}
