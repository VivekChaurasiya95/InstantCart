package com.bumptech.glide.load.resource.bitmap;

import com.newrelic.agent.android.util.Streams;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class v extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile byte[] f15441a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.h f15445f;

    public v(InputStream inputStream, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        super(inputStream);
        this.f15443d = -1;
        this.f15445f = hVar;
        this.f15441a = (byte[]) hVar.c(Streams.DEFAULT_BUFFER_SIZE, byte[].class);
    }

    public static void e() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i2 = this.f15443d;
        if (i2 != -1) {
            int i3 = this.f15444e - i2;
            int i4 = this.f15442c;
            if (i3 < i4) {
                if (i2 == 0 && i4 > bArr.length && this.b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i4) {
                        i4 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f15445f.c(i4, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f15441a = bArr2;
                    this.f15445f.g(bArr);
                    bArr = bArr2;
                } else if (i2 > 0) {
                    System.arraycopy(bArr, i2, bArr, 0, bArr.length - i2);
                }
                int i5 = this.f15444e - this.f15443d;
                this.f15444e = i5;
                this.f15443d = 0;
                this.b = 0;
                int i6 = inputStream.read(bArr, i5, bArr.length - i5);
                int i7 = this.f15444e;
                if (i6 > 0) {
                    i7 += i6;
                }
                this.b = i7;
                return i6;
            }
        }
        int i8 = inputStream.read(bArr);
        if (i8 > 0) {
            this.f15443d = -1;
            this.f15444e = 0;
            this.b = i8;
        }
        return i8;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f15441a == null || inputStream == null) {
            e();
            throw null;
        }
        return (this.b - this.f15444e) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f15441a != null) {
            this.f15445f.g(this.f15441a);
            this.f15441a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final synchronized void d() {
        if (this.f15441a != null) {
            this.f15445f.g(this.f15441a);
            this.f15441a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i2) {
        this.f15442c = Math.max(this.f15442c, i2);
        this.f15443d = this.f15444e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        byte[] bArr2 = this.f15441a;
        if (bArr2 == null) {
            e();
            throw null;
        }
        if (i3 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            e();
            throw null;
        }
        int i6 = this.f15444e;
        int i7 = this.b;
        if (i6 < i7) {
            int i8 = i7 - i6;
            if (i8 >= i3) {
                i8 = i3;
            }
            System.arraycopy(bArr2, i6, bArr, i2, i8);
            this.f15444e += i8;
            if (i8 == i3 || inputStream.available() == 0) {
                return i8;
            }
            i2 += i8;
            i4 = i3 - i8;
        } else {
            i4 = i3;
        }
        while (true) {
            if (this.f15443d == -1 && i4 >= bArr2.length) {
                i5 = inputStream.read(bArr, i2, i4);
                if (i5 == -1) {
                    return i4 != i3 ? i3 - i4 : -1;
                }
            } else {
                if (a(inputStream, bArr2) == -1) {
                    return i4 != i3 ? i3 - i4 : -1;
                }
                if (bArr2 != this.f15441a && (bArr2 = this.f15441a) == null) {
                    e();
                    throw null;
                }
                int i9 = this.b;
                int i10 = this.f15444e;
                i5 = i9 - i10;
                if (i5 >= i4) {
                    i5 = i4;
                }
                System.arraycopy(bArr2, i10, bArr, i2, i5);
                this.f15444e += i5;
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

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (this.f15441a == null) {
            throw new IOException("Stream is closed");
        }
        int i2 = this.f15443d;
        if (-1 == i2) {
            final String str = "Mark has been invalidated, pos: " + this.f15444e + " markLimit: " + this.f15442c;
            throw new IOException(str) { // from class: com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream$InvalidMarkException
                private static final long serialVersionUID = -4338378848813561757L;
            };
        }
        this.f15444e = i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j2) {
        if (j2 < 1) {
            return 0L;
        }
        byte[] bArr = this.f15441a;
        if (bArr == null) {
            e();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            e();
            throw null;
        }
        int i2 = this.b;
        int i3 = this.f15444e;
        if (i2 - i3 >= j2) {
            this.f15444e = (int) (((long) i3) + j2);
            return j2;
        }
        long j3 = ((long) i2) - ((long) i3);
        this.f15444e = i2;
        if (this.f15443d == -1 || j2 > this.f15442c) {
            long jSkip = inputStream.skip(j2 - j3);
            if (jSkip > 0) {
                this.f15443d = -1;
            }
            return j3 + jSkip;
        }
        if (a(inputStream, bArr) == -1) {
            return j3;
        }
        int i4 = this.b;
        int i5 = this.f15444e;
        if (i4 - i5 >= j2 - j3) {
            this.f15444e = (int) ((((long) i5) + j2) - j3);
            return j2;
        }
        long j4 = (j3 + ((long) i4)) - ((long) i5);
        this.f15444e = i4;
        return j4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        byte[] bArr = this.f15441a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr != null && inputStream != null) {
            if (this.f15444e >= this.b && a(inputStream, bArr) == -1) {
                return -1;
            }
            if (bArr != this.f15441a && (bArr = this.f15441a) == null) {
                e();
                throw null;
            }
            int i2 = this.b;
            int i3 = this.f15444e;
            if (i2 - i3 <= 0) {
                return -1;
            }
            this.f15444e = i3 + 1;
            return bArr[i3] & 255;
        }
        e();
        throw null;
    }
}
