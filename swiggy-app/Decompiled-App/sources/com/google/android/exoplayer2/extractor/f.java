package com.google.android.exoplayer2.extractor;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17242a;
    public final int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f17243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f17244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f17245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17246f;

    public f(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.f17243c = jArr;
        this.f17244d = jArr2;
        this.f17245e = jArr3;
        int length = iArr.length;
        this.f17242a = length;
        if (length <= 0) {
            this.f17246f = 0L;
        } else {
            int i2 = length - 1;
            this.f17246f = jArr2[i2] + jArr3[i2];
        }
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r e(long j2) {
        long[] jArr = this.f17245e;
        int iE = com.google.android.exoplayer2.util.x.e(jArr, j2, true);
        long j3 = jArr[iE];
        long[] jArr2 = this.f17243c;
        t tVar = new t(j3, jArr2[iE]);
        if (j3 >= j2 || iE == this.f17242a - 1) {
            return new r(tVar, tVar);
        }
        int i2 = iE + 1;
        return new r(tVar, new t(jArr[i2], jArr2[i2]));
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean h() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.f17246f;
    }

    public final String toString() {
        String string = Arrays.toString(this.b);
        String string2 = Arrays.toString(this.f17243c);
        String string3 = Arrays.toString(this.f17245e);
        String string4 = Arrays.toString(this.f17244d);
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(71, string), string2), string3), string4));
        sb.append("ChunkIndex(length=");
        sb.append(this.f17242a);
        sb.append(", sizes=");
        sb.append(string);
        androidx.compose.ui.unit.a.z(sb, ", offsets=", string2, ", timeUs=", string3);
        return defpackage.w.p(sb, ", durationsUs=", string4, ")");
    }
}
