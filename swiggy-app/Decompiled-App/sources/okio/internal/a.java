package okio.internal;

import defpackage.w;
import java.io.EOFException;
import kotlin.text.Charsets;
import okio.ByteString;
import okio.c0;
import okio.l0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f88841a;
    public static final long[] b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(Charsets.UTF_8);
        bytes.getClass();
        f88841a = bytes;
        b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final long a(okio.f fVar, ByteString byteString, long j2, long j3, int i2) {
        l0 l0Var;
        long j4 = j2;
        long j5 = j3;
        byteString.getClass();
        long j6 = i2;
        com.facebook.appevents.j.n(byteString.e(), 0L, j6);
        if (i2 <= 0) {
            com.google.gson.internal.c.t("byteCount == 0");
            return 0L;
        }
        if (j4 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j4, "fromIndex < 0: "));
            return 0L;
        }
        if (j4 > j5) {
            StringBuilder sbS = w.s(j4, "fromIndex > toIndex: ", " > ");
            sbS.append(j5);
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        long j7 = fVar.b;
        if (j5 > j7) {
            j5 = j7;
        }
        if (j4 == j5 || (l0Var = fVar.f88827a) == null) {
            return -1L;
        }
        long j8 = 0;
        if (j7 - j4 < j4) {
            while (j7 > j4) {
                l0Var = l0Var.f88895g;
                l0Var.getClass();
                j7 -= (long) (l0Var.f88891c - l0Var.b);
            }
            byte[] data = byteString.getData();
            byte b2 = data[0];
            long jMin = Math.min(j5, (fVar.b - j6) + 1);
            while (j7 < jMin) {
                byte[] bArr = l0Var.f88890a;
                int iMin = (int) Math.min(l0Var.f88891c, (((long) l0Var.b) + jMin) - j7);
                for (int i3 = (int) ((((long) l0Var.b) + j4) - j7); i3 < iMin; i3++) {
                    if (bArr[i3] == b2 && b(l0Var, i3 + 1, data, 1, i2)) {
                        return ((long) (i3 - l0Var.b)) + j7;
                    }
                }
                j7 += (long) (l0Var.f88891c - l0Var.b);
                l0Var = l0Var.f88894f;
                l0Var.getClass();
                j4 = j7;
            }
            return -1L;
        }
        while (true) {
            long j9 = j8 + ((long) (l0Var.f88891c - l0Var.b));
            if (j9 > j4) {
                break;
            }
            l0Var = l0Var.f88894f;
            l0Var.getClass();
            j8 = j9;
        }
        byte[] data2 = byteString.getData();
        byte b3 = data2[0];
        long jMin2 = Math.min(j5, (fVar.b - j6) + 1);
        while (j8 < jMin2) {
            byte[] bArr2 = l0Var.f88890a;
            int iMin2 = (int) Math.min(l0Var.f88891c, (((long) l0Var.b) + jMin2) - j8);
            for (int i4 = (int) ((((long) l0Var.b) + j4) - j8); i4 < iMin2; i4++) {
                if (bArr2[i4] == b3 && b(l0Var, i4 + 1, data2, 1, i2)) {
                    return ((long) (i4 - l0Var.b)) + j8;
                }
            }
            j8 += (long) (l0Var.f88891c - l0Var.b);
            l0Var = l0Var.f88894f;
            l0Var.getClass();
            j4 = j8;
        }
        return -1L;
    }

    public static final boolean b(l0 l0Var, int i2, byte[] bArr, int i3, int i4) {
        int i5 = l0Var.f88891c;
        byte[] bArr2 = l0Var.f88890a;
        while (i3 < i4) {
            if (i2 == i5) {
                l0Var = l0Var.f88894f;
                l0Var.getClass();
                byte[] bArr3 = l0Var.f88890a;
                bArr2 = bArr3;
                i2 = l0Var.b;
                i5 = l0Var.f88891c;
            }
            if (bArr2[i2] != bArr[i3]) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }

    public static final String c(okio.f fVar, long j2) throws EOFException {
        if (j2 > 0) {
            long j3 = j2 - 1;
            if (fVar.q(j3) == 13) {
                String strH = fVar.H(j3, Charsets.UTF_8);
                fVar.skip(2L);
                return strH;
            }
        }
        String strH2 = fVar.H(j2, Charsets.UTF_8);
        fVar.skip(1L);
        return strH2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a1 A[LOOP:0: B:8:0x001c->B:49:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[SYNTHETIC] */
    public static final int d(okio.f fVar, c0 c0Var, boolean z) {
        int i2;
        int i3;
        int i4;
        l0 l0Var;
        int i5;
        c0Var.getClass();
        l0 l0Var2 = fVar.f88827a;
        if (l0Var2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = l0Var2.f88890a;
        int i6 = l0Var2.b;
        int i7 = l0Var2.f88891c;
        int[] iArr = c0Var.b;
        l0 l0Var3 = l0Var2;
        int i8 = -1;
        int i9 = 0;
        loop0: while (true) {
            int i10 = i9 + 1;
            int i11 = iArr[i9];
            int i12 = i9 + 2;
            int i13 = iArr[i10];
            if (i13 != -1) {
                i8 = i13;
            }
            if (l0Var3 == null) {
                break;
            }
            if (i11 >= 0) {
                int i14 = i6 + 1;
                int i15 = bArr[i6] & 255;
                int i16 = i12 + i11;
                while (i12 != i16) {
                    if (i15 == iArr[i12]) {
                        i2 = iArr[i12 + i11];
                        if (i14 == i7) {
                            l0Var3 = l0Var3.f88894f;
                            l0Var3.getClass();
                            int i17 = l0Var3.b;
                            byte[] bArr2 = l0Var3.f88890a;
                            i3 = l0Var3.f88891c;
                            if (l0Var3 == l0Var2) {
                                i4 = i17;
                                bArr = bArr2;
                                l0Var3 = null;
                            } else {
                                i4 = i17;
                                bArr = bArr2;
                            }
                        } else {
                            i3 = i7;
                            i4 = i14;
                        }
                        if (i2 >= 0) {
                            return i2;
                        }
                        int i18 = i3;
                        i9 = -i2;
                        i6 = i4;
                        i7 = i18;
                    } else {
                        i12++;
                    }
                }
                return i8;
            }
            int i19 = (i11 * (-1)) + i12;
            while (true) {
                int i20 = i6 + 1;
                int i21 = i12 + 1;
                if ((bArr[i6] & 255) == iArr[i12]) {
                    boolean z2 = i21 == i19;
                    if (i20 == i7) {
                        l0Var3.getClass();
                        l0 l0Var4 = l0Var3.f88894f;
                        l0Var4.getClass();
                        i4 = l0Var4.b;
                        byte[] bArr3 = l0Var4.f88890a;
                        i5 = l0Var4.f88891c;
                        if (l0Var4 != l0Var2) {
                            l0Var = l0Var4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            l0Var = null;
                        }
                    } else {
                        l0Var = l0Var3;
                        i5 = i7;
                        i4 = i20;
                    }
                    if (z2) {
                        i2 = iArr[i21];
                        int i22 = i5;
                        l0Var3 = l0Var;
                        i3 = i22;
                        break;
                    }
                    i6 = i4;
                    i7 = i5;
                    l0Var3 = l0Var;
                    i12 = i21;
                }
                return i8;
            }
            if (i2 >= 0) {
                return i2;
            }
            int i110 = i3;
            i9 = -i2;
            i6 = i4;
            i7 = i110;
        }
        if (z) {
            return -2;
        }
        return i8;
    }
}
