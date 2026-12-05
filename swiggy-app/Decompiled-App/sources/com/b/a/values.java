package com.b.a;

import defpackage.e;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes.dex */
public final class values extends FilterInputStream {
    private final int WAFConfiguration;
    private final byte[][] WAFToken;
    private final byte[] builder;
    private int getApplicationIntegrationURL;
    private int getApplicationIntegrationURLObject;
    private final int getMaxErrorTokenRefreshDelayMSec;
    private int getMaxRetryCount;
    private final int[] getMetricName;
    private int getTokenRefreshDelaySec;
    private final int[] getValue;
    private final byte[] isTokenNullOrEmpty;
    private final int toString;
    private static final byte[] valueOf = findFromException.b;
    private static final int[] findFromException = findFromException.f14972c;
    private static final int[] e1 = findFromException.f14973d;
    private static final int[] SDKError = findFromException.f14974e;
    private static final int[] values = findFromException.f14975f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private values(InputStream inputStream, int i2, byte[] bArr, byte[][] bArr2, byte b) {
        super(new BufferedInputStream(inputStream, 4096));
        int i3 = i2;
        int i4 = 4;
        this.getValue = new int[4];
        this.isTokenNullOrEmpty = new byte[16];
        this.builder = new byte[16];
        int i5 = 1;
        this.getTokenRefreshDelaySec = 1;
        this.getApplicationIntegrationURL = Integer.MAX_VALUE;
        this.getMaxRetryCount = 16;
        this.getApplicationIntegrationURLObject = 16;
        this.toString = i3;
        byte[] bArr3 = findFromException.f14971a;
        if (bArr.length != 16) {
            a.w();
            throw null;
        }
        int i6 = (i3 + 1) * 4;
        int[] iArr = new int[i6];
        int i7 = 0;
        int i8 = 0;
        while (i7 < i4) {
            int i9 = i8 + 3;
            int i10 = i4;
            int i11 = ((bArr[i8 + 2] & 255) << 8) | ((bArr[i8 + 1] & 255) << 16) | (bArr[i8] << 24);
            i8 += 4;
            iArr[i7] = i11 | (bArr[i9] & 255);
            i7++;
            i4 = i10;
        }
        int i12 = i4;
        int i13 = 0;
        int i14 = 0;
        while (i4 < i6) {
            int i15 = iArr[i4 - 1];
            if (i13 == 0) {
                i15 = ((((bArr3[(i15 >>> 16) & 255] << 24) | ((bArr3[(i15 >>> 8) & 255] & 255) << 16)) | ((bArr3[i15 & 255] & 255) << 8)) | (bArr3[i15 >>> 24] & 255)) ^ findFromException.f14976g[i14];
                i13 = i12;
                i14++;
            }
            iArr[i4] = i15 ^ iArr[i4 - 4];
            i4++;
            i13--;
        }
        if (bArr.length != 16) {
            a.w();
            throw null;
        }
        int[] iArr2 = new int[i6];
        int i16 = i3 * 4;
        iArr2[0] = iArr[i16];
        iArr2[1] = iArr[i16 + 1];
        iArr2[2] = iArr[i16 + 2];
        char c2 = 3;
        iArr2[3] = iArr[i16 + 3];
        int i17 = i16 - 4;
        int i18 = i12;
        while (i5 < i3) {
            int i19 = iArr[i17];
            int[] iArr3 = findFromException.f14972c;
            int i20 = iArr3[bArr3[i19 >>> 24] & 255];
            int[] iArr4 = findFromException.f14973d;
            char c3 = c2;
            int i21 = iArr4[bArr3[(i19 >>> 16) & 255] & 255] ^ i20;
            int[] iArr5 = findFromException.f14974e;
            int i22 = i21 ^ iArr5[bArr3[(i19 >>> 8) & 255] & 255];
            int[] iArr6 = findFromException.f14975f;
            iArr2[i18] = i22 ^ iArr6[bArr3[i19 & 255] & 255];
            int i23 = iArr[i17 + 1];
            iArr2[i18 + 1] = ((iArr3[bArr3[i23 >>> 24] & 255] ^ iArr4[bArr3[(i23 >>> 16) & 255] & 255]) ^ iArr5[bArr3[(i23 >>> 8) & 255] & 255]) ^ iArr6[bArr3[i23 & 255] & 255];
            int i24 = iArr[i17 + 2];
            int i25 = i18 + 3;
            iArr2[i18 + 2] = ((iArr4[bArr3[(i24 >>> 16) & 255] & 255] ^ iArr3[bArr3[i24 >>> 24] & 255]) ^ iArr5[bArr3[(i24 >>> 8) & 255] & 255]) ^ iArr6[bArr3[i24 & 255] & 255];
            int i26 = iArr[i17 + 3];
            i18 += 4;
            iArr2[i25] = iArr6[bArr3[i26 & 255] & 255] ^ ((iArr3[bArr3[i26 >>> 24] & 255] ^ iArr4[bArr3[(i26 >>> 16) & 255] & 255]) ^ iArr5[bArr3[(i26 >>> 8) & 255] & 255]);
            i17 -= 4;
            i5++;
            c2 = c3;
            i3 = i2;
        }
        iArr2[i18] = iArr[i17];
        iArr2[i18 + 1] = iArr[i17 + 1];
        iArr2[i18 + 2] = iArr[i17 + 2];
        iArr2[i18 + 3] = iArr[i17 + 3];
        this.getMetricName = iArr2;
        byte[][] bArr4 = new byte[bArr2.length][];
        for (int i27 = 0; i27 < bArr2.length; i27++) {
            bArr4[i27] = new byte[bArr2[i27].length];
            int i28 = 0;
            while (true) {
                byte[] bArr5 = bArr2[i27];
                if (i28 < bArr5.length) {
                    bArr4[i27][bArr5[i28]] = (byte) i28;
                    i28++;
                }
            }
        }
        this.WAFToken = bArr4;
        this.WAFConfiguration = 100;
        this.getMaxErrorTokenRefreshDelayMSec = 100;
    }

