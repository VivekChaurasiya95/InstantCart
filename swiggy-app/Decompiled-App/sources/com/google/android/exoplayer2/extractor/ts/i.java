package com.google.android.exoplayer2.extractor.ts;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f17610e = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17611a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f17613d;

    public final void a(int i2, byte[] bArr, int i3) {
        if (this.f17611a) {
            int i4 = i3 - i2;
            byte[] bArr2 = this.f17613d;
            int length = bArr2.length;
            int i5 = this.b + i4;
            if (length < i5) {
                this.f17613d = Arrays.copyOf(bArr2, i5 * 2);
            }
            System.arraycopy(bArr, i2, this.f17613d, this.b, i4);
            this.b += i4;
        }
    }
}
