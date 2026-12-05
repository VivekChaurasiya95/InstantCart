package com.google.android.exoplayer2.source.dash.manifest;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18366a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18368d;

    public j(String str, long j2, long j3) {
        this.f18367c = str == null ? "" : str;
        this.f18366a = j2;
        this.b = j3;
    }

    public final j a(j jVar, String str) {
        String strO = com.google.android.exoplayer2.util.b.o(str, this.f18367c);
        if (jVar == null) {
            return null;
        }
        long j2 = jVar.b;
        if (!strO.equals(com.google.android.exoplayer2.util.b.o(str, jVar.f18367c))) {
            return null;
        }
        long j3 = this.b;
        if (j3 != -1) {
            long j4 = this.f18366a;
            if (j4 + j3 == jVar.f18366a) {
                return new j(strO, j4, j2 != -1 ? j3 + j2 : -1L);
            }
        }
        if (j2 == -1) {
            return null;
        }
        long j5 = jVar.f18366a;
        if (j5 + j2 == this.f18366a) {
            return new j(strO, j5, j3 != -1 ? j2 + j3 : -1L);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f18366a == jVar.f18366a && this.b == jVar.b && this.f18367c.equals(jVar.f18367c);
    }

    public final int hashCode() {
        if (this.f18368d == 0) {
            this.f18368d = this.f18367c.hashCode() + ((((527 + ((int) this.f18366a)) * 31) + ((int) this.b)) * 31);
        }
        return this.f18368d;
    }

    public final String toString() {
        String str = this.f18367c;
        StringBuilder sb = new StringBuilder(str.length() + 81);
        sb.append("RangedUri(referenceUri=");
        sb.append(str);
        sb.append(", start=");
        sb.append(this.f18366a);
        return androidx.compose.ui.unit.a.k(this.b, ", length=", ")", sb);
    }
}