    private int valueOf() throws IOException {
        if (this.getApplicationIntegrationURL == Integer.MAX_VALUE) {
            this.getApplicationIntegrationURL = ((FilterInputStream) this).in.read();
        }
        if (this.getMaxRetryCount == 16) {
            byte[] bArr = this.isTokenNullOrEmpty;
            int i2 = this.getApplicationIntegrationURL;
            bArr[0] = (byte) i2;
            if (i2 < 0) {
                e.f("unexpected block size");
                return 0;
            }
            int i3 = 1;
            do {
                int i4 = ((FilterInputStream) this).in.read(this.isTokenNullOrEmpty, i3, 16 - i3);
                if (i4 <= 0) {
                    break;
                }
                i3 += i4;
            } while (i3 < 16);
            if (i3 < 16) {
                e.f("unexpected block size");
                return 0;
            }
            int i5 = this.WAFConfiguration;
            if (i5 == this.getMaxErrorTokenRefreshDelayMSec) {
                values(this.isTokenNullOrEmpty, this.builder);
            } else {
                int i6 = this.getTokenRefreshDelaySec;
                byte[] bArr2 = this.isTokenNullOrEmpty;
                if (i6 <= i5) {
                    values(bArr2, this.builder);
                } else {
                    System.arraycopy(bArr2, 0, this.builder, 0, bArr2.length);
                }
                int i7 = this.getTokenRefreshDelaySec;
                if (i7 < this.getMaxErrorTokenRefreshDelayMSec) {
                    this.getTokenRefreshDelaySec = i7 + 1;
                } else {
                    this.getTokenRefreshDelaySec = 1;
                }
            }
            int i8 = ((FilterInputStream) this).in.read();
            this.getApplicationIntegrationURL = i8;
            this.getMaxRetryCount = 0;
            this.getApplicationIntegrationURLObject = i8 < 0 ? 16 - (this.builder[15] & 255) : 16;
        }
        return this.getApplicationIntegrationURLObject;
    }

