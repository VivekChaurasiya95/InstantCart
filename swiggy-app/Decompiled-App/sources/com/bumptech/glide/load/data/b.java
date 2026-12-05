package com.bumptech.glide.load.data;

import com.newrelic.agent.android.util.Streams;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileOutputStream f15109a;
    public byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.h f15110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15111d;

    public b(FileOutputStream fileOutputStream, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        this.f15109a = fileOutputStream;
        this.f15110c = hVar;
        this.b = (byte[]) hVar.c(Streams.DEFAULT_BUFFER_SIZE, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.f15109a;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.b;
            if (bArr != null) {
                this.f15110c.g(bArr);
                this.b = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i2 = this.f15111d;
        FileOutputStream fileOutputStream = this.f15109a;
        if (i2 > 0) {
            fileOutputStream.write(this.b, 0, i2);
            this.f15111d = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        do {
            int i5 = i3 - i4;
            int i6 = i2 + i4;
            int i7 = this.f15111d;
            FileOutputStream fileOutputStream = this.f15109a;
            if (i7 == 0 && i5 >= this.b.length) {
                fileOutputStream.write(bArr, i6, i5);
                return;
            }
            int iMin = Math.min(i5, this.b.length - i7);
            System.arraycopy(bArr, i6, this.b, this.f15111d, iMin);
            int i8 = this.f15111d + iMin;
            this.f15111d = i8;
            i4 += iMin;
            byte[] bArr2 = this.b;
            if (i8 == bArr2.length && i8 > 0) {
                fileOutputStream.write(bArr2, 0, i8);
                this.f15111d = 0;
            }
        } while (i4 < i3);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(int i2) throws IOException {
        byte[] bArr = this.b;
        int i3 = this.f15111d;
        int i4 = i3 + 1;
        this.f15111d = i4;
        bArr[i3] = (byte) i2;
        if (i4 != bArr.length || i4 <= 0) {
            return;
        }
        this.f15109a.write(bArr, 0, i4);
        this.f15111d = 0;
    }
}
