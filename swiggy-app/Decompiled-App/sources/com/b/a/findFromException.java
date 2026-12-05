package com.b.a;

/* JADX INFO: loaded from: classes.dex */
public final class findFromException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f14971a = new byte[256];
    public static final byte[] b = new byte[256];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f14972c = new int[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f14973d = new int[256];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f14974e = new int[256];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f14975f = new int[256];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f14976g = new int[10];

    static {
        byte[] bArr;
        int i2;
        byte b2 = 1;
        byte b3 = 1;
        do {
            b2 = (byte) (((b2 & 128) != 0 ? 27 : 0) ^ ((b2 << 1) ^ b2));
            byte b4 = (byte) (b3 ^ (b3 << 1));
            byte b5 = (byte) (b4 ^ (b4 << 2));
            byte b6 = (byte) (b5 ^ (b5 << 4));
            b3 = (byte) (b6 ^ ((b6 & 128) != 0 ? (byte) 9 : (byte) 0));
            bArr = f14971a;
            i2 = b2 & 255;
            int i3 = b3 & 255;
            bArr[i2] = (byte) (((((b3 ^ 99) ^ ((i3 << 1) | (i3 >> 7))) ^ ((i3 << 2) | (i3 >> 6))) ^ ((i3 << 3) | (i3 >> 5))) ^ ((i3 >> 4) | (i3 << 4)));
        } while (i2 != 1);
        bArr[0] = 99;
        for (int i4 = 0; i4 < 256; i4++) {
            int i5 = f14971a[i4] & 255;
            b[i5] = (byte) i4;
            int i6 = i4 << 1;
            if (i6 >= 256) {
                i6 ^= 283;
            }
            int i7 = i6 << 1;
            if (i7 >= 256) {
                i7 ^= 283;
            }
            int i8 = i7 << 1;
            if (i8 >= 256) {
                i8 ^= 283;
            }
            int i9 = i8 ^ i4;
            int i10 = ((i6 ^ (i7 ^ i8)) << 24) | (i9 << 16) | ((i9 ^ i7) << 8) | (i9 ^ i6);
            f14972c[i5] = i10;
            f14973d[i5] = (i10 >>> 8) | (i10 << 24);
            f14974e[i5] = (i10 >>> 16) | (i10 << 16);
            f14975f[i5] = (i10 << 8) | (i10 >>> 24);
        }
        f14976g[0] = 16777216;
        int i11 = 1;
        for (int i12 = 1; i12 < 10; i12++) {
            i11 <<= 1;
            if (i11 >= 256) {
                i11 ^= 283;
            }
            f14976g[i12] = i11 << 24;
        }
    }

    public static byte[][] values(int i2) {
        byte[][] bArr = new byte[4][];
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = i2 >>> (i3 << 3);
            bArr[i3] = new byte[]{(byte) (i4 & 3), (byte) ((i4 >> 2) & 3), (byte) ((i4 >> 4) & 3), (byte) ((i4 >> 6) & 3)};
        }
        return bArr;
    }
}