    private void values(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.getValue;
        char c2 = 1;
        char c3 = 2;
        char c4 = '\b';
        char c5 = 3;
        int i2 = (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        int[] iArr2 = this.getMetricName;
        iArr[0] = i2 ^ iArr2[0];
        char c6 = 5;
        char c7 = 6;
        iArr[1] = ((((bArr[4] << 24) | ((bArr[5] & 255) << 16)) | ((bArr[6] & 255) << 8)) | (bArr[7] & 255)) ^ iArr2[1];
        iArr[2] = ((bArr[11] & 255) | (((bArr[8] << 24) | ((bArr[9] & 255) << 16)) | ((bArr[10] & 255) << 8))) ^ iArr2[2];
        char c8 = 14;
        iArr[3] = (((((bArr[13] & 255) << 16) | (bArr[12] << 24)) | ((bArr[14] & 255) << 8)) | (bArr[15] & 255)) ^ iArr2[3];
        int i3 = 1;
        int i4 = 4;
        while (i3 < this.toString) {
            int[] iArr3 = findFromException;
            int[] iArr4 = this.getValue;
            char c9 = c2;
            byte[][] bArr3 = this.WAFToken;
            byte[] bArr4 = bArr3[0];
            int i5 = iArr3[iArr4[bArr4[0]] >>> 24];
            int[] iArr5 = e1;
            byte[] bArr5 = bArr3[c9];
            char c10 = c3;
            int i6 = i5 ^ iArr5[(iArr4[bArr5[0]] >>> 16) & 255];
            int[] iArr6 = SDKError;
            byte[] bArr6 = bArr3[c10];
            char c11 = c5;
            int i7 = i6 ^ iArr6[(iArr4[bArr6[0]] >>> 8) & 255];
            int[] iArr7 = values;
            byte[] bArr7 = bArr3[c11];
            char c12 = c4;
            int i8 = i7 ^ iArr7[iArr4[bArr7[0]] & 255];
            int[] iArr8 = this.getMetricName;
            int i9 = i8 ^ iArr8[i4];
            char c13 = c8;
            char c14 = c6;
            int i10 = (((iArr3[iArr4[bArr4[c9]] >>> 24] ^ iArr5[(iArr4[bArr5[c9]] >>> 16) & 255]) ^ iArr6[(iArr4[bArr6[c9]] >>> 8) & 255]) ^ iArr7[iArr4[bArr7[c9]] & 255]) ^ iArr8[i4 + 1];
            int i11 = (((iArr3[iArr4[bArr4[c10]] >>> 24] ^ iArr5[(iArr4[bArr5[c10]] >>> 16) & 255]) ^ iArr6[(iArr4[bArr6[c10]] >>> 8) & 255]) ^ iArr7[iArr4[bArr7[c10]] & 255]) ^ iArr8[i4 + 2];
            int i12 = (((iArr3[iArr4[bArr4[c11]] >>> 24] ^ iArr5[(iArr4[bArr5[c11]] >>> 16) & 255]) ^ iArr6[(iArr4[bArr6[c11]] >>> 8) & 255]) ^ iArr7[iArr4[bArr7[c11]] & 255]) ^ iArr8[i4 + 3];
            iArr4[0] = i9;
            iArr4[c9] = i10;
            iArr4[c10] = i11;
            iArr4[c11] = i12;
            i3++;
            i4 += 4;
            c2 = c9;
            c3 = c10;
            c5 = c11;
            c4 = c12;
            c6 = c14;
            c8 = c13;
            c7 = c7;
        }
        char c15 = c2;
        char c16 = c3;
        char c17 = c5;
        char c18 = c4;
        int[] iArr9 = this.getMetricName;
        int i13 = iArr9[i4];
        byte[] bArr8 = valueOf;
        int[] iArr10 = this.getValue;
        byte[][] bArr9 = this.WAFToken;
        byte[] bArr10 = bArr9[0];
        bArr2[0] = (byte) (bArr8[iArr10[bArr10[0]] >>> 24] ^ (i13 >>> 24));
        byte[] bArr11 = bArr9[c15];
        bArr2[c15] = (byte) (bArr8[(iArr10[bArr11[0]] >>> 16) & 255] ^ (i13 >>> 16));
        byte[] bArr12 = bArr9[c16];
        bArr2[c16] = (byte) (bArr8[(iArr10[bArr12[0]] >>> 8) & 255] ^ (i13 >>> 8));
        byte[] bArr13 = bArr9[c17];
        bArr2[c17] = (byte) (i13 ^ bArr8[iArr10[bArr13[0]] & 255]);
        int i14 = iArr9[i4 + 1];
        bArr2[4] = (byte) (bArr8[iArr10[bArr10[c15]] >>> 24] ^ (i14 >>> 24));
        bArr2[c6] = (byte) (bArr8[(iArr10[bArr11[c15]] >>> 16) & 255] ^ (i14 >>> 16));
        bArr2[c7] = (byte) (bArr8[(iArr10[bArr12[c15]] >>> 8) & 255] ^ (i14 >>> 8));
        bArr2[7] = (byte) (i14 ^ bArr8[iArr10[bArr13[c15]] & 255]);
        int i15 = iArr9[i4 + 2];
        bArr2[c18] = (byte) (bArr8[iArr10[bArr10[c16]] >>> 24] ^ (i15 >>> 24));
        bArr2[9] = (byte) (bArr8[(iArr10[bArr11[c16]] >>> 16) & 255] ^ (i15 >>> 16));
        bArr2[10] = (byte) (bArr8[(iArr10[bArr12[c16]] >>> 8) & 255] ^ (i15 >>> 8));
        bArr2[11] = (byte) (i15 ^ bArr8[iArr10[bArr13[c16]] & 255]);
        int i16 = iArr9[i4 + 3];
        bArr2[12] = (byte) (bArr8[iArr10[bArr10[c17]] >>> 24] ^ (i16 >>> 24));
        bArr2[13] = (byte) (bArr8[(iArr10[bArr11[c17]] >>> 16) & 255] ^ (i16 >>> 16));
        bArr2[c8] = (byte) (bArr8[(iArr10[bArr12[c17]] >>> 8) & 255] ^ (i16 >>> 8));
        bArr2[15] = (byte) (bArr8[iArr10[bArr13[c17]] & 255] ^ i16);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        valueOf();
        return this.getApplicationIntegrationURLObject - this.getMaxRetryCount;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i2) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = i2 + i3;
        for (int i5 = i2; i5 < i4; i5++) {
            valueOf();
            int i6 = this.getMaxRetryCount;
            if (i6 >= this.getApplicationIntegrationURLObject) {
                if (i5 == i2) {
                    return -1;
                }
                return i3 - (i4 - i5);
            }
            byte[] bArr2 = this.builder;
            this.getMaxRetryCount = i6 + 1;
            bArr[i5] = bArr2[i6];
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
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
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        valueOf();
        int i2 = this.getMaxRetryCount;
        if (i2 >= this.getApplicationIntegrationURLObject) {
            return -1;
        }
        byte[] bArr = this.builder;
        this.getMaxRetryCount = i2 + 1;
        return bArr[i2] & 255;
    }

    public values(InputStream inputStream, int i2, byte[] bArr, byte[][] bArr2) {
        this(inputStream, i2, bArr, bArr2, (byte) 0);
    }
}
