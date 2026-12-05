package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes8.dex */
public final class UnsynchronizedBufferedInputStream extends UnsynchronizedFilterInputStream {
    protected volatile byte[] buffer;
    protected int count;
    protected int markLimit;
    protected int markPos;
    protected int pos;

    public static class Builder extends AbstractStreamBuilder<UnsynchronizedBufferedInputStream, Builder> {
        @Override // org.apache.commons.io.function.IOSupplier
        public UnsynchronizedBufferedInputStream get() throws IOException {
            return new UnsynchronizedBufferedInputStream(getInputStream(), getBufferSize());
        }
    }

    private UnsynchronizedBufferedInputStream(InputStream inputStream, int i2) {
        super(inputStream);
        this.markPos = -1;
        if (i2 > 0) {
            this.buffer = new byte[i2];
        } else {
            com.google.gson.internal.c.t("Size must be > 0");
            throw null;
        }
    }

    private int fillBuffer(InputStream inputStream, byte[] bArr) throws IOException {
        int i2 = this.markPos;
        if (i2 != -1) {
            int i3 = this.pos - i2;
            int i4 = this.markLimit;
            if (i3 < i4) {
                if (i2 == 0 && i4 > bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i4) {
                        i4 = length;
                    }
                    byte[] bArr2 = new byte[i4];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.buffer = bArr2;
                    bArr = bArr2;
                } else if (i2 > 0) {
                    System.arraycopy(bArr, i2, bArr, 0, bArr.length - i2);
                }
                int i5 = this.pos - this.markPos;
                this.pos = i5;
                this.markPos = 0;
                this.count = 0;
                int i6 = inputStream.read(bArr, i5, bArr.length - i5);
                int i7 = this.pos;
                if (i6 > 0) {
                    i7 += i6;
                }
                this.count = i7;
                return i6;
            }
        }
        int i8 = inputStream.read(bArr);
        if (i8 > 0) {
            this.markPos = -1;
            this.pos = 0;
            this.count = i8;
        }
        return i8;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.inputStream;
        if (this.buffer == null || inputStream == null) {
            kotlinx.io.a.B("Stream is closed");
            return 0;
        }
        return inputStream.available() + (this.count - this.pos);
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.buffer = null;
        InputStream inputStream = this.inputStream;
        this.inputStream = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public byte[] getBuffer() {
        return this.buffer;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public void mark(int i2) {
        this.markLimit = i2;
        this.markPos = this.pos;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4;
        int i5;
        byte[] bArr2 = this.buffer;
        if (bArr2 == null) {
            kotlinx.io.a.B("Stream is closed");
            return 0;
        }
        if (i2 > bArr.length - i3 || i2 < 0 || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i3 == 0) {
            return 0;
        }
        InputStream inputStream = this.inputStream;
        if (inputStream == null) {
            kotlinx.io.a.B("Stream is closed");
            return 0;
        }
        int i6 = this.pos;
        int i7 = this.count;
        if (i6 < i7) {
            int i8 = i7 - i6 >= i3 ? i3 : i7 - i6;
            System.arraycopy(bArr2, i6, bArr, i2, i8);
            this.pos += i8;
            if (i8 == i3 || inputStream.available() == 0) {
                return i8;
            }
            i2 += i8;
            i4 = i3 - i8;
        } else {
            i4 = i3;
        }
        while (true) {
            if (this.markPos == -1 && i4 >= bArr2.length) {
                i5 = inputStream.read(bArr, i2, i4);
                if (i5 == -1) {
                    if (i4 == i3) {
                        return -1;
                    }
                    return i3 - i4;
                }
            } else {
                if (fillBuffer(inputStream, bArr2) == -1) {
                    if (i4 == i3) {
                        return -1;
                    }
                    return i3 - i4;
                }
                if (bArr2 != this.buffer && (bArr2 = this.buffer) == null) {
                    kotlinx.io.a.B("Stream is closed");
                    return 0;
                }
                int i9 = this.count;
                int i10 = this.pos;
                i5 = i9 - i10 >= i4 ? i4 : i9 - i10;
                System.arraycopy(bArr2, i10, bArr, i2, i5);
                this.pos += i5;
            }
            i4 -= i5;
            if (i4 == 0) {
                return i3;
            }
            if (inputStream.available() == 0) {
                return i3 - i4;
            }
            i2 += i5;
        }
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        if (this.buffer == null) {
            kotlinx.io.a.B("Stream is closed");
            return;
        }
        int i2 = this.markPos;
        if (-1 != i2) {
            this.pos = i2;
        } else {
            kotlinx.io.a.B("Mark has been invalidated");
        }
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public long skip(long j2) throws IOException {
        byte[] bArr = this.buffer;
        InputStream inputStream = this.inputStream;
        if (bArr == null) {
            kotlinx.io.a.B("Stream is closed");
            return 0L;
        }
        if (j2 < 1) {
            return 0L;
        }
        if (inputStream == null) {
            kotlinx.io.a.B("Stream is closed");
            return 0L;
        }
        int i2 = this.count;
        int i3 = this.pos;
        if (i2 - i3 >= j2) {
            this.pos = i3 + ((int) j2);
            return j2;
        }
        int i4 = i2 - i3;
        this.pos = i2;
        if (this.markPos == -1 || j2 > this.markLimit) {
            long j3 = i4;
            return inputStream.skip(j2 - j3) + j3;
        }
        if (fillBuffer(inputStream, bArr) == -1) {
            return i4;
        }
        int i5 = this.count;
        int i6 = this.pos;
        if (i5 - i6 >= j2 - ((long) i4)) {
            this.pos = (((int) j2) - i4) + i6;
            return j2;
        }
        this.pos = i5;
        return (i5 - i6) + i4;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this.buffer;
        InputStream inputStream = this.inputStream;
        if (bArr != null && inputStream != null) {
            if (this.pos >= this.count && fillBuffer(inputStream, bArr) == -1) {
                return -1;
            }
            if (bArr != this.buffer && (bArr = this.buffer) == null) {
                kotlinx.io.a.B("Stream is closed");
                return 0;
            }
            int i2 = this.count;
            int i3 = this.pos;
            if (i2 - i3 <= 0) {
                return -1;
            }
            this.pos = i3 + 1;
            return bArr[i3] & 255;
        }
        kotlinx.io.a.B("Stream is closed");
        return 0;
    }
}
