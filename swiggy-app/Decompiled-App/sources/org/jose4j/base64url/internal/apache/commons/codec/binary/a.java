package org.jose4j.base64url.internal.apache.commons.codec.binary;

import com.facebook.appevents.h;
import com.google.gson.internal.c;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f90150f = {13, 10};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f90151g = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f90152h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f90153i = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f90154a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f90155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f90156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f90157e;

    public a(int i2, boolean z, byte[] bArr) {
        this.f90154a = (i2 <= 0 || (bArr == null ? 0 : bArr.length) <= 0) ? 0 : (i2 / 4) * 4;
        if (bArr != null) {
            for (byte b : bArr) {
                if (61 == b || (b >= 0 && b < 123 && f90153i[b] != -1)) {
                    c.t(w.D("lineSeparator must not contain base64 characters: [", org.jose4j.lang.a.e("UTF-8", bArr), "]"));
                    throw null;
                }
            }
            if (i2 > 0) {
                this.f90157e = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.f90155c = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.f90157e = 4;
                this.f90155c = null;
            }
        } else {
            this.f90157e = 4;
            this.f90155c = null;
        }
        this.f90156d = this.f90157e - 1;
        this.b = z ? f90152h : f90151g;
    }

    public static byte[] e(int i2, b bVar) {
        byte[] bArr = (byte[]) bVar.f90164h;
        if (bArr != null && bArr.length >= bVar.f90159c + i2) {
            return bArr;
        }
        if (bArr == null) {
            bVar.f90164h = new byte[8192];
            bVar.f90159c = 0;
            bVar.f90160d = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bVar.f90164h = bArr2;
        }
        return (byte[]) bVar.f90164h;
    }

    public static void f(byte[] bArr, int i2, b bVar) {
        if (((byte[]) bVar.f90164h) != null) {
            int iMin = Math.min(bVar.f90159c - bVar.f90160d, i2);
            System.arraycopy((byte[]) bVar.f90164h, bVar.f90160d, bArr, 0, iMin);
            int i3 = bVar.f90160d + iMin;
            bVar.f90160d = i3;
            if (i3 >= bVar.f90159c) {
                bVar.f90164h = null;
            }
        }
    }

    public final void a(byte[] bArr, int i2, b bVar) {
        int i3;
        byte b;
        if (bVar.f90162f) {
            return;
        }
        if (i2 < 0) {
            bVar.f90162f = true;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i3 = this.f90156d;
            if (i4 >= i2) {
                break;
            }
            byte[] bArrE = e(i3, bVar);
            int i6 = i5 + 1;
            byte b2 = bArr[i5];
            if (b2 == 61) {
                bVar.f90162f = true;
                break;
            }
            if (b2 >= 0 && b2 < 123 && (b = f90153i[b2]) >= 0) {
                int i7 = (bVar.f90163g + 1) % 4;
                bVar.f90163g = i7;
                int i8 = (bVar.b << 6) + b;
                bVar.b = i8;
                if (i7 == 0) {
                    int i9 = bVar.f90159c;
                    int i10 = i9 + 1;
                    bVar.f90159c = i10;
                    bArrE[i9] = (byte) ((i8 >> 16) & 255);
                    int i11 = i9 + 2;
                    bVar.f90159c = i11;
                    bArrE[i10] = (byte) ((i8 >> 8) & 255);
                    bVar.f90159c = i9 + 3;
                    bArrE[i11] = (byte) (i8 & 255);
                }
            }
            i4++;
            i5 = i6;
        }
        if (!bVar.f90162f || bVar.f90163g == 0) {
            return;
        }
        byte[] bArrE2 = e(i3, bVar);
        int i12 = bVar.f90163g;
        if (i12 != 1) {
            if (i12 == 2) {
                int i13 = bVar.b >> 4;
                bVar.b = i13;
                int i14 = bVar.f90159c;
                bVar.f90159c = i14 + 1;
                bArrE2[i14] = (byte) (i13 & 255);
                return;
            }
            if (i12 != 3) {
                h.e(bVar.f90163g, "Impossible modulus ");
                return;
            }
            int i15 = bVar.b;
            int i16 = i15 >> 2;
            bVar.b = i16;
            int i17 = bVar.f90159c;
            int i18 = i17 + 1;
            bVar.f90159c = i18;
            bArrE2[i17] = (byte) ((i15 >> 10) & 255);
            bVar.f90159c = i17 + 2;
            bArrE2[i18] = (byte) (i16 & 255);
        }
    }

    public final byte[] b(String str) {
        byte[] bArrD = org.jose4j.lang.a.d(str, "UTF-8");
        if (bArrD == null || bArrD.length == 0) {
            return bArrD;
        }
        b bVar = new b(0);
        a(bArrD, bArrD.length, bVar);
        a(bArrD, -1, bVar);
        int i2 = bVar.f90159c;
        byte[] bArr = new byte[i2];
        f(bArr, i2, bVar);
        return bArr;
    }

    public final void c(byte[] bArr, int i2, b bVar) {
        if (bVar.f90162f) {
            return;
        }
        int i3 = this.f90157e;
        byte[] bArr2 = this.b;
        int i4 = this.f90154a;
        byte[] bArr3 = this.f90155c;
        if (i2 >= 0) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < i2) {
                byte[] bArrE = e(i3, bVar);
                int i7 = (bVar.f90163g + 1) % 3;
                bVar.f90163g = i7;
                int i8 = i6 + 1;
                int i9 = bArr[i6];
                if (i9 < 0) {
                    i9 += 256;
                }
                int i10 = (bVar.b << 8) + i9;
                bVar.b = i10;
                if (i7 == 0) {
                    int i11 = bVar.f90159c;
                    int i12 = i11 + 1;
                    bVar.f90159c = i12;
                    bArrE[i11] = bArr2[(i10 >> 18) & 63];
                    int i13 = i11 + 2;
                    bVar.f90159c = i13;
                    bArrE[i12] = bArr2[(i10 >> 12) & 63];
                    int i14 = i11 + 3;
                    bVar.f90159c = i14;
                    bArrE[i13] = bArr2[(i10 >> 6) & 63];
                    int i15 = i11 + 4;
                    bVar.f90159c = i15;
                    bArrE[i14] = bArr2[i10 & 63];
                    int i16 = bVar.f90161e + 4;
                    bVar.f90161e = i16;
                    if (i4 > 0 && i4 <= i16) {
                        System.arraycopy(bArr3, 0, bArrE, i15, bArr3.length);
                        bVar.f90159c += bArr3.length;
                        bVar.f90161e = 0;
                    }
                }
                i5++;
                i6 = i8;
            }
            return;
        }
        bVar.f90162f = true;
        if (bVar.f90163g == 0 && i4 == 0) {
            return;
        }
        byte[] bArrE2 = e(i3, bVar);
        int i17 = bVar.f90159c;
        int i18 = bVar.f90163g;
        if (i18 != 0) {
            byte[] bArr4 = f90151g;
            if (i18 == 1) {
                int i19 = i17 + 1;
                bVar.f90159c = i19;
                int i20 = bVar.b;
                bArrE2[i17] = bArr2[(i20 >> 2) & 63];
                int i21 = i17 + 2;
                bVar.f90159c = i21;
                bArrE2[i19] = bArr2[(i20 << 4) & 63];
                if (bArr2 == bArr4) {
                    int i22 = i17 + 3;
                    bVar.f90159c = i22;
                    bArrE2[i21] = 61;
                    bVar.f90159c = i17 + 4;
                    bArrE2[i22] = 61;
                }
            } else {
                if (i18 != 2) {
                    h.e(bVar.f90163g, "Impossible modulus ");
                    return;
                }
                int i23 = i17 + 1;
                bVar.f90159c = i23;
                int i24 = bVar.b;
                bArrE2[i17] = bArr2[(i24 >> 10) & 63];
                int i25 = i17 + 2;
                bVar.f90159c = i25;
                bArrE2[i23] = bArr2[(i24 >> 4) & 63];
                int i26 = i17 + 3;
                bVar.f90159c = i26;
                bArrE2[i25] = bArr2[(i24 << 2) & 63];
                if (bArr2 == bArr4) {
                    bVar.f90159c = i17 + 4;
                    bArrE2[i26] = 61;
                }
            }
        }
        int i27 = bVar.f90161e;
        int i28 = bVar.f90159c;
        int i29 = (i28 - i17) + i27;
        bVar.f90161e = i29;
        if (i4 <= 0 || i29 <= 0) {
            return;
        }
        System.arraycopy(bArr3, 0, bArrE2, i28, bArr3.length);
        bVar.f90159c += bArr3.length;
    }

    public final String d(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            b bVar = new b(0);
            c(bArr, bArr.length, bVar);
            c(bArr, -1, bVar);
            int i2 = bVar.f90159c - bVar.f90160d;
            bArr = new byte[i2];
            f(bArr, i2, bVar);
        }
        return org.jose4j.lang.a.e("UTF-8", bArr);
    }
}
