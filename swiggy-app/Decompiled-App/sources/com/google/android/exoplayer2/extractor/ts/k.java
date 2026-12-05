package com.google.android.exoplayer2.extractor.ts;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f17626f = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17627a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f17630e;

    public final void a(int i2, byte[] bArr, int i3) {
        if (this.f17627a) {
            int i4 = i3 - i2;
            byte[] bArr2 = this.f17630e;
            int length = bArr2.length;
            int i5 = this.f17628c + i4;
            if (length < i5) {
                this.f17630e = Arrays.copyOf(bArr2, i5 * 2);
            }
            System.arraycopy(bArr, i2, this.f17630e, this.f17628c, i4);
            this.f17628c += i4;
        }
    }
}
