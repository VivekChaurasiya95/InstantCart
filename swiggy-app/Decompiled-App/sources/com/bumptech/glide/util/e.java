package com.bumptech.glide.util;

import com.bumptech.glide.load.resource.bitmap.v;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class e extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayDeque f15607c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f15608a;
    public IOException b;

    static {
        char[] cArr = n.f15618a;
        f15607c = new ArrayDeque(0);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f15608a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f15608a.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i2) {
        this.f15608a.mark(i2);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.f15608a.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.f15608a.read();
        } catch (IOException e2) {
            this.b = e2;
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.f15608a.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j2) throws IOException {
        try {
            return this.f15608a.skip(j2);
        } catch (IOException e2) {
            this.b = e2;
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.f15608a.read(bArr);
        } catch (IOException e2) {
            this.b = e2;
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        try {
            return this.f15608a.read(bArr, i2, i3);
        } catch (IOException e2) {
            this.b = e2;
            throw e2;
        }
    }
}
