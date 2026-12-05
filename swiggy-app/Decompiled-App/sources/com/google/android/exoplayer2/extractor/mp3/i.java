package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.t;
import com.google.android.exoplayer2.util.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17371a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f17375f;

    public i(long j2, int i2, long j3, long j4, long[] jArr) {
        this.f17371a = j2;
        this.b = i2;
        this.f17372c = j3;
        this.f17375f = jArr;
        this.f17373d = j4;
        this.f17374e = j4 != -1 ? j2 + j4 : -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.g
    public final long b(long j2) {
        long j3 = j2 - this.f17371a;
        if (!h() || j3 <= this.b) {
            return 0L;
        }
        long[] jArr = this.f17375f;
        com.google.android.exoplayer2.util.c.j(jArr);
        double d2 = (j3 * 256.0d) / this.f17373d;
        int iE = x.e(jArr, (long) d2, true);
        long j4 = this.f17372c;
        long j5 = (((long) iE) * j4) / 100;
        long j6 = jArr[iE];
        int i2 = iE + 1;
        long j7 = (j4 * ((long) i2)) / 100;
        long j8 = iE == 99 ? 256L : jArr[i2];
        return Math.round((j6 == j8 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : (d2 - j6) / (j8 - j6)) * (j7 - j5)) + j5;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r e(long j2) {
        double d2;
        double d3;
        boolean zH = h();
        int i2 = this.b;
        long j3 = this.f17371a;
        if (!zH) {
            t tVar = new t(0L, j3 + ((long) i2));
            return new r(tVar, tVar);
        }
        long j4 = x.j(j2, 0L, this.f17372c);
        double d4 = (j4 * 100.0d) / this.f17372c;
        double d5 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (d4 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d2 = 256.0d;
        } else if (d4 >= 100.0d) {
            d2 = 256.0d;
            d5 = 256.0d;
        } else {
            int i3 = (int) d4;
            long[] jArr = this.f17375f;
            com.google.android.exoplayer2.util.c.j(jArr);
            double d6 = jArr[i3];
            if (i3 == 99) {
                d2 = 256.0d;
                d3 = 256.0d;
            } else {
                d2 = 256.0d;
                d3 = jArr[i3 + 1];
            }
            d5 = ((d3 - d6) * (d4 - ((double) i3))) + d6;
        }
        long j5 = this.f17373d;
        t tVar2 = new t(j4, j3 + x.j(Math.round((d5 / d2) * j5), i2, j5 - 1));
        return new r(tVar2, tVar2);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.g
    public final long g() {
        return this.f17374e;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        return this.f17375f != null;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.f17372c;
    }
}
