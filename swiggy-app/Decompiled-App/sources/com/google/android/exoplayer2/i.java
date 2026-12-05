package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17830a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17831c = -9223372036854775807L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17832d = -9223372036854775807L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17834f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17835g = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f17838j = 0.97f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f17837i = 1.03f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f17839k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17840l = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17833e = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17836h = -9223372036854775807L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17841m = -9223372036854775807L;
    public long n = -9223372036854775807L;

    public i(long j2, long j3) {
        this.f17830a = j2;
        this.b = j3;
    }

    public final void a() {
        long j2 = this.f17831c;
        if (j2 != -9223372036854775807L) {
            long j3 = this.f17832d;
            if (j3 != -9223372036854775807L) {
                j2 = j3;
            }
            long j4 = this.f17834f;
            if (j4 != -9223372036854775807L && j2 < j4) {
                j2 = j4;
            }
            long j5 = this.f17835g;
            if (j5 != -9223372036854775807L && j2 > j5) {
                j2 = j5;
            }
        } else {
            j2 = -9223372036854775807L;
        }
        if (this.f17833e == j2) {
            return;
        }
        this.f17833e = j2;
        this.f17836h = j2;
        this.f17841m = -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.f17840l = -9223372036854775807L;
    }
}
