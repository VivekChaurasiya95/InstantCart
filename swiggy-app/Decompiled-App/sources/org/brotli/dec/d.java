package org.brotli.dec;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import com.newrelic.agent.android.logging.MessageValidator;
import java.io.IOException;
import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f90074a = {1, 2, 3, 4, 0, 5, 17, 6, 16, 7, 8, 9, 10, 11, 12, 13, 14, 15};
    public static final int[] b = {3, 2, 1, 0, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 2, 2};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f90075c = {0, 0, 0, 0, -1, 1, -2, 2, -3, 3, -1, 1, -2, 2, -3, 3};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f90076d = {131072, 131076, 131075, 196610, 131072, 131076, 131075, 262145, 131072, 131076, 131075, 196610, 131072, 131076, 131075, 262149};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f90077e = new byte[1024];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f90078f = new int[1024];

    public static void a(int i2, int[] iArr, int i3, int[] iArr2, int i4) {
        int i5;
        int i6;
        int i7;
        int[] iArr3 = new int[i4];
        int[] iArr4 = new int[16];
        int[] iArr5 = new int[16];
        int i8 = 0;
        for (int i9 = 0; i9 < i4; i9++) {
            int i10 = iArr2[i9];
            iArr4[i10] = iArr4[i10] + 1;
        }
        iArr5[1] = 0;
        int i11 = 1;
        while (i11 < 15) {
            int i12 = i11 + 1;
            iArr5[i12] = iArr5[i11] + iArr4[i11];
            i11 = i12;
        }
        for (int i13 = 0; i13 < i4; i13++) {
            int i14 = iArr2[i13];
            if (i14 != 0) {
                int i15 = iArr5[i14];
                iArr5[i14] = i15 + 1;
                iArr3[i15] = i13;
            }
        }
        int i16 = 1 << i3;
        if (iArr5[15] == 1) {
            for (int i17 = 0; i17 < i16; i17++) {
                iArr[i2 + i17] = iArr3[0];
            }
            return;
        }
        int i18 = 2;
        int i19 = 2;
        int i20 = 0;
        int i21 = 1;
        while (i21 <= i3) {
            while (iArr4[i21] > 0) {
                int i22 = i2 + i8;
                int i23 = i20 + 1;
                int i24 = (i21 << 16) | iArr3[i20];
                int i25 = i16;
                do {
                    i25 -= i19;
                    iArr[i22 + i25] = i24;
                } while (i25 > 0);
                int i26 = 1 << (i21 - 1);
                while ((i8 & i26) != 0) {
                    i26 >>= 1;
                }
                i8 = (i8 & (i26 - 1)) + i26;
                iArr4[i21] = iArr4[i21] - 1;
                i20 = i23;
            }
            i21++;
            i19 <<= 1;
        }
        int i27 = i16 - 1;
        int i28 = i3 + 1;
        int i29 = -1;
        int i30 = i2;
        while (i28 <= 15) {
            while (iArr4[i28] > 0) {
                int i31 = i8 & i27;
                if (i31 != i29) {
                    int i32 = i30 + i16;
                    int i33 = 1 << (i28 - i3);
                    int i34 = i28;
                    while (i34 < 15) {
                        int i35 = i33 - iArr4[i34];
                        if (i35 <= 0) {
                            break;
                        }
                        i34++;
                        i33 = i35 << 1;
                    }
                    int i36 = i34 - i3;
                    iArr[i2 + i31] = ((i36 + i3) << 16) | ((i32 - i2) - i31);
                    i5 = i31;
                    i7 = i32;
                    i6 = 1 << i36;
                } else {
                    i5 = i29;
                    i6 = i16;
                    i7 = i30;
                }
                int i37 = i7 + (i8 >> i3);
                int i38 = i20 + 1;
                int i39 = ((i28 - i3) << 16) | iArr3[i20];
                int i40 = i6;
                do {
                    i40 -= i18;
                    iArr[i37 + i40] = i39;
                } while (i40 > 0);
                int i41 = 1 << (i28 - 1);
                while ((i8 & i41) != 0) {
                    i41 >>= 1;
                }
                i8 = (i8 & (i41 - 1)) + i41;
                iArr4[i28] = iArr4[i28] - 1;
                i16 = i6;
                i30 = i7;
                i29 = i5;
                i20 = i38;
            }
            i28++;
            i18 <<= 1;
        }
    }

    public static void b(g gVar, int i2) {
        int i3;
        a aVar = gVar.f90081c;
        int[] iArr = gVar.p;
        int i4 = i2 * 2;
        a.b(aVar);
        int i5 = i2 * 1080;
        int iG = g(gVar.f90083e, i5, aVar);
        int[] iArr2 = gVar.n;
        int[] iArr3 = gVar.f90084f;
        a.b(aVar);
        int iG2 = g(iArr3, i5, aVar);
        iArr2[i2] = a.d(aVar, c.f90067f[iG2]) + c.f90066e[iG2];
        if (iG == 1) {
            i3 = iArr[i4 + 1] + 1;
        } else {
            i3 = iG == 0 ? iArr[i4] : iG - 2;
        }
        int i6 = gVar.o[i2];
        if (i3 >= i6) {
            i3 -= i6;
        }
        int i7 = i4 + 1;
        iArr[i4] = iArr[i7];
        iArr[i7] = i3;
    }

    public static int c(int i2, byte[] bArr, a aVar) {
        int iD;
        a.e(aVar);
        if (a.d(aVar, 1) != 0) {
            int iD2 = a.d(aVar, 3);
            iD = iD2 == 0 ? 1 : a.d(aVar, iD2) + (1 << iD2);
        } else {
            iD = 0;
        }
        int i3 = iD + 1;
        if (i3 == 1) {
            int i4 = 0;
            while (i4 < i2) {
                int iMin = Math.min(i4 + 1024, i2) - i4;
                System.arraycopy(f90077e, 0, bArr, i4, iMin);
                i4 += iMin;
            }
        } else {
            int iD3 = a.d(aVar, 1) == 1 ? a.d(aVar, 4) + 1 : 0;
            int[] iArr = new int[1080];
            f(i3 + iD3, iArr, 0, aVar);
            int i5 = 0;
            while (i5 < i2) {
                a.e(aVar);
                a.b(aVar);
                int iG = g(iArr, 0, aVar);
                if (iG == 0) {
                    bArr[i5] = 0;
                } else if (iG <= iD3) {
                    for (int iD4 = a.d(aVar, iG) + (1 << iG); iD4 != 0; iD4--) {
                        if (i5 >= i2) {
                            f.a("Corrupted context map");
                            return 0;
                        }
                        bArr[i5] = 0;
                        i5++;
                    }
                } else {
                    bArr[i5] = (byte) (iG - iD3);
                }
                i5++;
            }
            if (a.d(aVar, 1) == 1) {
                int[] iArr2 = new int[256];
                for (int i6 = 0; i6 < 256; i6++) {
                    iArr2[i6] = i6;
                }
                for (int i7 = 0; i7 < i2; i7++) {
                    int i8 = bArr[i7] & 255;
                    int i9 = iArr2[i8];
                    bArr[i7] = (byte) i9;
                    if (i8 != 0) {
                        while (i8 > 0) {
                            iArr2[i8] = iArr2[i8 - 1];
                            i8--;
                        }
                        iArr2[0] = i9;
                    }
                }
            }
        }
        return i3;
    }

    public static void d(g gVar) {
        b(gVar, 0);
        int i2 = gVar.p[1];
        int i3 = i2 << 6;
        gVar.A = i3;
        gVar.v = ((int[]) gVar.f90089k.f4174c)[gVar.z[i3] & 255];
        byte b2 = gVar.y[i2];
        int[] iArr = c.b;
        gVar.C = iArr[b2];
        gVar.D = iArr[b2 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:155:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:156:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:161:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:165:0x0435 A[LOOP:7: B:165:0x0435->B:174:0x047e, LOOP_START, PHI: r8
  0x0435: PHI (r8v113 char) = (r8v70 char), (r8v121 char) binds: [B:164:0x0433, B:174:0x047e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x043b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0442  */
    /* JADX WARN: Code duplicated, block: B:174:0x047e A[LOOP:7: B:165:0x0435->B:174:0x047e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:175:0x0480  */
    /* JADX WARN: Code duplicated, block: B:178:0x0498  */
    /* JADX WARN: Code duplicated, block: B:180:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:184:0x04f7 A[LOOP:8: B:176:0x0492->B:184:0x04f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:188:0x0503  */
    /* JADX WARN: Code duplicated, block: B:190:0x050c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0511  */
    /* JADX WARN: Code duplicated, block: B:193:0x0515  */
    /* JADX WARN: Code duplicated, block: B:195:0x051d  */
    /* JADX WARN: Code duplicated, block: B:198:0x0542  */
    /* JADX WARN: Code duplicated, block: B:199:0x0544  */
    /* JADX WARN: Code duplicated, block: B:202:0x0557  */
    /* JADX WARN: Code duplicated, block: B:205:0x0585  */
    /* JADX WARN: Code duplicated, block: B:206:0x0596  */
    /* JADX WARN: Code duplicated, block: B:209:0x059c  */
    /* JADX WARN: Code duplicated, block: B:211:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:214:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:217:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:218:0x05b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:222:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:225:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:234:0x060b  */
    /* JADX WARN: Code duplicated, block: B:239:0x063a  */
    /* JADX WARN: Code duplicated, block: B:397:0x0643 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:398:0x063f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0603 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x0628 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:? A[LOOP:6: B:232:0x0605->B:419:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x046d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:0x047b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x04e8 A[SYNTHETIC] */
    public static void e(g gVar) {
        int i2;
        int i3;
        int iD;
        int i4;
        char c2;
        int i5;
        int i6;
        int iG;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iG2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25 = gVar.f90080a;
        int[] iArr2 = gVar.p;
        j jVar = gVar.f90091m;
        j jVar2 = gVar.f90089k;
        j jVar3 = gVar.f90090l;
        a aVar = gVar.f90081c;
        int[] iArr3 = gVar.n;
        if (i25 == 0) {
            defpackage.e.f("Can't decompress until initialized");
            return;
        }
        if (i25 == 11) {
            defpackage.e.f("Can't decompress after close");
            return;
        }
        int i26 = 1;
        int i27 = gVar.P - 1;
        byte[] bArr = gVar.f90082d;
        while (true) {
            int i28 = gVar.f90080a;
            int i29 = i26;
            if (i28 == 10) {
                if (i28 == 10) {
                    if (gVar.f90085g < 0) {
                        f.a("Invalid metablock length");
                        return;
                    }
                    int i30 = (64 - aVar.f90057g) & 7;
                    if (i30 == 0 || a.d(aVar, i30) == 0) {
                        a.a(aVar, true);
                        return;
                    } else {
                        f.a("Corrupted padding bits");
                        return;
                    }
                }
                return;
            }
            if (i28 != 12) {
                switch (i28) {
                    case 1:
                        if (gVar.f90085g < 0) {
                            f.a("Invalid metablock length");
                            return;
                        }
                        if (gVar.f90086h) {
                            gVar.b = 10;
                            gVar.X = gVar.r;
                            gVar.W = 0;
                            gVar.f90080a = 12;
                        } else {
                            jVar2.b = null;
                            jVar2.f4174c = null;
                            jVar3.b = null;
                            jVar3.f4174c = null;
                            jVar.b = null;
                            jVar.f4174c = null;
                            a.e(aVar);
                            boolean z = a.d(aVar, 1) == 1;
                            gVar.f90086h = z;
                            gVar.f90085g = 0;
                            gVar.f90087i = false;
                            gVar.f90088j = false;
                            if (!z || a.d(aVar, 1) == 0) {
                                int iD2 = a.d(aVar, 2) + 4;
                                if (iD2 == 7) {
                                    gVar.f90088j = true;
                                    if (a.d(aVar, 1) != 0) {
                                        f.a("Corrupted reserved bit");
                                        return;
                                    }
                                    int iD3 = a.d(aVar, 2);
                                    if (iD3 != 0) {
                                        for (int i31 = 0; i31 < iD3; i31++) {
                                            int iD4 = a.d(aVar, 8);
                                            if (iD4 == 0 && i31 + 1 == iD3 && iD3 > 1) {
                                                f.a("Exuberant nibble");
                                                return;
                                            }
                                            gVar.f90085g = (iD4 << (i31 * 8)) | gVar.f90085g;
                                        }
                                    }
                                } else {
                                    for (int i32 = 0; i32 < iD2; i32++) {
                                        int iD5 = a.d(aVar, 4);
                                        if (iD5 == 0 && i32 + 1 == iD2 && iD2 > 4) {
                                            f.a("Exuberant nibble");
                                            return;
                                        }
                                        gVar.f90085g = (iD5 << (i32 * 4)) | gVar.f90085g;
                                    }
                                }
                                gVar.f90085g++;
                                if (!gVar.f90086h) {
                                    gVar.f90087i = a.d(aVar, 1) == 1;
                                }
                            }
                            if (gVar.f90085g != 0 || gVar.f90088j) {
                                if (gVar.f90087i || gVar.f90088j) {
                                    int i33 = (64 - aVar.f90057g) & 7;
                                    if (i33 != 0 && a.d(aVar, i33) != 0) {
                                        f.a("Corrupted padding bits");
                                        return;
                                    }
                                    gVar.f90080a = gVar.f90088j ? 4 : 5;
                                } else {
                                    gVar.f90080a = 2;
                                }
                                if (!gVar.f90088j) {
                                    long j2 = gVar.Q + ((long) gVar.f90085g);
                                    gVar.Q = j2;
                                    int i34 = gVar.P;
                                    int i35 = gVar.O;
                                    if (i34 < i35) {
                                        if (i35 > j2) {
                                            int length = ((int) j2) + gVar.R.length;
                                            while (true) {
                                                int i36 = i35 >> 1;
                                                if (i36 > length) {
                                                    i35 = i36;
                                                } else if (!gVar.f90086h && i35 < 16384 && gVar.O >= 16384) {
                                                    i35 = 16384;
                                                }
                                            }
                                        }
                                        int i37 = gVar.P;
                                        if (i35 > i37) {
                                            byte[] bArr2 = new byte[i35 + 37];
                                            byte[] bArr3 = gVar.f90082d;
                                            if (bArr3 != null) {
                                                System.arraycopy(bArr3, 0, bArr2, 0, i37);
                                            } else {
                                                byte[] bArr4 = gVar.R;
                                                if (bArr4.length != 0) {
                                                    int length2 = bArr4.length;
                                                    int i38 = gVar.N;
                                                    if (length2 > i38) {
                                                        int i39 = length2 - i38;
                                                        length2 = i38;
                                                        i2 = i39;
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                    System.arraycopy(bArr4, i2, bArr2, 0, length2);
                                                    gVar.r = length2;
                                                    gVar.S = length2;
                                                }
                                            }
                                            gVar.f90082d = bArr2;
                                            gVar.P = i35;
                                        }
                                    }
                                }
                            }
                        }
                        i27 = gVar.P - 1;
                        bArr = gVar.f90082d;
                        i26 = 1;
                        break;
                        break;
                    case 2:
                        int i40 = i29;
                        int[] iArr4 = gVar.f90084f;
                        int[] iArr5 = gVar.o;
                        int i41 = 0;
                        while (i41 < 3) {
                            if (a.d(aVar, i40) != 0) {
                                int iD6 = a.d(aVar, 3);
                                iD = iD6 == 0 ? i40 : a.d(aVar, iD6) + (i40 << iD6);
                            } else {
                                iD = 0;
                            }
                            iArr5[i41] = iD + 1;
                            iArr3[i41] = 268435456;
                            int i42 = iArr5[i41];
                            if (i42 > i40) {
                                int i43 = i41 * 1080;
                                f(i42 + 2, gVar.f90083e, i43, aVar);
                                f(26, iArr4, i43, aVar);
                                a.b(aVar);
                                int iG3 = g(iArr4, i43, aVar);
                                iArr3[i41] = a.d(aVar, c.f90067f[iG3]) + c.f90066e[iG3];
                            }
                            i41++;
                            i40 = 1;
                        }
                        a.e(aVar);
                        gVar.J = a.d(aVar, 2);
                        int iD7 = a.d(aVar, 4);
                        int i44 = gVar.J;
                        int i45 = (iD7 << i44) + 16;
                        gVar.H = i45;
                        gVar.I = (1 << i44) - 1;
                        int i46 = i45 + (48 << i44);
                        char c3 = 0;
                        gVar.y = new byte[iArr5[0]];
                        int i47 = 0;
                        while (true) {
                            int i48 = iArr5[c3];
                            if (i47 >= i48) {
                                int i49 = i48 << 6;
                                byte[] bArr5 = new byte[i49];
                                gVar.z = bArr5;
                                int iC = c(i49, bArr5, aVar);
                                gVar.u = true;
                                for (int i50 = 0; i50 < (iArr5[0] << 6); i50++) {
                                    if (gVar.z[i50] != (i50 >> 6)) {
                                        gVar.u = false;
                                        int i51 = iArr5[2] << 2;
                                        byte[] bArr6 = new byte[i51];
                                        gVar.G = bArr6;
                                        int iC2 = c(i51, bArr6, aVar);
                                        jVar2.f4173a = 256;
                                        jVar2.b = new int[iC * 1080];
                                        jVar2.f4174c = new int[iC];
                                        int i52 = iArr5[1];
                                        jVar3.f4173a = 704;
                                        jVar3.b = new int[i52 * 1080];
                                        jVar3.f4174c = new int[i52];
                                        jVar.f4173a = i46;
                                        jVar.b = new int[iC2 * 1080];
                                        jVar.f4174c = new int[iC2];
                                        j.l(jVar2, aVar);
                                        j.l(jVar3, aVar);
                                        j.l(jVar, aVar);
                                        gVar.A = 0;
                                        gVar.B = 0;
                                        int[] iArr6 = c.b;
                                        byte b2 = gVar.y[0];
                                        gVar.C = iArr6[b2];
                                        i3 = 1;
                                        gVar.D = iArr6[b2 + 1];
                                        gVar.v = ((int[]) jVar2.f4174c)[0];
                                        gVar.E = ((int[]) jVar3.f4174c)[0];
                                        iArr2[4] = 1;
                                        iArr2[2] = 1;
                                        iArr2[0] = 1;
                                        iArr2[5] = 0;
                                        iArr2[3] = 0;
                                        iArr2[1] = 0;
                                        gVar.f90080a = 3;
                                        if (gVar.f90085g > 0) {
                                            a.e(aVar);
                                            if (iArr3[i3] == 0) {
                                                b(gVar, i3);
                                                gVar.E = ((int[]) jVar3.f4174c)[iArr2[3]];
                                            }
                                            iArr3[i3] = iArr3[i3] - i3;
                                            a.b(aVar);
                                            int iG4 = g((int[]) jVar3.b, gVar.E, aVar);
                                            i4 = iG4 >>> 6;
                                            gVar.F = 0;
                                            if (i4 >= 2) {
                                                i4 -= 2;
                                                gVar.F = -1;
                                            }
                                            int i53 = c.f90072k[i4] + ((iG4 >>> 3) & 7);
                                            int i54 = c.f90073l[i4] + (iG4 & 7);
                                            gVar.x = a.d(aVar, c.f90069h[i53]) + c.f90068g[i53];
                                            gVar.L = a.d(aVar, c.f90071j[i54]) + c.f90070i[i54];
                                            c2 = 0;
                                            gVar.w = 0;
                                            gVar.f90080a = 6;
                                            if (gVar.u) {
                                                int i55 = gVar.r;
                                                i5 = bArr[(i55 - 1) & i27] & 255;
                                                i6 = bArr[(i55 - 2) & i27] & 255;
                                                while (true) {
                                                    if (gVar.w < gVar.x) {
                                                        a.e(aVar);
                                                        if (iArr3[0] == 0) {
                                                            d(gVar);
                                                        }
                                                        byte[] bArr7 = gVar.z;
                                                        int i56 = gVar.A;
                                                        int[] iArr7 = c.f90063a;
                                                        int i57 = bArr7[i56 + (iArr7[gVar.D + i6] | iArr7[gVar.C + i5])] & 255;
                                                        iArr3[0] = iArr3[0] - 1;
                                                        a.b(aVar);
                                                        iG = g((int[]) jVar2.b, ((int[]) jVar2.f4174c)[i57], aVar);
                                                        i7 = gVar.r;
                                                        bArr[i7] = (byte) iG;
                                                        gVar.w++;
                                                        gVar.r = i7 + 1;
                                                        if (i7 == i27) {
                                                            i8 = 6;
                                                            gVar.b = 6;
                                                            gVar.X = gVar.P;
                                                            gVar.W = 0;
                                                            gVar.f90080a = 12;
                                                        } else {
                                                            int i58 = i5;
                                                            i5 = iG;
                                                            i6 = i58;
                                                        }
                                                    }
                                                }
                                                if (gVar.f90080a == i8) {
                                                    i9 = gVar.f90085g - gVar.x;
                                                    gVar.f90085g = i9;
                                                    if (i9 <= 0) {
                                                        if (gVar.F < 0) {
                                                            a.e(aVar);
                                                            if (iArr3[2] == 0) {
                                                                b(gVar, 2);
                                                                gVar.B = iArr2[5] << 2;
                                                            }
                                                            iArr3[2] = iArr3[2] - 1;
                                                            a.b(aVar);
                                                            int[] iArr8 = (int[]) jVar.b;
                                                            int[] iArr9 = (int[]) jVar.f4174c;
                                                            byte[] bArr8 = gVar.G;
                                                            int i59 = gVar.B;
                                                            i16 = gVar.L;
                                                            if (i16 > 4) {
                                                                i17 = 3;
                                                            } else {
                                                                i17 = i16 - 2;
                                                            }
                                                            iG2 = g(iArr8, iArr9[bArr8[i59 + i17] & 255], aVar);
                                                            gVar.F = iG2;
                                                            i18 = gVar.H;
                                                            if (iG2 >= i18) {
                                                                int i60 = iG2 - i18;
                                                                int i61 = gVar.I & i60;
                                                                int i62 = i60 >>> gVar.J;
                                                                gVar.F = i62;
                                                                int i63 = (i62 >>> 1) + 1;
                                                                gVar.F = i18 + i61 + ((a.d(aVar, i63) + ((((i62 & 1) + 2) << i63) - 4)) << gVar.J);
                                                            }
                                                        }
                                                        i10 = gVar.F;
                                                        iArr = gVar.q;
                                                        i11 = gVar.t;
                                                        if (i10 < 16) {
                                                            i12 = iArr[(b[i10] + i11) & 3] + f90075c[i10];
                                                        } else {
                                                            i12 = i10 - 15;
                                                        }
                                                        gVar.K = i12;
                                                        if (i12 >= 0) {
                                                            f.a("Negative distance");
                                                            return;
                                                        }
                                                        i13 = gVar.s;
                                                        i14 = gVar.N;
                                                        if (i13 != i14 || (i15 = gVar.r) >= i14) {
                                                            gVar.s = i14;
                                                        } else {
                                                            gVar.s = i15;
                                                        }
                                                        gVar.M = gVar.r;
                                                        if (i12 > gVar.s) {
                                                            if (i10 > 0) {
                                                                iArr[i11 & 3] = i12;
                                                                gVar.t = i11 + 1;
                                                            }
                                                            if (gVar.L <= gVar.f90085g) {
                                                                f.a("Invalid backward reference");
                                                                return;
                                                            }
                                                            gVar.w = 0;
                                                            gVar.f90080a = 7;
                                                            int i64 = gVar.r;
                                                            i20 = (i64 - gVar.K) & i27;
                                                            i21 = gVar.L - gVar.w;
                                                            if (i20 + i21 < i27 || i64 + i21 >= i27) {
                                                                while (true) {
                                                                    i22 = gVar.w;
                                                                    if (i22 < gVar.L) {
                                                                        i23 = gVar.r;
                                                                        bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                                        gVar.f90085g--;
                                                                        gVar.w = i22 + 1;
                                                                        gVar.r = i23 + 1;
                                                                        if (i23 == i27) {
                                                                            i24 = 7;
                                                                            gVar.b = 7;
                                                                            gVar.X = gVar.P;
                                                                            gVar.W = 0;
                                                                            gVar.f90080a = 12;
                                                                        }
                                                                    }
                                                                }
                                                                if (gVar.f90080a == i24) {
                                                                    gVar.f90080a = 3;
                                                                }
                                                            } else {
                                                                int i65 = 0;
                                                                while (i65 < i21) {
                                                                    bArr[i64] = bArr[i20];
                                                                    i65++;
                                                                    i64++;
                                                                    i20++;
                                                                }
                                                                gVar.w += i21;
                                                                gVar.f90085g -= i21;
                                                                gVar.r += i21;
                                                            }
                                                            i24 = 7;
                                                            if (gVar.f90080a == i24) {
                                                                gVar.f90080a = 3;
                                                            }
                                                        } else {
                                                            gVar.f90080a = 9;
                                                        }
                                                    } else {
                                                        gVar.f90080a = 3;
                                                    }
                                                }
                                                break;
                                            } else {
                                                while (gVar.w < gVar.x) {
                                                    a.e(aVar);
                                                    if (iArr3[c2] == 0) {
                                                        d(gVar);
                                                    }
                                                    iArr3[c2] = iArr3[c2] - 1;
                                                    a.b(aVar);
                                                    bArr[gVar.r] = (byte) g((int[]) jVar2.b, gVar.v, aVar);
                                                    gVar.w++;
                                                    i19 = gVar.r;
                                                    gVar.r = i19 + 1;
                                                    if (i19 == i27) {
                                                        gVar.b = 6;
                                                        gVar.X = gVar.P;
                                                        gVar.W = 0;
                                                        gVar.f90080a = 12;
                                                    } else {
                                                        c2 = 0;
                                                    }
                                                }
                                            }
                                            i8 = 6;
                                            if (gVar.f90080a == i8) {
                                                i9 = gVar.f90085g - gVar.x;
                                                gVar.f90085g = i9;
                                                if (i9 <= 0) {
                                                    if (gVar.F < 0) {
                                                        a.e(aVar);
                                                        if (iArr3[2] == 0) {
                                                            b(gVar, 2);
                                                            gVar.B = iArr2[5] << 2;
                                                        }
                                                        iArr3[2] = iArr3[2] - 1;
                                                        a.b(aVar);
                                                        int[] iArr10 = (int[]) jVar.b;
                                                        int[] iArr11 = (int[]) jVar.f4174c;
                                                        byte[] bArr9 = gVar.G;
                                                        int i510 = gVar.B;
                                                        i16 = gVar.L;
                                                        if (i16 > 4) {
                                                            i17 = 3;
                                                        } else {
                                                            i17 = i16 - 2;
                                                        }
                                                        iG2 = g(iArr10, iArr11[bArr9[i510 + i17] & 255], aVar);
                                                        gVar.F = iG2;
                                                        i18 = gVar.H;
                                                        if (iG2 >= i18) {
                                                            int i66 = iG2 - i18;
                                                            int i67 = gVar.I & i66;
                                                            int i68 = i66 >>> gVar.J;
                                                            gVar.F = i68;
                                                            int i69 = (i68 >>> 1) + 1;
                                                            gVar.F = i18 + i67 + ((a.d(aVar, i69) + ((((i68 & 1) + 2) << i69) - 4)) << gVar.J);
                                                        }
                                                    }
                                                    i10 = gVar.F;
                                                    iArr = gVar.q;
                                                    i11 = gVar.t;
                                                    if (i10 < 16) {
                                                        i12 = iArr[(b[i10] + i11) & 3] + f90075c[i10];
                                                    } else {
                                                        i12 = i10 - 15;
                                                    }
                                                    gVar.K = i12;
                                                    if (i12 >= 0) {
                                                        f.a("Negative distance");
                                                        return;
                                                    }
                                                    i13 = gVar.s;
                                                    i14 = gVar.N;
                                                    if (i13 != i14) {
                                                        gVar.s = i14;
                                                    } else {
                                                        gVar.s = i14;
                                                    }
                                                    gVar.M = gVar.r;
                                                    if (i12 > gVar.s) {
                                                        if (i10 > 0) {
                                                            iArr[i11 & 3] = i12;
                                                            gVar.t = i11 + 1;
                                                        }
                                                        if (gVar.L <= gVar.f90085g) {
                                                            f.a("Invalid backward reference");
                                                            return;
                                                        }
                                                        gVar.w = 0;
                                                        gVar.f90080a = 7;
                                                        int i610 = gVar.r;
                                                        i20 = (i610 - gVar.K) & i27;
                                                        i21 = gVar.L - gVar.w;
                                                        if (i20 + i21 < i27) {
                                                            while (true) {
                                                                i22 = gVar.w;
                                                                if (i22 < gVar.L) {
                                                                    i23 = gVar.r;
                                                                    bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                                    gVar.f90085g--;
                                                                    gVar.w = i22 + 1;
                                                                    gVar.r = i23 + 1;
                                                                    if (i23 == i27) {
                                                                        i24 = 7;
                                                                        gVar.b = 7;
                                                                        gVar.X = gVar.P;
                                                                        gVar.W = 0;
                                                                        gVar.f90080a = 12;
                                                                    }
                                                                } else {
                                                                    i24 = 7;
                                                                }
                                                            }
                                                        } else {
                                                            while (true) {
                                                                i22 = gVar.w;
                                                                if (i22 < gVar.L) {
                                                                    i23 = gVar.r;
                                                                    bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                                    gVar.f90085g--;
                                                                    gVar.w = i22 + 1;
                                                                    gVar.r = i23 + 1;
                                                                    if (i23 == i27) {
                                                                        i24 = 7;
                                                                        gVar.b = 7;
                                                                        gVar.X = gVar.P;
                                                                        gVar.W = 0;
                                                                        gVar.f90080a = 12;
                                                                    }
                                                                } else {
                                                                    i24 = 7;
                                                                }
                                                            }
                                                        }
                                                        if (gVar.f90080a == i24) {
                                                            gVar.f90080a = 3;
                                                        }
                                                    } else {
                                                        gVar.f90080a = 9;
                                                    }
                                                } else {
                                                    gVar.f90080a = 3;
                                                }
                                            }
                                        } else {
                                            gVar.f90080a = i3;
                                        }
                                    }
                                    break;
                                }
                                int i511 = iArr5[2] << 2;
                                byte[] bArr10 = new byte[i511];
                                gVar.G = bArr10;
                                int iC3 = c(i511, bArr10, aVar);
                                jVar2.f4173a = 256;
                                jVar2.b = new int[iC * 1080];
                                jVar2.f4174c = new int[iC];
                                int i512 = iArr5[1];
                                jVar3.f4173a = 704;
                                jVar3.b = new int[i512 * 1080];
                                jVar3.f4174c = new int[i512];
                                jVar.f4173a = i46;
                                jVar.b = new int[iC3 * 1080];
                                jVar.f4174c = new int[iC3];
                                j.l(jVar2, aVar);
                                j.l(jVar3, aVar);
                                j.l(jVar, aVar);
                                gVar.A = 0;
                                gVar.B = 0;
                                int[] iArr12 = c.b;
                                byte b3 = gVar.y[0];
                                gVar.C = iArr12[b3];
                                i3 = 1;
                                gVar.D = iArr12[b3 + 1];
                                gVar.v = ((int[]) jVar2.f4174c)[0];
                                gVar.E = ((int[]) jVar3.f4174c)[0];
                                iArr2[4] = 1;
                                iArr2[2] = 1;
                                iArr2[0] = 1;
                                iArr2[5] = 0;
                                iArr2[3] = 0;
                                iArr2[1] = 0;
                                gVar.f90080a = 3;
                                if (gVar.f90085g > 0) {
                                    a.e(aVar);
                                    if (iArr3[i3] == 0) {
                                        b(gVar, i3);
                                        gVar.E = ((int[]) jVar3.f4174c)[iArr2[3]];
                                    }
                                    iArr3[i3] = iArr3[i3] - i3;
                                    a.b(aVar);
                                    int iG5 = g((int[]) jVar3.b, gVar.E, aVar);
                                    i4 = iG5 >>> 6;
                                    gVar.F = 0;
                                    if (i4 >= 2) {
                                        i4 -= 2;
                                        gVar.F = -1;
                                    }
                                    int i513 = c.f90072k[i4] + ((iG5 >>> 3) & 7);
                                    int i514 = c.f90073l[i4] + (iG5 & 7);
                                    gVar.x = a.d(aVar, c.f90069h[i513]) + c.f90068g[i513];
                                    gVar.L = a.d(aVar, c.f90071j[i514]) + c.f90070i[i514];
                                    c2 = 0;
                                    gVar.w = 0;
                                    gVar.f90080a = 6;
                                    if (gVar.u) {
                                        int i515 = gVar.r;
                                        i5 = bArr[(i515 - 1) & i27] & 255;
                                        i6 = bArr[(i515 - 2) & i27] & 255;
                                        while (true) {
                                            if (gVar.w < gVar.x) {
                                                a.e(aVar);
                                                if (iArr3[0] == 0) {
                                                    d(gVar);
                                                }
                                                byte[] bArr11 = gVar.z;
                                                int i516 = gVar.A;
                                                int[] iArr13 = c.f90063a;
                                                int i517 = bArr11[i516 + (iArr13[gVar.D + i6] | iArr13[gVar.C + i5])] & 255;
                                                iArr3[0] = iArr3[0] - 1;
                                                a.b(aVar);
                                                iG = g((int[]) jVar2.b, ((int[]) jVar2.f4174c)[i517], aVar);
                                                i7 = gVar.r;
                                                bArr[i7] = (byte) iG;
                                                gVar.w++;
                                                gVar.r = i7 + 1;
                                                if (i7 == i27) {
                                                    i8 = 6;
                                                    gVar.b = 6;
                                                    gVar.X = gVar.P;
                                                    gVar.W = 0;
                                                    gVar.f90080a = 12;
                                                } else {
                                                    int i518 = i5;
                                                    i5 = iG;
                                                    i6 = i518;
                                                }
                                            }
                                        }
                                        if (gVar.f90080a == i8) {
                                            i9 = gVar.f90085g - gVar.x;
                                            gVar.f90085g = i9;
                                            if (i9 <= 0) {
                                                if (gVar.F < 0) {
                                                    a.e(aVar);
                                                    if (iArr3[2] == 0) {
                                                        b(gVar, 2);
                                                        gVar.B = iArr2[5] << 2;
                                                    }
                                                    iArr3[2] = iArr3[2] - 1;
                                                    a.b(aVar);
                                                    int[] iArr14 = (int[]) jVar.b;
                                                    int[] iArr15 = (int[]) jVar.f4174c;
                                                    byte[] bArr12 = gVar.G;
                                                    int i519 = gVar.B;
                                                    i16 = gVar.L;
                                                    if (i16 > 4) {
                                                        i17 = 3;
                                                    } else {
                                                        i17 = i16 - 2;
                                                    }
                                                    iG2 = g(iArr14, iArr15[bArr12[i519 + i17] & 255], aVar);
                                                    gVar.F = iG2;
                                                    i18 = gVar.H;
                                                    if (iG2 >= i18) {
                                                        int i611 = iG2 - i18;
                                                        int i612 = gVar.I & i611;
                                                        int i613 = i611 >>> gVar.J;
                                                        gVar.F = i613;
                                                        int i614 = (i613 >>> 1) + 1;
                                                        gVar.F = i18 + i612 + ((a.d(aVar, i614) + ((((i613 & 1) + 2) << i614) - 4)) << gVar.J);
                                                    }
                                                }
                                                i10 = gVar.F;
                                                iArr = gVar.q;
                                                i11 = gVar.t;
                                                if (i10 < 16) {
                                                    i12 = iArr[(b[i10] + i11) & 3] + f90075c[i10];
                                                } else {
                                                    i12 = i10 - 15;
                                                }
                                                gVar.K = i12;
                                                if (i12 >= 0) {
                                                    f.a("Negative distance");
                                                    return;
                                                }
                                                i13 = gVar.s;
                                                i14 = gVar.N;
                                                if (i13 != i14) {
                                                    gVar.s = i14;
                                                } else {
                                                    gVar.s = i14;
                                                }
                                                gVar.M = gVar.r;
                                                if (i12 > gVar.s) {
                                                    if (i10 > 0) {
                                                        iArr[i11 & 3] = i12;
                                                        gVar.t = i11 + 1;
                                                    }
                                                    if (gVar.L <= gVar.f90085g) {
                                                        f.a("Invalid backward reference");
                                                        return;
                                                    }
                                                    gVar.w = 0;
                                                    gVar.f90080a = 7;
                                                    int i615 = gVar.r;
                                                    i20 = (i615 - gVar.K) & i27;
                                                    i21 = gVar.L - gVar.w;
                                                    if (i20 + i21 < i27) {
                                                        while (true) {
                                                            i22 = gVar.w;
                                                            if (i22 < gVar.L) {
                                                                i23 = gVar.r;
                                                                bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                                gVar.f90085g--;
                                                                gVar.w = i22 + 1;
                                                                gVar.r = i23 + 1;
                                                                if (i23 == i27) {
                                                                    i24 = 7;
                                                                    gVar.b = 7;
                                                                    gVar.X = gVar.P;
                                                                    gVar.W = 0;
                                                                    gVar.f90080a = 12;
                                                                }
                                                            } else {
                                                                i24 = 7;
                                                            }
                                                        }
                                                    } else {
                                                        while (true) {
                                                            i22 = gVar.w;
                                                            if (i22 < gVar.L) {
                                                                i23 = gVar.r;
                                                                bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                                gVar.f90085g--;
                                                                gVar.w = i22 + 1;
                                                                gVar.r = i23 + 1;
                                                                if (i23 == i27) {
                                                                    i24 = 7;
                                                                    gVar.b = 7;
                                                                    gVar.X = gVar.P;
                                                                    gVar.W = 0;
                                                                    gVar.f90080a = 12;
                                                                }
                                                            } else {
                                                                i24 = 7;
                                                            }
                                                        }
                                                    }
                                                    if (gVar.f90080a == i24) {
                                                        gVar.f90080a = 3;
                                                    }
                                                } else {
                                                    gVar.f90080a = 9;
                                                }
                                            } else {
                                                gVar.f90080a = 3;
                                            }
                                        }
                                        break;
                                    } else {
                                        while (gVar.w < gVar.x) {
                                            a.e(aVar);
                                            if (iArr3[c2] == 0) {
                                                d(gVar);
                                            }
                                            iArr3[c2] = iArr3[c2] - 1;
                                            a.b(aVar);
                                            bArr[gVar.r] = (byte) g((int[]) jVar2.b, gVar.v, aVar);
                                            gVar.w++;
                                            i19 = gVar.r;
                                            gVar.r = i19 + 1;
                                            if (i19 == i27) {
                                                gVar.b = 6;
                                                gVar.X = gVar.P;
                                                gVar.W = 0;
                                                gVar.f90080a = 12;
                                            } else {
                                                c2 = 0;
                                            }
                                        }
                                    }
                                    i8 = 6;
                                    if (gVar.f90080a == i8) {
                                        i9 = gVar.f90085g - gVar.x;
                                        gVar.f90085g = i9;
                                        if (i9 <= 0) {
                                            if (gVar.F < 0) {
                                                a.e(aVar);
                                                if (iArr3[2] == 0) {
                                                    b(gVar, 2);
                                                    gVar.B = iArr2[5] << 2;
                                                }
                                                iArr3[2] = iArr3[2] - 1;
                                                a.b(aVar);
                                                int[] iArr16 = (int[]) jVar.b;
                                                int[] iArr17 = (int[]) jVar.f4174c;
                                                byte[] bArr13 = gVar.G;
                                                int i5110 = gVar.B;
                                                i16 = gVar.L;
                                                if (i16 > 4) {
                                                    i17 = 3;
                                                } else {
                                                    i17 = i16 - 2;
                                                }
                                                iG2 = g(iArr16, iArr17[bArr13[i5110 + i17] & 255], aVar);
                                                gVar.F = iG2;
                                                i18 = gVar.H;
                                                if (iG2 >= i18) {
                                                    int i616 = iG2 - i18;
                                                    int i617 = gVar.I & i616;
                                                    int i618 = i616 >>> gVar.J;
                                                    gVar.F = i618;
                                                    int i619 = (i618 >>> 1) + 1;
                                                    gVar.F = i18 + i617 + ((a.d(aVar, i619) + ((((i618 & 1) + 2) << i619) - 4)) << gVar.J);
                                                }
                                            }
                                            i10 = gVar.F;
                                            iArr = gVar.q;
                                            i11 = gVar.t;
                                            if (i10 < 16) {
                                                i12 = iArr[(b[i10] + i11) & 3] + f90075c[i10];
                                            } else {
                                                i12 = i10 - 15;
                                            }
                                            gVar.K = i12;
                                            if (i12 >= 0) {
                                                f.a("Negative distance");
                                                return;
                                            }
                                            i13 = gVar.s;
                                            i14 = gVar.N;
                                            if (i13 != i14) {
                                                gVar.s = i14;
                                            } else {
                                                gVar.s = i14;
                                            }
                                            gVar.M = gVar.r;
                                            if (i12 > gVar.s) {
                                                if (i10 > 0) {
                                                    iArr[i11 & 3] = i12;
                                                    gVar.t = i11 + 1;
                                                }
                                                if (gVar.L <= gVar.f90085g) {
                                                    f.a("Invalid backward reference");
                                                    return;
                                                }
                                                gVar.w = 0;
                                                gVar.f90080a = 7;
                                                int i6110 = gVar.r;
                                                i20 = (i6110 - gVar.K) & i27;
                                                i21 = gVar.L - gVar.w;
                                                if (i20 + i21 < i27) {
                                                    while (true) {
                                                        i22 = gVar.w;
                                                        if (i22 < gVar.L) {
                                                            i23 = gVar.r;
                                                            bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                            gVar.f90085g--;
                                                            gVar.w = i22 + 1;
                                                            gVar.r = i23 + 1;
                                                            if (i23 == i27) {
                                                                i24 = 7;
                                                                gVar.b = 7;
                                                                gVar.X = gVar.P;
                                                                gVar.W = 0;
                                                                gVar.f90080a = 12;
                                                            }
                                                        } else {
                                                            i24 = 7;
                                                        }
                                                    }
                                                } else {
                                                    while (true) {
                                                        i22 = gVar.w;
                                                        if (i22 < gVar.L) {
                                                            i23 = gVar.r;
                                                            bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                            gVar.f90085g--;
                                                            gVar.w = i22 + 1;
                                                            gVar.r = i23 + 1;
                                                            if (i23 == i27) {
                                                                i24 = 7;
                                                                gVar.b = 7;
                                                                gVar.X = gVar.P;
                                                                gVar.W = 0;
                                                                gVar.f90080a = 12;
                                                            }
                                                        } else {
                                                            i24 = 7;
                                                        }
                                                    }
                                                }
                                                if (gVar.f90080a == i24) {
                                                    gVar.f90080a = 3;
                                                }
                                            } else {
                                                gVar.f90080a = 9;
                                            }
                                        } else {
                                            gVar.f90080a = 3;
                                        }
                                    }
                                } else {
                                    gVar.f90080a = i3;
                                }
                            } else {
                                int iMin = Math.min(i47 + 96, i48);
                                while (i47 < iMin) {
                                    gVar.y[i47] = (byte) (a.d(aVar, 2) << 1);
                                    i47++;
                                }
                                a.e(aVar);
                                c3 = 0;
                            }
                            break;
                        }
                        break;
                    case 3:
                        i3 = i29;
                        if (gVar.f90085g > 0) {
                            a.e(aVar);
                            if (iArr3[i3] == 0) {
                                b(gVar, i3);
                                gVar.E = ((int[]) jVar3.f4174c)[iArr2[3]];
                            }
                            iArr3[i3] = iArr3[i3] - i3;
                            a.b(aVar);
                            int iG6 = g((int[]) jVar3.b, gVar.E, aVar);
                            i4 = iG6 >>> 6;
                            gVar.F = 0;
                            if (i4 >= 2) {
                                i4 -= 2;
                                gVar.F = -1;
                            }
                            int i5111 = c.f90072k[i4] + ((iG6 >>> 3) & 7);
                            int i5112 = c.f90073l[i4] + (iG6 & 7);
                            gVar.x = a.d(aVar, c.f90069h[i5111]) + c.f90068g[i5111];
                            gVar.L = a.d(aVar, c.f90071j[i5112]) + c.f90070i[i5112];
                            c2 = 0;
                            gVar.w = 0;
                            gVar.f90080a = 6;
                            if (gVar.u) {
                                int i5113 = gVar.r;
                                i5 = bArr[(i5113 - 1) & i27] & 255;
                                i6 = bArr[(i5113 - 2) & i27] & 255;
                                while (true) {
                                    if (gVar.w < gVar.x) {
                                        a.e(aVar);
                                        if (iArr3[0] == 0) {
                                            d(gVar);
                                        }
                                        byte[] bArr14 = gVar.z;
                                        int i5114 = gVar.A;
                                        int[] iArr18 = c.f90063a;
                                        int i5115 = bArr14[i5114 + (iArr18[gVar.D + i6] | iArr18[gVar.C + i5])] & 255;
                                        iArr3[0] = iArr3[0] - 1;
                                        a.b(aVar);
                                        iG = g((int[]) jVar2.b, ((int[]) jVar2.f4174c)[i5115], aVar);
                                        i7 = gVar.r;
                                        bArr[i7] = (byte) iG;
                                        gVar.w++;
                                        gVar.r = i7 + 1;
                                        if (i7 == i27) {
                                            i8 = 6;
                                            gVar.b = 6;
                                            gVar.X = gVar.P;
                                            gVar.W = 0;
                                            gVar.f90080a = 12;
                                        } else {
                                            int i5116 = i5;
                                            i5 = iG;
                                            i6 = i5116;
                                        }
                                    }
                                }
                                if (gVar.f90080a == i8) {
                                    i9 = gVar.f90085g - gVar.x;
                                    gVar.f90085g = i9;
                                    if (i9 <= 0) {
                                        if (gVar.F < 0) {
                                            a.e(aVar);
                                            if (iArr3[2] == 0) {
                                                b(gVar, 2);
                                                gVar.B = iArr2[5] << 2;
                                            }
                                            iArr3[2] = iArr3[2] - 1;
                                            a.b(aVar);
                                            int[] iArr19 = (int[]) jVar.b;
                                            int[] iArr110 = (int[]) jVar.f4174c;
                                            byte[] bArr15 = gVar.G;
                                            int i5117 = gVar.B;
                                            i16 = gVar.L;
                                            if (i16 > 4) {
                                                i17 = 3;
                                            } else {
                                                i17 = i16 - 2;
                                            }
                                            iG2 = g(iArr19, iArr110[bArr15[i5117 + i17] & 255], aVar);
                                            gVar.F = iG2;
                                            i18 = gVar.H;
                                            if (iG2 >= i18) {
                                                int i6111 = iG2 - i18;
                                                int i6112 = gVar.I & i6111;
                                                int i6113 = i6111 >>> gVar.J;
                                                gVar.F = i6113;
                                                int i6114 = (i6113 >>> 1) + 1;
                                                gVar.F = i18 + i6112 + ((a.d(aVar, i6114) + ((((i6113 & 1) + 2) << i6114) - 4)) << gVar.J);
                                            }
                                        }
                                        i10 = gVar.F;
                                        iArr = gVar.q;
                                        i11 = gVar.t;
                                        if (i10 < 16) {
                                            i12 = iArr[(b[i10] + i11) & 3] + f90075c[i10];
                                        } else {
                                            i12 = i10 - 15;
                                        }
                                        gVar.K = i12;
                                        if (i12 >= 0) {
                                            f.a("Negative distance");
                                            return;
                                        }
                                        i13 = gVar.s;
                                        i14 = gVar.N;
                                        if (i13 != i14) {
                                            gVar.s = i14;
                                        } else {
                                            gVar.s = i14;
                                        }
                                        gVar.M = gVar.r;
                                        if (i12 > gVar.s) {
                                            if (i10 > 0) {
                                                iArr[i11 & 3] = i12;
                                                gVar.t = i11 + 1;
                                            }
                                            if (gVar.L <= gVar.f90085g) {
                                                f.a("Invalid backward reference");
                                                return;
                                            }
                                            gVar.w = 0;
                                            gVar.f90080a = 7;
                                            int i6115 = gVar.r;
                                            i20 = (i6115 - gVar.K) & i27;
                                            i21 = gVar.L - gVar.w;
                                            if (i20 + i21 < i27) {
                                                while (true) {
                                                    i22 = gVar.w;
                                                    if (i22 < gVar.L) {
                                                        i23 = gVar.r;
                                                        bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                        gVar.f90085g--;
                                                        gVar.w = i22 + 1;
                                                        gVar.r = i23 + 1;
                                                        if (i23 == i27) {
                                                            i24 = 7;
                                                            gVar.b = 7;
                                                            gVar.X = gVar.P;
                                                            gVar.W = 0;
                                                            gVar.f90080a = 12;
                                                        }
                                                    } else {
                                                        i24 = 7;
                                                    }
                                                }
                                            } else {
                                                while (true) {
                                                    i22 = gVar.w;
                                                    if (i22 < gVar.L) {
                                                        i23 = gVar.r;
                                                        bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                        gVar.f90085g--;
                                                        gVar.w = i22 + 1;
                                                        gVar.r = i23 + 1;
                                                        if (i23 == i27) {
                                                            i24 = 7;
                                                            gVar.b = 7;
                                                            gVar.X = gVar.P;
                                                            gVar.W = 0;
                                                            gVar.f90080a = 12;
                                                        }
                                                    } else {
                                                        i24 = 7;
                                                    }
                                                }
                                            }
                                            if (gVar.f90080a == i24) {
                                                gVar.f90080a = 3;
                                            }
                                        } else {
                                            gVar.f90080a = 9;
                                        }
                                    } else {
                                        gVar.f90080a = 3;
                                    }
                                }
                                break;
                            } else {
                                while (gVar.w < gVar.x) {
                                    a.e(aVar);
                                    if (iArr3[c2] == 0) {
                                        d(gVar);
                                    }
                                    iArr3[c2] = iArr3[c2] - 1;
                                    a.b(aVar);
                                    bArr[gVar.r] = (byte) g((int[]) jVar2.b, gVar.v, aVar);
                                    gVar.w++;
                                    i19 = gVar.r;
                                    gVar.r = i19 + 1;
                                    if (i19 == i27) {
                                        gVar.b = 6;
                                        gVar.X = gVar.P;
                                        gVar.W = 0;
                                        gVar.f90080a = 12;
                                    } else {
                                        c2 = 0;
                                    }
                                }
                            }
                            i8 = 6;
                            if (gVar.f90080a == i8) {
                                i9 = gVar.f90085g - gVar.x;
                                gVar.f90085g = i9;
                                if (i9 <= 0) {
                                    if (gVar.F < 0) {
                                        a.e(aVar);
                                        if (iArr3[2] == 0) {
                                            b(gVar, 2);
                                            gVar.B = iArr2[5] << 2;
                                        }
                                        iArr3[2] = iArr3[2] - 1;
                                        a.b(aVar);
                                        int[] iArr111 = (int[]) jVar.b;
                                        int[] iArr112 = (int[]) jVar.f4174c;
                                        byte[] bArr16 = gVar.G;
                                        int i5118 = gVar.B;
                                        i16 = gVar.L;
                                        if (i16 > 4) {
                                            i17 = 3;
                                        } else {
                                            i17 = i16 - 2;
                                        }
                                        iG2 = g(iArr111, iArr112[bArr16[i5118 + i17] & 255], aVar);
                                        gVar.F = iG2;
                                        i18 = gVar.H;
                                        if (iG2 >= i18) {
                                            int i6116 = iG2 - i18;
                                            int i6117 = gVar.I & i6116;
                                            int i6118 = i6116 >>> gVar.J;
                                            gVar.F = i6118;
                                            int i6119 = (i6118 >>> 1) + 1;
                                            gVar.F = i18 + i6117 + ((a.d(aVar, i6119) + ((((i6118 & 1) + 2) << i6119) - 4)) << gVar.J);
                                        }
                                    }
                                    i10 = gVar.F;
                                    iArr = gVar.q;
                                    i11 = gVar.t;
                                    if (i10 < 16) {
                                        i12 = iArr[(b[i10] + i11) & 3] + f90075c[i10];
                                    } else {
                                        i12 = i10 - 15;
                                    }
                                    gVar.K = i12;
                                    if (i12 >= 0) {
                                        f.a("Negative distance");
                                        return;
                                    }
                                    i13 = gVar.s;
                                    i14 = gVar.N;
                                    if (i13 != i14) {
                                        gVar.s = i14;
                                    } else {
                                        gVar.s = i14;
                                    }
                                    gVar.M = gVar.r;
                                    if (i12 > gVar.s) {
                                        if (i10 > 0) {
                                            iArr[i11 & 3] = i12;
                                            gVar.t = i11 + 1;
                                        }
                                        if (gVar.L <= gVar.f90085g) {
                                            f.a("Invalid backward reference");
                                            return;
                                        }
                                        gVar.w = 0;
                                        gVar.f90080a = 7;
                                        int i61110 = gVar.r;
                                        i20 = (i61110 - gVar.K) & i27;
                                        i21 = gVar.L - gVar.w;
                                        if (i20 + i21 < i27) {
                                            while (true) {
                                                i22 = gVar.w;
                                                if (i22 < gVar.L) {
                                                    i23 = gVar.r;
                                                    bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                    gVar.f90085g--;
                                                    gVar.w = i22 + 1;
                                                    gVar.r = i23 + 1;
                                                    if (i23 == i27) {
                                                        i24 = 7;
                                                        gVar.b = 7;
                                                        gVar.X = gVar.P;
                                                        gVar.W = 0;
                                                        gVar.f90080a = 12;
                                                    }
                                                } else {
                                                    i24 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i22 = gVar.w;
                                                if (i22 < gVar.L) {
                                                    i23 = gVar.r;
                                                    bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                    gVar.f90085g--;
                                                    gVar.w = i22 + 1;
                                                    gVar.r = i23 + 1;
                                                    if (i23 == i27) {
                                                        i24 = 7;
                                                        gVar.b = 7;
                                                        gVar.X = gVar.P;
                                                        gVar.W = 0;
                                                        gVar.f90080a = 12;
                                                    }
                                                } else {
                                                    i24 = 7;
                                                }
                                            }
                                        }
                                        if (gVar.f90080a == i24) {
                                            gVar.f90080a = 3;
                                        }
                                    } else {
                                        gVar.f90080a = 9;
                                    }
                                } else {
                                    gVar.f90080a = 3;
                                }
                            }
                        } else {
                            gVar.f90080a = i3;
                        }
                        break;
                    case 4:
                        bArr = bArr;
                        while (gVar.f90085g > 0) {
                            a.e(aVar);
                            a.d(aVar, 8);
                            gVar.f90085g--;
                        }
                        gVar.f90080a = 1;
                        break;
                    case 5:
                        byte[] bArr17 = gVar.f90082d;
                        int i70 = gVar.f90085g;
                        if (i70 > 0) {
                            int iMin2 = Math.min(gVar.P - gVar.r, i70);
                            int i71 = gVar.r;
                            if ((aVar.f90057g & 7) != 0) {
                                f.a("Unaligned copyBytes");
                                return;
                            }
                            int i72 = iMin2;
                            while (true) {
                                int i73 = aVar.f90057g;
                                if (i73 != 64 && i72 != 0) {
                                    bArr17[i71] = (byte) (aVar.f90056f >>> i73);
                                    aVar.f90057g = i73 + 8;
                                    i72--;
                                    i71++;
                                    bArr = bArr;
                                }
                            }
                            bArr = bArr;
                            if (i72 != 0) {
                                int iMin3 = Math.min(a.c(aVar), i72 >> 2);
                                if (iMin3 > 0) {
                                    int i74 = iMin3 << 2;
                                    System.arraycopy(aVar.f90052a, aVar.f90058h << 2, bArr17, i71, i74);
                                    i71 += i74;
                                    i72 -= i74;
                                    aVar.f90058h += iMin3;
                                }
                                if (i72 != 0) {
                                    if (a.c(aVar) > 0) {
                                        a.b(aVar);
                                        while (i72 != 0) {
                                            long j3 = aVar.f90056f;
                                            int i75 = aVar.f90057g;
                                            bArr17[i71] = (byte) (j3 >>> i75);
                                            aVar.f90057g = i75 + 8;
                                            i72--;
                                            i71++;
                                        }
                                        a.a(aVar, false);
                                    } else {
                                        while (i72 > 0) {
                                            try {
                                                int i76 = aVar.f90054d.read(bArr17, i71, i72);
                                                if (i76 == -1) {
                                                    throw new BrotliRuntimeException("Unexpected end of input");
                                                }
                                                i71 += i76;
                                                i72 -= i76;
                                            } catch (IOException e2) {
                                                throw new BrotliRuntimeException("Failed to read input", e2);
                                            }
                                        }
                                    }
                                }
                            }
                            gVar.f90085g -= iMin2;
                            int i77 = gVar.r + iMin2;
                            gVar.r = i77;
                            int i78 = gVar.P;
                            if (i77 == i78) {
                                gVar.b = 5;
                                gVar.X = i78;
                                gVar.W = 0;
                                gVar.f90080a = 12;
                            } else {
                                if (aVar.f90057g == 64) {
                                    a.e(aVar);
                                    a.a(aVar, false);
                                    a.b(aVar);
                                    a.b(aVar);
                                }
                                gVar.f90080a = 1;
                            }
                        } else {
                            if (aVar.f90057g == 64) {
                                a.e(aVar);
                                a.a(aVar, false);
                                a.b(aVar);
                                a.b(aVar);
                            }
                            gVar.f90080a = i29;
                            bArr = bArr;
                        }
                        break;
                    case 6:
                        bArr = bArr;
                        c2 = 0;
                        if (gVar.u) {
                            int i5119 = gVar.r;
                            i5 = bArr[(i5119 - 1) & i27] & 255;
                            i6 = bArr[(i5119 - 2) & i27] & 255;
                            while (true) {
                                if (gVar.w < gVar.x) {
                                    a.e(aVar);
                                    if (iArr3[0] == 0) {
                                        d(gVar);
                                    }
                                    byte[] bArr18 = gVar.z;
                                    int i51110 = gVar.A;
                                    int[] iArr113 = c.f90063a;
                                    int i51111 = bArr18[i51110 + (iArr113[gVar.D + i6] | iArr113[gVar.C + i5])] & 255;
                                    iArr3[0] = iArr3[0] - 1;
                                    a.b(aVar);
                                    iG = g((int[]) jVar2.b, ((int[]) jVar2.f4174c)[i51111], aVar);
                                    i7 = gVar.r;
                                    bArr[i7] = (byte) iG;
                                    gVar.w++;
                                    gVar.r = i7 + 1;
                                    if (i7 == i27) {
                                        i8 = 6;
                                        gVar.b = 6;
                                        gVar.X = gVar.P;
                                        gVar.W = 0;
                                        gVar.f90080a = 12;
                                    } else {
                                        int i51112 = i5;
                                        i5 = iG;
                                        i6 = i51112;
                                    }
                                }
                            }
                            if (gVar.f90080a == i8) {
                                i9 = gVar.f90085g - gVar.x;
                                gVar.f90085g = i9;
                                if (i9 <= 0) {
                                    if (gVar.F < 0) {
                                        a.e(aVar);
                                        if (iArr3[2] == 0) {
                                            b(gVar, 2);
                                            gVar.B = iArr2[5] << 2;
                                        }
                                        iArr3[2] = iArr3[2] - 1;
                                        a.b(aVar);
                                        int[] iArr114 = (int[]) jVar.b;
                                        int[] iArr115 = (int[]) jVar.f4174c;
                                        byte[] bArr19 = gVar.G;
                                        int i51113 = gVar.B;
                                        i16 = gVar.L;
                                        if (i16 > 4) {
                                            i17 = 3;
                                        } else {
                                            i17 = i16 - 2;
                                        }
                                        iG2 = g(iArr114, iArr115[bArr19[i51113 + i17] & 255], aVar);
                                        gVar.F = iG2;
                                        i18 = gVar.H;
                                        if (iG2 >= i18) {
                                            int i61111 = iG2 - i18;
                                            int i61112 = gVar.I & i61111;
                                            int i61113 = i61111 >>> gVar.J;
                                            gVar.F = i61113;
                                            int i61114 = (i61113 >>> 1) + 1;
                                            gVar.F = i18 + i61112 + ((a.d(aVar, i61114) + ((((i61113 & 1) + 2) << i61114) - 4)) << gVar.J);
                                        }
                                    }
                                    i10 = gVar.F;
                                    iArr = gVar.q;
                                    i11 = gVar.t;
                                    if (i10 < 16) {
                                        i12 = iArr[(b[i10] + i11) & 3] + f90075c[i10];
                                    } else {
                                        i12 = i10 - 15;
                                    }
                                    gVar.K = i12;
                                    if (i12 >= 0) {
                                        f.a("Negative distance");
                                        return;
                                    }
                                    i13 = gVar.s;
                                    i14 = gVar.N;
                                    if (i13 != i14) {
                                        gVar.s = i14;
                                    } else {
                                        gVar.s = i14;
                                    }
                                    gVar.M = gVar.r;
                                    if (i12 > gVar.s) {
                                        if (i10 > 0) {
                                            iArr[i11 & 3] = i12;
                                            gVar.t = i11 + 1;
                                        }
                                        if (gVar.L <= gVar.f90085g) {
                                            f.a("Invalid backward reference");
                                            return;
                                        }
                                        gVar.w = 0;
                                        gVar.f90080a = 7;
                                        int i61115 = gVar.r;
                                        i20 = (i61115 - gVar.K) & i27;
                                        i21 = gVar.L - gVar.w;
                                        if (i20 + i21 < i27) {
                                            while (true) {
                                                i22 = gVar.w;
                                                if (i22 < gVar.L) {
                                                    i23 = gVar.r;
                                                    bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                    gVar.f90085g--;
                                                    gVar.w = i22 + 1;
                                                    gVar.r = i23 + 1;
                                                    if (i23 == i27) {
                                                        i24 = 7;
                                                        gVar.b = 7;
                                                        gVar.X = gVar.P;
                                                        gVar.W = 0;
                                                        gVar.f90080a = 12;
                                                    }
                                                } else {
                                                    i24 = 7;
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                i22 = gVar.w;
                                                if (i22 < gVar.L) {
                                                    i23 = gVar.r;
                                                    bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                    gVar.f90085g--;
                                                    gVar.w = i22 + 1;
                                                    gVar.r = i23 + 1;
                                                    if (i23 == i27) {
                                                        i24 = 7;
                                                        gVar.b = 7;
                                                        gVar.X = gVar.P;
                                                        gVar.W = 0;
                                                        gVar.f90080a = 12;
                                                    }
                                                } else {
                                                    i24 = 7;
                                                }
                                            }
                                        }
                                        if (gVar.f90080a == i24) {
                                            gVar.f90080a = 3;
                                        }
                                    } else {
                                        gVar.f90080a = 9;
                                    }
                                } else {
                                    gVar.f90080a = 3;
                                }
                            }
                            break;
                        } else {
                            while (gVar.w < gVar.x) {
                                a.e(aVar);
                                if (iArr3[c2] == 0) {
                                    d(gVar);
                                }
                                iArr3[c2] = iArr3[c2] - 1;
                                a.b(aVar);
                                bArr[gVar.r] = (byte) g((int[]) jVar2.b, gVar.v, aVar);
                                gVar.w++;
                                i19 = gVar.r;
                                gVar.r = i19 + 1;
                                if (i19 == i27) {
                                    gVar.b = 6;
                                    gVar.X = gVar.P;
                                    gVar.W = 0;
                                    gVar.f90080a = 12;
                                } else {
                                    c2 = 0;
                                }
                            }
                        }
                        i8 = 6;
                        if (gVar.f90080a == i8) {
                            i9 = gVar.f90085g - gVar.x;
                            gVar.f90085g = i9;
                            if (i9 <= 0) {
                                if (gVar.F < 0) {
                                    a.e(aVar);
                                    if (iArr3[2] == 0) {
                                        b(gVar, 2);
                                        gVar.B = iArr2[5] << 2;
                                    }
                                    iArr3[2] = iArr3[2] - 1;
                                    a.b(aVar);
                                    int[] iArr116 = (int[]) jVar.b;
                                    int[] iArr117 = (int[]) jVar.f4174c;
                                    byte[] bArr110 = gVar.G;
                                    int i51114 = gVar.B;
                                    i16 = gVar.L;
                                    if (i16 > 4) {
                                        i17 = 3;
                                    } else {
                                        i17 = i16 - 2;
                                    }
                                    iG2 = g(iArr116, iArr117[bArr110[i51114 + i17] & 255], aVar);
                                    gVar.F = iG2;
                                    i18 = gVar.H;
                                    if (iG2 >= i18) {
                                        int i61116 = iG2 - i18;
                                        int i61117 = gVar.I & i61116;
                                        int i61118 = i61116 >>> gVar.J;
                                        gVar.F = i61118;
                                        int i61119 = (i61118 >>> 1) + 1;
                                        gVar.F = i18 + i61117 + ((a.d(aVar, i61119) + ((((i61118 & 1) + 2) << i61119) - 4)) << gVar.J);
                                    }
                                }
                                i10 = gVar.F;
                                iArr = gVar.q;
                                i11 = gVar.t;
                                if (i10 < 16) {
                                    i12 = iArr[(b[i10] + i11) & 3] + f90075c[i10];
                                } else {
                                    i12 = i10 - 15;
                                }
                                gVar.K = i12;
                                if (i12 >= 0) {
                                    f.a("Negative distance");
                                    return;
                                }
                                i13 = gVar.s;
                                i14 = gVar.N;
                                if (i13 != i14) {
                                    gVar.s = i14;
                                } else {
                                    gVar.s = i14;
                                }
                                gVar.M = gVar.r;
                                if (i12 > gVar.s) {
                                    if (i10 > 0) {
                                        iArr[i11 & 3] = i12;
                                        gVar.t = i11 + 1;
                                    }
                                    if (gVar.L <= gVar.f90085g) {
                                        f.a("Invalid backward reference");
                                        return;
                                    }
                                    gVar.w = 0;
                                    gVar.f90080a = 7;
                                    int i611110 = gVar.r;
                                    i20 = (i611110 - gVar.K) & i27;
                                    i21 = gVar.L - gVar.w;
                                    if (i20 + i21 < i27) {
                                        while (true) {
                                            i22 = gVar.w;
                                            if (i22 < gVar.L) {
                                                i23 = gVar.r;
                                                bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                gVar.f90085g--;
                                                gVar.w = i22 + 1;
                                                gVar.r = i23 + 1;
                                                if (i23 == i27) {
                                                    i24 = 7;
                                                    gVar.b = 7;
                                                    gVar.X = gVar.P;
                                                    gVar.W = 0;
                                                    gVar.f90080a = 12;
                                                }
                                            } else {
                                                i24 = 7;
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            i22 = gVar.w;
                                            if (i22 < gVar.L) {
                                                i23 = gVar.r;
                                                bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                                gVar.f90085g--;
                                                gVar.w = i22 + 1;
                                                gVar.r = i23 + 1;
                                                if (i23 == i27) {
                                                    i24 = 7;
                                                    gVar.b = 7;
                                                    gVar.X = gVar.P;
                                                    gVar.W = 0;
                                                    gVar.f90080a = 12;
                                                }
                                            } else {
                                                i24 = 7;
                                            }
                                        }
                                    }
                                    if (gVar.f90080a == i24) {
                                        gVar.f90080a = 3;
                                    }
                                } else {
                                    gVar.f90080a = 9;
                                }
                            } else {
                                gVar.f90080a = 3;
                            }
                        }
                        break;
                    case 7:
                        bArr = bArr;
                        int i611111 = gVar.r;
                        i20 = (i611111 - gVar.K) & i27;
                        i21 = gVar.L - gVar.w;
                        if (i20 + i21 < i27) {
                            while (true) {
                                i22 = gVar.w;
                                if (i22 < gVar.L) {
                                    i23 = gVar.r;
                                    bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                    gVar.f90085g--;
                                    gVar.w = i22 + 1;
                                    gVar.r = i23 + 1;
                                    if (i23 == i27) {
                                        i24 = 7;
                                        gVar.b = 7;
                                        gVar.X = gVar.P;
                                        gVar.W = 0;
                                        gVar.f90080a = 12;
                                    }
                                } else {
                                    i24 = 7;
                                }
                            }
                        } else {
                            while (true) {
                                i22 = gVar.w;
                                if (i22 < gVar.L) {
                                    i23 = gVar.r;
                                    bArr[i23] = bArr[(i23 - gVar.K) & i27];
                                    gVar.f90085g--;
                                    gVar.w = i22 + 1;
                                    gVar.r = i23 + 1;
                                    if (i23 == i27) {
                                        i24 = 7;
                                        gVar.b = 7;
                                        gVar.X = gVar.P;
                                        gVar.W = 0;
                                        gVar.f90080a = 12;
                                    }
                                } else {
                                    i24 = 7;
                                }
                            }
                        }
                        if (gVar.f90080a == i24) {
                            gVar.f90080a = 3;
                        }
                        break;
                    case 8:
                        int i79 = gVar.P;
                        System.arraycopy(bArr, i79, bArr, 0, gVar.M - i79);
                        gVar.f90080a = 3;
                        bArr = bArr;
                        break;
                    case 9:
                        int i80 = gVar.L;
                        if (i80 < 4 || i80 > 24) {
                            f.a("Invalid backward reference");
                            return;
                        }
                        int i81 = c.f90064c[i80];
                        int i82 = (gVar.K - gVar.s) - 1;
                        int i83 = c.f90065d[i80];
                        int i84 = i82 & ((i29 << i83) - 1);
                        int i85 = i82 >>> i83;
                        int i86 = (i84 * i80) + i81;
                        h[] hVarArr = h.f90092d;
                        if (i85 >= hVarArr.length) {
                            f.a("Invalid backward reference");
                            return;
                        }
                        int i87 = gVar.M;
                        byte[] bArr20 = e.f90079a;
                        h hVar = hVarArr[i85];
                        int i88 = i87;
                        for (byte b4 : hVar.f90093a) {
                            bArr[i88] = b4;
                            i88++;
                        }
                        int i89 = hVar.b;
                        int i90 = i89 >= 12 ? i89 - 11 : 0;
                        if (i90 > i80) {
                            i90 = i80;
                        }
                        int i91 = i86 + i90;
                        int i92 = (i80 - i90) - (i89 <= 9 ? i89 : 0);
                        int i93 = i92;
                        while (i93 > 0) {
                            bArr[i88] = bArr20[i91];
                            i93--;
                            i88++;
                            i91++;
                        }
                        if (i89 == 11 || i89 == 10) {
                            int i94 = i88 - i92;
                            if (i89 == 10) {
                                i92 = i29;
                            }
                            while (i92 > 0) {
                                byte b5 = bArr[i94];
                                int i95 = b5 & 255;
                                if (i95 < 192) {
                                    if (i95 >= 97 && i95 <= 122) {
                                        bArr[i94] = (byte) (b5 ^ 32);
                                    }
                                    i94++;
                                    i92--;
                                } else if (i95 < 224) {
                                    int i96 = i94 + 1;
                                    bArr[i96] = (byte) (bArr[i96] ^ 32);
                                    i94 += 2;
                                    i92 -= 2;
                                } else {
                                    int i97 = i94 + 2;
                                    bArr[i97] = (byte) (bArr[i97] ^ 5);
                                    i94 += 3;
                                    i92 -= 3;
                                }
                            }
                        }
                        byte[] bArr21 = hVar.f90094c;
                        for (byte b6 : bArr21) {
                            bArr[i88] = b6;
                            i88++;
                        }
                        int i98 = i88 - i87;
                        int i99 = gVar.M + i98;
                        gVar.M = i99;
                        gVar.r += i98;
                        gVar.f90085g -= i98;
                        int i100 = gVar.P;
                        if (i99 >= i100) {
                            gVar.b = 8;
                            gVar.X = i100;
                            gVar.W = 0;
                            gVar.f90080a = 12;
                        } else {
                            gVar.f90080a = 3;
                        }
                        bArr = bArr;
                        break;
                        break;
                    default:
                        throw new BrotliRuntimeException("Unexpected state " + gVar.f90080a);
                }
            } else {
                bArr = bArr;
                int i101 = gVar.S;
                if (i101 != 0) {
                    gVar.W += i101;
                    gVar.S = 0;
                }
                int iMin4 = Math.min(gVar.U - gVar.V, gVar.X - gVar.W);
                if (iMin4 != 0) {
                    System.arraycopy(gVar.f90082d, gVar.W, gVar.Y, gVar.T + gVar.V, iMin4);
                    gVar.V += iMin4;
                    gVar.W += iMin4;
                }
                if (gVar.V >= gVar.U) {
                    return;
                }
                int i102 = gVar.r;
                int i103 = gVar.N;
                if (i102 >= i103) {
                    gVar.s = i103;
                }
                gVar.r = i102 & i27;
                gVar.f90080a = gVar.b;
            }
            bArr = bArr;
            i26 = 1;
        }
    }

    public static void f(int i2, int[] iArr, int i3, a aVar) {
        int i4;
        int i5;
        int i6;
        a.e(aVar);
        int[] iArr2 = new int[i2];
        int iD = a.d(aVar, 2);
        char c2 = 3;
        boolean z = false;
        boolean z2 = true;
        if (iD == 1) {
            int i7 = i2 - 1;
            int[] iArr3 = new int[4];
            int iD2 = a.d(aVar, 2) + 1;
            int i8 = 0;
            while (i7 != 0) {
                i7 >>= 1;
                i8++;
            }
            for (int i9 = 0; i9 < iD2; i9++) {
                int iD3 = a.d(aVar, i8) % i2;
                iArr3[i9] = iD3;
                iArr2[iD3] = 2;
            }
            iArr2[iArr3[0]] = 1;
            if (iD2 != 1) {
                if (iD2 == 2) {
                    int i10 = iArr3[0];
                    int i11 = iArr3[1];
                    z = i10 != i11;
                    iArr2[i11] = 1;
                } else if (iD2 != 3) {
                    int i12 = iArr3[0];
                    int i13 = iArr3[1];
                    boolean z3 = (i12 == i13 || i12 == (i5 = iArr3[2]) || i12 == (i6 = iArr3[3]) || i13 == i5 || i13 == i6 || i5 == i6) ? false : true;
                    if (a.d(aVar, 1) == 1) {
                        iArr2[iArr3[2]] = 3;
                        iArr2[iArr3[3]] = 3;
                    } else {
                        iArr2[iArr3[0]] = 2;
                    }
                    z2 = z3;
                } else {
                    int i14 = iArr3[0];
                    int i15 = iArr3[1];
                    if (i14 != i15 && i14 != (i4 = iArr3[2]) && i15 != i4) {
                        z = true;
                    }
                }
                z2 = z;
            }
        } else {
            int[] iArr4 = new int[18];
            int i16 = 0;
            int i17 = 32;
            while (iD < 18 && i17 > 0) {
                int i18 = f90074a[iD];
                a.b(aVar);
                long j2 = aVar.f90056f;
                char c3 = c2;
                int i19 = aVar.f90057g;
                int i20 = f90076d[((int) (j2 >>> i19)) & 15];
                aVar.f90057g = i19 + (i20 >> 16);
                int i21 = i20 & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
                iArr4[i18] = i21;
                if (i21 != 0) {
                    i17 -= 32 >> i21;
                    i16++;
                }
                iD++;
                c2 = c3;
            }
            if (i16 != 1 && i17 != 0) {
                z2 = false;
            }
            int[] iArr5 = new int[32];
            a(0, iArr5, 5, iArr4, 18);
            int i22 = 8;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            int i26 = MessageValidator.MAX_MESSAGE_LEN;
            while (i23 < i2 && i26 > 0) {
                a.e(aVar);
                a.b(aVar);
                long j3 = aVar.f90056f;
                int i27 = aVar.f90057g;
                int i28 = iArr5[((int) (j3 >>> i27)) & 31];
                aVar.f90057g = i27 + (i28 >> 16);
                int i29 = i28 & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
                if (i29 < 16) {
                    int i30 = i23 + 1;
                    iArr2[i23] = i29;
                    if (i29 != 0) {
                        i26 -= MessageValidator.MAX_MESSAGE_LEN >> i29;
                        i22 = i29;
                    }
                    i23 = i30;
                    i25 = 0;
                } else {
                    int i31 = i29 - 14;
                    int i32 = i29 == 16 ? i22 : 0;
                    if (i24 != i32) {
                        i24 = i32;
                        i25 = 0;
                    }
                    int iD4 = a.d(aVar, i31) + 3 + (i25 > 0 ? (i25 - 2) << i31 : i25);
                    int i33 = iD4 - i25;
                    if (i23 + i33 > i2) {
                        f.a("symbol + repeatDelta > numSymbols");
                        return;
                    }
                    int i34 = 0;
                    while (i34 < i33) {
                        iArr2[i23] = i24;
                        i34++;
                        i23++;
                    }
                    if (i24 != 0) {
                        i26 -= i33 << (15 - i24);
                    }
                    i25 = iD4;
                }
            }
            if (i26 != 0) {
                f.a("Unused space");
                return;
            }
            int i35 = i2 - i23;
            int i36 = 0;
            while (i36 < i35) {
                int iMin = Math.min(i36 + 1024, i35) - i36;
                System.arraycopy(f90078f, 0, iArr2, i23 + i36, iMin);
                i36 += iMin;
            }
        }
        if (z2) {
            a(i3, iArr, 8, iArr2, i2);
        } else {
            f.a("Can't readHuffmanCode");
        }
    }

    public static int g(int[] iArr, int i2, a aVar) {
        long j2 = aVar.f90056f;
        int i3 = aVar.f90057g;
        int i4 = (int) (j2 >>> i3);
        int i5 = i2 + (i4 & 255);
        int i6 = iArr[i5];
        int i7 = i6 >> 16;
        int i8 = i6 & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
        if (i7 <= 8) {
            aVar.f90057g = i3 + i7;
            return i8;
        }
        int i9 = iArr[i5 + i8 + ((i4 & ((1 << i7) - 1)) >>> 8)];
        aVar.f90057g = (i9 >> 16) + 8 + i3;
        return i9 & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
    }
}
