package com.google.android.exoplayer2.extractor.ts;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17732a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f17734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17735e;

    public u(int i2) {
        this.f17732a = i2;
        byte[] bArr = new byte[131];
        this.f17734d = bArr;
        bArr[2] = 1;
    }

    public final void a(int i2, byte[] bArr, int i3) {
        if (this.b) {
            int i4 = i3 - i2;
            byte[] bArr2 = this.f17734d;
            int length = bArr2.length;
            int i5 = this.f17735e + i4;
            if (length < i5) {
                this.f17734d = Arrays.copyOf(bArr2, i5 * 2);
            }
            System.arraycopy(bArr, i2, this.f17734d, this.f17735e, i4);
            this.f17735e += i4;
        }
    }

    public final boolean b(int i2) {
        if (!this.b) {
            return false;
        }
        this.f17735e -= i2;
        this.b = false;
        this.f17733c = true;
        return true;
    }

    public final void c() {
        this.b = false;
        this.f17733c = false;
    }

    public final void d(int i2) {
        com.google.android.exoplayer2.util.c.i(!this.b);
        boolean z = i2 == this.f17732a;
        this.b = z;
        if (z) {
            this.f17735e = 3;
            this.f17733c = false;
        }
    }
}
