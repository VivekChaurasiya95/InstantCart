package com.google.android.exoplayer2.text.dvb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.google.android.exoplayer2.extractor.x;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f19086h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f19087i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f19088j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f19089a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Canvas f19090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f19091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f19092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f19093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f19094g;

    public i(int i2, int i3) {
        Paint paint = new Paint();
        this.f19089a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f19090c = new Canvas();
        this.f19091d = new c(719, 575, 0, 719, 0, 575);
        this.f19092e = new b(new int[]{0, -1, -16777216, -8421505}, b(), 0, c());
        h hVar = new h();
        hVar.f19078a = i2;
        hVar.b = i3;
        hVar.f19079c = new SparseArray();
        hVar.f19080d = new SparseArray();
        hVar.f19081e = new SparseArray();
        hVar.f19082f = new SparseArray();
        hVar.f19083g = new SparseArray();
        this.f19093f = hVar;
    }

    public static byte[] a(int i2, int i3, x xVar) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) xVar.i(i3);
        }
        return bArr;
    }

    public static int[] b() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            if (i2 < 8) {
                iArr[i2] = d(255, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i2] = d(255, (i2 & 1) != 0 ? 127 : 0, (i2 & 2) != 0 ? 127 : 0, (i2 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] c() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (i2 < 8) {
                iArr[i2] = d(63, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) == 0 ? 0 : 255);
            } else {
                int i3 = i2 & 136;
                if (i3 == 0) {
                    iArr[i2] = d(255, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 8) {
                    iArr[i2] = d(127, ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0), ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0), ((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 128) {
                    iArr[i2] = d(255, ((i2 & 1) != 0 ? 43 : 0) + 127 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + 127 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + 127 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i3 == 136) {
                    iArr[i2] = d(255, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int d(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:119:0x0203 A[LOOP:3: B:87:0x0156->B:119:0x0203, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ff A[SYNTHETIC] */
    public static void e(byte[] bArr, int[] iArr, int i2, int i3, int i4, Paint paint, Canvas canvas) {
        byte[] bArr2;
        char c2;
        char c3;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        int i12;
        x xVar = new x(bArr, bArr.length);
        int i13 = i3;
        int i14 = i4;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (xVar.b() != 0) {
            int i15 = 8;
            int i16 = xVar.i(8);
            if (i16 != 240) {
                int i17 = 3;
                int i18 = 2;
                int i19 = 4;
                switch (i16) {
                    case 16:
                        if (i2 == 3) {
                            bArr2 = bArrA == null ? f19087i : bArrA;
                        } else if (i2 == 2) {
                            bArr2 = bArrA3 == null ? f19086h : bArrA3;
                        } else {
                            bArr2 = null;
                        }
                        boolean z3 = false;
                        while (true) {
                            int i20 = xVar.i(2);
                            if (i20 != 0) {
                                i5 = i20;
                                i6 = 1;
                            } else {
                                if (xVar.h()) {
                                    int i21 = xVar.i(3) + 3;
                                    i5 = xVar.i(2);
                                    i6 = i21;
                                } else {
                                    if (xVar.h()) {
                                        i6 = 1;
                                        c2 = '\b';
                                        c3 = 4;
                                    } else {
                                        int i22 = xVar.i(2);
                                        if (i22 == 0) {
                                            c2 = '\b';
                                            c3 = 4;
                                            z3 = true;
                                        } else if (i22 == 1) {
                                            c2 = '\b';
                                            c3 = 4;
                                            i6 = 2;
                                        } else if (i22 == 2) {
                                            c2 = '\b';
                                            c3 = 4;
                                            i6 = xVar.i(4) + 12;
                                            i5 = xVar.i(2);
                                            z3 = z3;
                                        } else if (i22 != 3) {
                                            z3 = z3;
                                            c2 = '\b';
                                            c3 = 4;
                                        } else {
                                            c2 = '\b';
                                            int i23 = xVar.i(8) + 29;
                                            i5 = xVar.i(2);
                                            z3 = z3;
                                            i6 = i23;
                                            c3 = 4;
                                        }
                                        i5 = 0;
                                        i6 = 0;
                                    }
                                    i5 = 0;
                                }
                                if (i6 == 0 && paint != null) {
                                    if (bArr2 != 0) {
                                        i5 = bArr2[i5];
                                    }
                                    paint.setColor(iArr[i5]);
                                    canvas.drawRect(i13, i14, i13 + i6, i14 + 1, paint);
                                }
                                i13 += i6;
                                if (z3) {
                                    xVar.c();
                                } else {
                                    paint = paint;
                                    z3 = z3;
                                }
                            }
                            c2 = '\b';
                            c3 = 4;
                            if (i6 == 0) {
                            }
                            i13 += i6;
                            if (z3) {
                                xVar.c();
                            } else {
                                paint = paint;
                                z3 = z3;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr3 = i2 == 3 ? bArrA2 == null ? f19088j : bArrA2 : null;
                        boolean z4 = false;
                        while (true) {
                            int i24 = xVar.i(i19);
                            if (i24 != 0) {
                                z = z4;
                                i9 = i24;
                                i7 = 1;
                            } else if (xVar.h()) {
                                if (xVar.h()) {
                                    int i25 = xVar.i(i18);
                                    if (i25 == 0) {
                                        z = z4;
                                        i7 = 1;
                                    } else if (i25 != 1) {
                                        if (i25 == i18) {
                                            i7 = xVar.i(i19) + 9;
                                            i8 = xVar.i(i19);
                                        } else if (i25 != i17) {
                                            z = z4;
                                            i7 = 0;
                                        } else {
                                            i7 = xVar.i(i15) + 25;
                                            i8 = xVar.i(i19);
                                        }
                                        i9 = i8;
                                    } else {
                                        z = z4;
                                        i7 = i18;
                                    }
                                    i9 = 0;
                                } else {
                                    i7 = xVar.i(i18) + 4;
                                    i9 = xVar.i(i19);
                                }
                                z = z4;
                            } else {
                                int i26 = xVar.i(i17);
                                if (i26 != 0) {
                                    i7 = i26 + 2;
                                    z = z4;
                                } else {
                                    z = true;
                                    i7 = 0;
                                }
                                i9 = 0;
                            }
                            if (i7 == 0 || paint == 0) {
                                i10 = i17;
                                i11 = i18;
                            } else {
                                if (bArr3 != 0) {
                                    i9 = bArr3[i9];
                                }
                                paint.setColor(iArr[i9]);
                                i10 = i17;
                                i11 = 2;
                                canvas.drawRect(i13, i14, i13 + i7, i14 + 1, paint);
                            }
                            i13 += i7;
                            if (z) {
                                xVar.c();
                            } else {
                                z4 = z;
                                i17 = i10;
                                i18 = i11;
                                i19 = 4;
                                i15 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        boolean z5 = false;
                        while (true) {
                            int i27 = xVar.i(8);
                            if (i27 != 0) {
                                z2 = z5;
                                i12 = 1;
                            } else if (xVar.h()) {
                                z2 = z5;
                                i12 = xVar.i(7);
                                i27 = xVar.i(8);
                            } else {
                                int i28 = xVar.i(7);
                                if (i28 != 0) {
                                    z2 = z5;
                                    i12 = i28;
                                    i27 = 0;
                                } else {
                                    z2 = true;
                                    i27 = 0;
                                    i12 = 0;
                                }
                            }
                            if (i12 != 0 && paint != 0) {
                                paint.setColor(iArr[i27]);
                                canvas.drawRect(i13, i14, i13 + i12, i14 + 1, paint);
                            }
                            i13 += i12;
                            if (!z2) {
                                z5 = z2;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (i16) {
                            case 32:
                                bArrA3 = a(4, 4, xVar);
                                break;
                            case 33:
                                bArrA = a(4, 8, xVar);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, xVar);
                                break;
                        }
                        break;
                }
            } else {
                i14 += 2;
                i13 = i3;
            }
        }
    }

    public static b f(x xVar, int i2) {
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 8;
        int i9 = xVar.i(8);
        xVar.r(8);
        int i10 = 2;
        int i11 = i2 - 2;
        int i12 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrB = b();
        int[] iArrC = c();
        while (i11 > 0) {
            int i13 = xVar.i(i8);
            int i14 = xVar.i(i8);
            if ((i14 & 128) != 0) {
                iArr = iArr2;
            } else {
                iArr = (i14 & 64) != 0 ? iArrB : iArrC;
            }
            if ((i14 & 1) != 0) {
                i6 = xVar.i(i8);
                i7 = xVar.i(i8);
                i3 = xVar.i(i8);
                i5 = xVar.i(i8);
                i4 = i11 - 6;
            } else {
                int i15 = xVar.i(6) << i10;
                int i16 = xVar.i(4) << 4;
                i3 = xVar.i(4) << 4;
                i4 = i11 - 4;
                i5 = xVar.i(i10) << 6;
                i6 = i15;
                i7 = i16;
            }
            if (i6 == 0) {
                i7 = i12;
                i3 = i7;
                i5 = 255;
            }
            double d2 = i6;
            double d3 = i7 - 128;
            double d4 = i3 - 128;
            iArr[i13] = d((byte) (255 - (i5 & 255)), com.google.android.exoplayer2.util.x.i((int) ((1.402d * d3) + d2), 0, 255), com.google.android.exoplayer2.util.x.i((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255), com.google.android.exoplayer2.util.x.i((int) ((d4 * 1.772d) + d2), 0, 255));
            i11 = i4;
            i12 = 0;
            i9 = i9;
            iArrC = iArrC;
            i8 = 8;
            i10 = 2;
        }
        return new b(iArr2, iArrB, i9, iArrC);
    }

    public static d g(x xVar) {
        byte[] bArr;
        int i2 = xVar.i(16);
        xVar.r(4);
        int i3 = xVar.i(2);
        boolean zH = xVar.h();
        xVar.r(1);
        byte[] bArr2 = com.google.android.exoplayer2.util.x.f19763f;
        if (i3 != 1) {
            if (i3 == 0) {
                int i4 = xVar.i(16);
                int i5 = xVar.i(16);
                if (i4 > 0) {
                    bArr2 = new byte[i4];
                    xVar.k(i4, bArr2);
                }
                if (i5 > 0) {
                    bArr = new byte[i5];
                    xVar.k(i5, bArr);
                }
            }
            return new d(bArr2, bArr, i2, zH);
        }
        xVar.r(xVar.i(8) * 16);
        bArr = bArr2;
        return new d(bArr2, bArr, i2, zH);
    }
}
