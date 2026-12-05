package com.google.android.exoplayer2.upstream;

import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f19588a;
    public final m b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19590d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19591e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f19589c = new byte[1];

    public k(j jVar, m mVar) {
        this.f19588a = jVar;
        this.b = mVar;
    }

    public final void a() {
        if (this.f19590d) {
            return;
        }
        this.f19588a.u(this.b);
        this.f19590d = true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f19591e) {
            return;
        }
        this.f19588a.close();
        this.f19591e = true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        com.google.android.exoplayer2.util.c.i(!this.f19591e);
        a();
        int i4 = this.f19588a.read(bArr, i2, i3);
        if (i4 == -1) {
            return -1;
        }
        return i4;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f19589c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
