package org.apache.commons.io.input;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class BoundedInputStream extends FilterInputStream {
    private long count;
    private long mark;
    private final long maxCount;
    private boolean propagateClose;

    public BoundedInputStream(InputStream inputStream, long j2) {
        super(inputStream);
        this.mark = -1L;
        this.propagateClose = true;
        this.maxCount = j2;
    }

    private boolean isMaxLength() {
        long j2 = this.maxCount;
        return j2 >= 0 && this.count >= j2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        if (!isMaxLength()) {
            return ((FilterInputStream) this).in.available();
        }
        onMaxLength(this.maxCount, this.count);
        return 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.propagateClose) {
            ((FilterInputStream) this).in.close();
        }
    }

    public long getCount() {
        return this.count;
    }

    public long getMaxLength() {
        return this.maxCount;
    }

    public boolean isPropagateClose() {
        return this.propagateClose;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i2) {
        ((FilterInputStream) this).in.mark(i2);
        this.mark = this.count;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    public void onMaxLength(long j2, long j3) throws IOException {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        boolean zIsMaxLength = isMaxLength();
        long j2 = this.maxCount;
        if (zIsMaxLength) {
            onMaxLength(j2, this.count);
            return -1;
        }
        int i4 = ((FilterInputStream) this).in.read(bArr, i2, (int) (j2 >= 0 ? Math.min(i3, j2 - this.count) : i3));
        if (i4 == -1) {
            return -1;
        }
        this.count += (long) i4;
        return i4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        ((FilterInputStream) this).in.reset();
        this.count = this.mark;
    }

    public void setPropagateClose(boolean z) {
        this.propagateClose = z;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j2) throws IOException {
        long j3 = this.maxCount;
        if (j3 >= 0) {
            j2 = Math.min(j2, j3 - this.count);
        }
        long jSkip = ((FilterInputStream) this).in.skip(j2);
        this.count += jSkip;
        return jSkip;
    }

    public String toString() {
        return ((FilterInputStream) this).in.toString();
    }

    public BoundedInputStream(InputStream inputStream) {
        this(inputStream, -1L);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (isMaxLength()) {
            onMaxLength(this.maxCount, this.count);
            return -1;
        }
        int i2 = ((FilterInputStream) this).in.read();
        this.count++;
        return i2;
    }
}
