package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f17465a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f17466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f17467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f17469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f17470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f17471h;

    public s(p pVar, long[] jArr, int[] iArr, int i2, long[] jArr2, int[] iArr2, long j2) {
        com.google.android.exoplayer2.util.c.e(iArr.length == jArr2.length);
        com.google.android.exoplayer2.util.c.e(jArr.length == jArr2.length);
        com.google.android.exoplayer2.util.c.e(iArr2.length == jArr2.length);
        this.f17465a = pVar;
        this.f17466c = jArr;
        this.f17467d = iArr;
        this.f17468e = i2;
        this.f17469f = jArr2;
        this.f17470g = iArr2;
        this.f17471h = j2;
        this.b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j2) {
        long[] jArr = this.f17469f;
        for (int iB = x.b(jArr, j2, true); iB < jArr.length; iB++) {
            if ((this.f17470g[iB] & 1) != 0) {
                return iB;
            }
        }
        return -1;
    }
}
