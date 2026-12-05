package org.apache.xml.security.utils;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class UnsyncBufferedOutputStream extends OutputStream {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ThreadLocal f89225d = new ThreadLocal() { // from class: org.apache.xml.security.utils.UnsyncBufferedOutputStream.1
        @Override // java.lang.ThreadLocal
        public synchronized Object initialValue() {
            return new byte[8192];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final OutputStream f89226a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f89227c = 0;
    final byte[] b = (byte[]) f89225d.get();

    public UnsyncBufferedOutputStream(OutputStream outputStream) {
        this.f89226a = outputStream;
    }

    private final void a() throws IOException {
        int i2 = this.f89227c;
        if (i2 > 0) {
            this.f89226a.write(this.b, 0, i2);
        }
        this.f89227c = 0;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f89226a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.f89227c + i3;
        if (i4 > 8192) {
            a();
            if (i3 > 8192) {
                this.f89226a.write(bArr, i2, i3);
                return;
            }
            i4 = i3;
        }
        System.arraycopy(bArr, i2, this.b, this.f89227c, i3);
        this.f89227c = i4;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i2) throws IOException {
        if (this.f89227c >= 8192) {
            a();
        }
        byte[] bArr = this.b;
        int i3 = this.f89227c;
        this.f89227c = i3 + 1;
        bArr[i3] = (byte) i2;
    }
}
