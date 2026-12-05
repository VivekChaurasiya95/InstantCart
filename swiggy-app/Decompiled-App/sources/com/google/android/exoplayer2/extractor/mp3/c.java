package com.google.android.exoplayer2.extractor.mp3;

import android.util.Pair;
import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.t;
import com.google.android.exoplayer2.util.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f17353a;
    public final long[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17354c;

    public c(long j2, long[] jArr, long[] jArr2) {
        this.f17353a = jArr;
        this.b = jArr2;
        this.f17354c = j2 == -9223372036854775807L ? x.D(jArr2[jArr2.length - 1]) : j2;
    }

    public static Pair a(long j2, long[] jArr, long[] jArr2) {
        int iE = x.e(jArr, j2, true);
        long j3 = jArr[iE];
        long j4 = jArr2[iE];
        int i2 = iE + 1;
        if (i2 == jArr.length) {
            return Pair.create(Long.valueOf(j3), Long.valueOf(j4));
        }
        long j5 = jArr[i2];
        return Pair.create(Long.valueOf(j2), Long.valueOf(((long) ((j5 == j3 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : (j2 - j3) / (j5 - j3)) * (jArr2[i2] - j4))) + j4));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.g
    public final long b(long j2) {
        return x.D(((Long) a(j2, this.f17353a, this.b).second).longValue());
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r e(long j2) {
        Pair pairA = a(x.O(x.j(j2, 0L, this.f17354c)), this.b, this.f17353a);
        t tVar = new t(x.D(((Long) pairA.first).longValue()), ((Long) pairA.second).longValue());
        return new r(tVar, tVar);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.g
    public final long g() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.f17354c;
    }
}
