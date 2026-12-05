package com.google.android.exoplayer2.audio;

import androidx.appcompat.widget.a1;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f16942a = {1, 2, 3, 6};
    public static final int[] b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f16943c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f16944d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f16945e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f16946f = {69, 87, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f16947g = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f16948h = {44100, 48000, 32000};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f16949i = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f16950j = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f16951k = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f16952l = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f16953m = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static int a(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || i4 >= 19) {
            return -1;
        }
        int i5 = b[i2];
        if (i5 == 44100) {
            return ((i3 % 2) + f16946f[i4]) * 2;
        }
        int i6 = f16945e[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }

    public static int b(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = f16948h[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? f16949i[i5 - 1] : f16950j[i5 - 1]) * 12) / i8) + i9) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? f16951k[i5 - 1] : f16952l[i5 - 1];
        } else {
            i7 = f16953m[i5 - 1];
        }
        if (i3 == 3) {
            return a1.d(i7, 144, i8, i9);
        }
        return a1.d(i4 == 1 ? 72 : 144, i7, i8, i9);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0182  */
    public static b c(com.google.android.exoplayer2.extractor.x xVar) {
        int iA;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iG = xVar.g();
        xVar.r(40);
        boolean z = xVar.i(5) > 10;
        xVar.o(iG);
        int[] iArr = f16944d;
        int[] iArr2 = b;
        int i12 = -1;
        if (z) {
            xVar.r(16);
            int i13 = xVar.i(2);
            if (i13 == 0) {
                i12 = 0;
            } else if (i13 == 1) {
                i12 = 1;
            } else if (i13 == 2) {
                i12 = 2;
            }
            xVar.r(3);
            iA = (xVar.i(11) + 1) * 2;
            int i14 = xVar.i(2);
            if (i14 == 3) {
                i5 = f16943c[xVar.i(2)];
                i6 = 3;
                i7 = 6;
            } else {
                i6 = xVar.i(2);
                int i15 = f16942a[i6];
                i5 = iArr2[i14];
                i7 = i15;
            }
            i4 = i7 * 256;
            int i16 = xVar.i(3);
            boolean zH = xVar.h();
            i3 = iArr[i16] + (zH ? 1 : 0);
            xVar.r(10);
            if (xVar.h()) {
                xVar.r(8);
            }
            if (i16 == 0) {
                xVar.r(5);
                if (xVar.h()) {
                    xVar.r(8);
                }
            }
            if (i12 == 1 && xVar.h()) {
                xVar.r(16);
            }
            if (xVar.h()) {
                if (i16 > 2) {
                    xVar.r(2);
                }
                if ((i16 & 1) == 0 || i16 <= 2) {
                    i9 = 6;
                } else {
                    i9 = 6;
                    xVar.r(6);
                }
                if ((i16 & 4) != 0) {
                    xVar.r(i9);
                }
                if (zH && xVar.h()) {
                    xVar.r(5);
                }
                if (i12 == 0) {
                    if (xVar.h()) {
                        i10 = 6;
                        xVar.r(6);
                    } else {
                        i10 = 6;
                    }
                    if (i16 == 0 && xVar.h()) {
                        xVar.r(i10);
                    }
                    if (xVar.h()) {
                        xVar.r(i10);
                    }
                    int i17 = xVar.i(2);
                    if (i17 == 1) {
                        xVar.r(5);
                        i11 = 2;
                    } else {
                        if (i17 == 2) {
                            xVar.r(12);
                        } else if (i17 == 3) {
                            int i18 = xVar.i(5);
                            if (xVar.h()) {
                                xVar.r(5);
                                if (xVar.h()) {
                                    xVar.r(4);
                                }
                                if (xVar.h()) {
                                    xVar.r(4);
                                }
                                if (xVar.h()) {
                                    xVar.r(4);
                                }
                                if (xVar.h()) {
                                    xVar.r(4);
                                }
                                if (xVar.h()) {
                                    xVar.r(4);
                                }
                                if (xVar.h()) {
                                    xVar.r(4);
                                }
                                if (xVar.h()) {
                                    xVar.r(4);
                                }
                                if (xVar.h()) {
                                    if (xVar.h()) {
                                        xVar.r(4);
                                    }
                                    if (xVar.h()) {
                                        xVar.r(4);
                                    }
                                }
                            }
                            if (xVar.h()) {
                                xVar.r(5);
                                if (xVar.h()) {
                                    xVar.r(7);
                                    if (xVar.h()) {
                                        xVar.r(8);
                                        i11 = 2;
                                    } else {
                                        i11 = 2;
                                    }
                                } else {
                                    i11 = 2;
                                }
                            } else {
                                i11 = 2;
                            }
                            xVar.r((i18 + i11) * 8);
                            xVar.c();
                        }
                        i11 = 2;
                    }
                    if (i16 < i11) {
                        if (xVar.h()) {
                            xVar.r(14);
                        }
                        if (i16 == 0 && xVar.h()) {
                            xVar.r(14);
                        }
                    }
                    if (xVar.h()) {
                        if (i6 == 0) {
                            xVar.r(5);
                        } else {
                            for (int i19 = 0; i19 < i7; i19++) {
                                if (xVar.h()) {
                                    xVar.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (xVar.h()) {
                xVar.r(5);
                if (i16 == 2) {
                    xVar.r(4);
                }
                if (i16 >= 6) {
                    xVar.r(2);
                }
                if (xVar.h()) {
                    xVar.r(8);
                }
                if (i16 == 0 && xVar.h()) {
                    xVar.r(8);
                }
                if (i14 < 3) {
                    xVar.q();
                }
            }
            if (i12 == 0 && i6 != 3) {
                xVar.q();
            }
            if (i12 == 2 && (i6 == 3 || xVar.h())) {
                i8 = 6;
                xVar.r(6);
            } else {
                i8 = 6;
            }
            str = (xVar.h() && xVar.i(i8) == 1 && xVar.i(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
        } else {
            xVar.r(32);
            int i20 = xVar.i(2);
            String str2 = i20 == 3 ? null : "audio/ac3";
            iA = a(i20, xVar.i(6));
            xVar.r(8);
            int i21 = xVar.i(3);
            if ((i21 & 1) == 0 || i21 == 1) {
                i2 = 2;
            } else {
                i2 = 2;
                xVar.r(2);
            }
            if ((i21 & 4) != 0) {
                xVar.r(i2);
            }
            if (i21 == i2) {
                xVar.r(i2);
            }
            i12 = i20 < 3 ? iArr2[i20] : -1;
            i3 = iArr[i21] + (xVar.h() ? 1 : 0);
            i4 = 1536;
            str = str2;
            i5 = i12;
        }
        b bVar = new b();
        bVar.f16940e = str;
        bVar.b = i3;
        bVar.f16937a = i5;
        bVar.f16938c = iA;
        bVar.f16939d = i4;
        return bVar;
    }

    public static int d(int i2) {
        int i3;
        int i4;
        if ((i2 & (-2097152)) == -2097152 && (i3 = (i2 >>> 19) & 3) != 1 && (i4 = (i2 >>> 17) & 3) != 0) {
            int i5 = (i2 >>> 12) & 15;
            int i6 = (i2 >>> 10) & 3;
            if (i5 != 0 && i5 != 15 && i6 != 3) {
                if (i4 == 1) {
                    return i3 == 3 ? 1152 : 576;
                }
                if (i4 == 2) {
                    return 1152;
                }
                if (i4 == 3) {
                    return 384;
                }
                kotlinx.io.a.w();
                return 0;
            }
        }
        return -1;
    }
}
