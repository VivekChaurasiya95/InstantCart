package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1 f17827a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f17829d;

    public h0(r1 r1Var) {
        this.f17827a = r1Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h0 h0Var = (h0) obj;
        Object obj2 = this.f17829d;
        if ((obj2 == null) == (h0Var.f17829d == null)) {
            if (obj2 != null) {
                int i2 = this.b - h0Var.b;
                if (i2 != 0) {
                    return i2;
                }
                long j2 = this.f17828c;
                long j3 = h0Var.f17828c;
                int i3 = com.google.android.exoplayer2.util.x.f19759a;
                if (j2 < j3) {
                    return -1;
                }
                if (j2 == j3) {
                }
            }
            return 0;
        }
        if (obj2 != null) {
            return -1;
        }
        return 1;
    }
}
