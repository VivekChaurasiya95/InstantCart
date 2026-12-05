package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.t;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements g, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17347a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f17352g;

    public a(long j2, long j3, int i2, int i3, boolean z) {
        this.f17347a = j2;
        this.b = j3;
        this.f17348c = i3 == -1 ? 1 : i3;
        this.f17350e = i2;
        this.f17352g = z;
        if (j2 == -1) {
            this.f17349d = -1L;
            this.f17351f = -9223372036854775807L;
        } else {
            long j4 = j2 - j3;
            this.f17349d = j4;
            this.f17351f = (Math.max(0L, j4) * 8000000) / ((long) i2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.g
    public final long b(long j2) {
        return (Math.max(0L, j2 - this.b) * 8000000) / ((long) this.f17350e);
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r e(long j2) {
        long j3 = this.f17349d;
        long j4 = this.b;
        if (j3 == -1 && !this.f17352g) {
            t tVar = new t(0L, j4);
            return new r(tVar, tVar);
        }
        int i2 = this.f17350e;
        long j5 = this.f17348c;
        long jMin = (((((long) i2) * j2) / 8000000) / j5) * j5;
        if (j3 != -1) {
            jMin = Math.min(jMin, j3 - j5);
        }
        long jMax = Math.max(jMin, 0L) + j4;
        long jMax2 = (Math.max(0L, jMax - j4) * 8000000) / ((long) i2);
        t tVar2 = new t(jMax2, jMax);
        if (j3 != -1 && jMax2 < j2) {
            long j6 = jMax + j5;
            if (j6 < this.f17347a) {
                return new r(tVar2, new t((Math.max(0L, j6 - j4) * 8000000) / ((long) i2), j6));
            }
        }
        return new r(tVar2, tVar2);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.g
    public final long g() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        return this.f17349d != -1 || this.f17352g;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.f17351f;
    }
}
