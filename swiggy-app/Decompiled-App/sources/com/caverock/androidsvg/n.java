package com.caverock.androidsvg;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15795a;
    public final long b;

    public n(int i2, long j2) {
        com.google.android.exoplayer2.util.c.e(j2 >= 0);
        this.f15795a = i2;
        this.b = j2;
    }

    public static n b(int i2, int i3, String str) {
        if (i2 >= i3) {
            return null;
        }
        long j2 = 0;
        int i4 = i2;
        while (i4 < i3) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j2 = (j2 * 10) + ((long) (cCharAt - '0'));
            if (j2 > 2147483647L) {
                return null;
            }
            i4++;
        }
        if (i4 == i2) {
            return null;
        }
        return new n(j2, i4);
    }

    public static n c(com.google.android.exoplayer2.extractor.k kVar, com.bumptech.glide.util.a aVar) {
        kVar.n(0, aVar.f15602a, 8);
        aVar.A(0);
        int iD = aVar.d();
        return new n(aVar.h(), iD, false);
    }

    public boolean a() {
        int i2 = this.f15795a;
        return i2 == 0 || i2 == 1;
    }

    public n(long j2, int i2) {
        this.b = j2;
        this.f15795a = i2;
    }

    public /* synthetic */ n(long j2, int i2, boolean z) {
        this.f15795a = i2;
        this.b = j2;
    }
}
