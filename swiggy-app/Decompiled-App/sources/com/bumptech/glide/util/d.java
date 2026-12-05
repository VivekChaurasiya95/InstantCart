package com.bumptech.glide.util;

import defpackage.w;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f15606a;
    public int b;

    public d(InputStream inputStream, long j2) {
        super(inputStream);
        this.f15606a = j2;
    }

    public final void a(int i2) throws IOException {
        int i3 = this.b;
        if (i2 >= 0) {
            this.b = i3 + i2;
            return;
        }
        long j2 = this.f15606a;
        if (j2 - ((long) i3) <= 0) {
            return;
        }
        StringBuilder sbS = w.s(j2, "Failed to read all expected data, expected: ", ", but read: ");
        sbS.append(this.b);
        throw new IOException(sbS.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.f15606a - ((long) this.b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i2;
        i2 = super.read();
        a(i2 >= 0 ? 1 : -1);
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i2, int i3) {
        int i4;
        i4 = super.read(bArr, i2, i3);
        a(i4);
        return i4;
    }
}
