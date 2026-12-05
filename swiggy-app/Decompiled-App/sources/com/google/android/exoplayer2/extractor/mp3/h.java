package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.t;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f17368a;
    public final long[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17370d;

    public h(long[] jArr, long[] jArr2, long j2, long j3) {
        this.f17368a = jArr;
        this.b = jArr2;
        this.f17369c = j2;
        this.f17370d = j3;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.g
    public final long b(long j2) {
        return this.f17368a[x.e(this.b, j2, true)];
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r e(long j2) {
        long[] jArr = this.f17368a;
        int iE = x.e(jArr, j2, true);
        long j3 = jArr[iE];
        long[] jArr2 = this.b;
        t tVar = new t(j3, jArr2[iE]);
        if (j3 >= j2 || iE == jArr.length - 1) {
            return new r(tVar, tVar);
        }
        int i2 = iE + 1;
        return new r(tVar, new t(jArr[i2], jArr2[i2]));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.g
    public final long g() {
        return this.f17370d;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.f17369c;
    }
}
