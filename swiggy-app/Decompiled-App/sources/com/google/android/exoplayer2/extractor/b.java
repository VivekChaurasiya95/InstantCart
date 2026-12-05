package com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17232a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17234d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17238h;

    public b(long j2, long j3, long j4, long j5, long j6, long j7) {
        this.f17232a = j2;
        this.b = j3;
        this.f17235e = j4;
        this.f17236f = j5;
        this.f17237g = j6;
        this.f17233c = j7;
        this.f17238h = a(j3, 0L, j4, j5, j6, j7);
    }

    public static long a(long j2, long j3, long j4, long j5, long j6, long j7) {
        if (j5 + 1 >= j6 || j3 + 1 >= j4) {
            return j5;
        }
        long j8 = (long) ((j2 - j3) * ((j6 - j5) / (j4 - j3)));
        return com.google.android.exoplayer2.util.x.j(((j8 + j5) - j7) - (j8 / 20), j5, j6 - 1);
    }
}
