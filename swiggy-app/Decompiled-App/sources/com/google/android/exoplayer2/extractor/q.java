package com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f17523a;
    public final long[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17525d;

    public q(long j2, long[] jArr, long[] jArr2) {
        com.google.android.exoplayer2.util.c.e(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.f17525d = z;
        if (!z || jArr2[0] <= 0) {
            this.f17523a = jArr;
            this.b = jArr2;
        } else {
            int i2 = length + 1;
            long[] jArr3 = new long[i2];
            this.f17523a = jArr3;
            long[] jArr4 = new long[i2];
            this.b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f17524c = j2;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r e(long j2) {
        if (!this.f17525d) {
            t tVar = t.f17534c;
            return new r(tVar, tVar);
        }
        long[] jArr = this.b;
        int iE = com.google.android.exoplayer2.util.x.e(jArr, j2, true);
        long j3 = jArr[iE];
        long[] jArr2 = this.f17523a;
        t tVar2 = new t(j3, jArr2[iE]);
        if (j3 == j2 || iE == jArr.length - 1) {
            return new r(tVar2, tVar2);
        }
        int i2 = iE + 1;
        return new r(tVar2, new t(jArr[i2], jArr2[i2]));
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        return this.f17525d;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.f17524c;
    }
}
