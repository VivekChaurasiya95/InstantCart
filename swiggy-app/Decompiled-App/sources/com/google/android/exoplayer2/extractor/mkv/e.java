package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.k;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f17344d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f17345a = new byte[8];
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17346c;

    public static long a(int i2, boolean z, byte[] bArr) {
        long j2 = ((long) bArr[0]) & 255;
        if (z) {
            j2 &= ~f17344d[i2 - 1];
        }
        for (int i3 = 1; i3 < i2; i3++) {
            j2 = (j2 << 8) | (((long) bArr[i3]) & 255);
        }
        return j2;
    }

    public final long b(k kVar, boolean z, boolean z2, int i2) {
        int i3;
        int i4 = this.b;
        byte[] bArr = this.f17345a;
        if (i4 == 0) {
            if (!kVar.m(bArr, 0, 1, z)) {
                return -1L;
            }
            int i5 = bArr[0] & 255;
            int i6 = 0;
            while (true) {
                if (i6 >= 8) {
                    i3 = -1;
                    break;
                }
                if ((f17344d[i6] & ((long) i5)) != 0) {
                    i3 = i6 + 1;
                    break;
                }
                i6++;
            }
            this.f17346c = i3;
            if (i3 == -1) {
                defpackage.e.f("No valid varint length mask found");
                return 0L;
            }
            this.b = 1;
        }
        int i7 = this.f17346c;
        if (i7 > i2) {
            this.b = 0;
            return -2L;
        }
        if (i7 != 1) {
            kVar.readFully(bArr, 1, i7 - 1);
        }
        this.b = 0;
        return a(this.f17346c, z2, bArr);
    }
}
