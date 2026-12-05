package com.b.a;

import com.google.android.gms.dynamite.f;
import defpackage.e;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class SDKError extends FilterInputStream {
    private final int SDKError;
    private long[] WAFToken;
    private int e1;
    private final int findFromException;
    private int getMetricName;
    private int getTokenRefreshDelaySec;
    private int getValue;
    private byte[] isTokenNullOrEmpty;
    private short toString;
    private long[] valueOf;
    private final int values;

    private SDKError(InputStream inputStream, int i2, int i3, short s, int i4, int i5, byte b) throws IOException {
        super(new BufferedInputStream(inputStream, 4096));
        this.e1 = 1;
        this.getValue = Integer.MAX_VALUE;
        int iMin = Math.min(Math.max((int) s, 4), 8);
        this.findFromException = iMin;
        this.isTokenNullOrEmpty = new byte[iMin];
        this.valueOf = new long[4];
        this.WAFToken = new long[4];
        this.getMetricName = iMin;
        this.getTokenRefreshDelaySec = iMin;
        this.valueOf = f.J0(i2 ^ i5, iMin ^ i5);
        this.WAFToken = f.J0(i3 ^ i5, i4 ^ i5);
        this.values = 100;
        this.SDKError = 100;
    }

    private void valueOf() {
        long[] jArr = this.valueOf;
        long[] jArr2 = this.WAFToken;
        short s = this.toString;
        long j2 = jArr[s % 4] * 2147483085;
        long j3 = jArr2[(s + 2) % 4];
        int i2 = (s + 3) % 4;
        jArr2[i2] = ((jArr[i2] * 2147483085) + j3) / 2147483647L;
        jArr[i2] = (j2 + j3) % 2147483647L;
        for (int i3 = 0; i3 < this.findFromException; i3++) {
            byte[] bArr = this.isTokenNullOrEmpty;
            bArr[i3] = (byte) (((long) bArr[i3]) ^ ((this.valueOf[this.toString] >> (i3 << 3)) & 255));
        }
        this.toString = (short) ((this.toString + 1) % 4);
    }

    private int values() throws IOException {
        if (this.getValue == Integer.MAX_VALUE) {
            this.getValue = ((FilterInputStream) this).in.read();
        }
        if (this.getMetricName == this.findFromException) {
            byte[] bArr = this.isTokenNullOrEmpty;
            int i2 = this.getValue;
            bArr[0] = (byte) i2;
            if (i2 < 0) {
                e.f("unexpected block size");
                return 0;
            }
            int i3 = 1;
            do {
                int i4 = ((FilterInputStream) this).in.read(this.isTokenNullOrEmpty, i3, this.findFromException - i3);
                if (i4 <= 0) {
                    break;
                }
                i3 += i4;
            } while (i3 < this.findFromException);
            if (i3 < this.findFromException) {
                e.f("unexpected block size");
                return 0;
            }
            int i5 = this.values;
            if (i5 == this.SDKError) {
                valueOf();
            } else {
                if (this.e1 <= i5) {
                    valueOf();
                }
                int i6 = this.e1;
                if (i6 < this.SDKError) {
                    this.e1 = i6 + 1;
                } else {
                    this.e1 = 1;
                }
            }
            int i7 = ((FilterInputStream) this).in.read();
            this.getValue = i7;
            this.getMetricName = 0;
            int i8 = this.findFromException;
            if (i7 < 0) {
                i8 -= this.isTokenNullOrEmpty[i8 - 1] & 255;
            }
            this.getTokenRefreshDelaySec = i8;
        }
        return this.getTokenRefreshDelaySec;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        values();
        return this.getTokenRefreshDelaySec - this.getMetricName;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = i2 + i3;
        for (int i5 = i2; i5 < i4; i5++) {
            values();
            int i6 = this.getMetricName;
            if (i6 >= this.getTokenRefreshDelaySec) {
                if (i5 == i2) {
                    return -1;
                }
                return i3 - (i4 - i5);
            }
            byte[] bArr2 = this.isTokenNullOrEmpty;
            this.getMetricName = i6 + 1;
            bArr[i5] = bArr2[i6];
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j2) throws IOException {
        long j3 = 0;
        while (j3 < j2 && read() != -1) {
            j3++;
        }
        return j3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        values();
        int i2 = this.getMetricName;
        if (i2 >= this.getTokenRefreshDelaySec) {
            return -1;
        }
        byte[] bArr = this.isTokenNullOrEmpty;
        this.getMetricName = i2 + 1;
        return bArr[i2] & 255;
    }

    public SDKError(InputStream inputStream, int i2, int i3, short s, int i4, int i5) throws IOException {
        this(inputStream, i2, i3, s, i4, i5, (byte) 0);
    }
}
