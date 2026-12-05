package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f89560a = {13, 41, 121, 337, 897, 2305};
    public static final byte[] b = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f89561c = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q[] f89562d = new q[0];

    public static q a(h hVar, q qVar) {
        if (hVar.i(qVar.f89751a)) {
            return hVar.g(qVar.f());
        }
        com.google.gson.internal.c.t("Point must be on the same curve");
        return null;
    }

    public static void b(q qVar) {
        h hVar = qVar.f89751a;
        if (hVar == null) {
            return;
        }
        BigInteger bigInteger = hVar.f89736d;
        hVar.p(qVar, "bc_wnaf", new com.airbnb.lottie.parser.l(Math.min(16, f(bigInteger == null ? hVar.k() + 1 : bigInteger.bitLength(), 16, f89560a) + 3), 8));
    }

    public static byte[] c(BigInteger bigInteger, int i2) {
        if (i2 == 2) {
            if (bigInteger.signum() != 0) {
                BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
                int iBitLength = bigIntegerAdd.bitLength();
                int i3 = iBitLength - 1;
                byte[] bArr = new byte[i3];
                BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
                int i4 = 1;
                while (i4 < i3) {
                    if (bigIntegerXor.testBit(i4)) {
                        bArr[i4 - 1] = (byte) (bigInteger.testBit(i4) ? -1 : 1);
                        i4++;
                    }
                    i4++;
                }
                bArr[iBitLength - 2] = 1;
                return bArr;
            }
        } else {
            if (i2 < 2 || i2 > 8) {
                com.google.gson.internal.c.t("'width' must be in the range [2, 8]");
                return null;
            }
            if (bigInteger.signum() != 0) {
                int iBitLength2 = bigInteger.bitLength() + 1;
                byte[] bArr2 = new byte[iBitLength2];
                int i5 = 1 << i2;
                int i6 = i5 - 1;
                int i7 = i5 >>> 1;
                int i8 = 0;
                int i9 = 0;
                boolean z = false;
                while (i8 <= bigInteger.bitLength()) {
                    if (bigInteger.testBit(i8) == z) {
                        i8++;
                    } else {
                        bigInteger = bigInteger.shiftRight(i8);
                        int iIntValue = bigInteger.intValue() & i6;
                        if (z) {
                            iIntValue++;
                        }
                        z = (iIntValue & i7) != 0;
                        if (z) {
                            iIntValue -= i5;
                        }
                        if (i9 > 0) {
                            i8--;
                        }
                        int i10 = i9 + i8;
                        bArr2[i10] = (byte) iIntValue;
                        i9 = i10 + 1;
                        i8 = i2;
                    }
                }
                if (iBitLength2 <= i9) {
                    return bArr2;
                }
                byte[] bArr3 = new byte[i9];
                System.arraycopy(bArr2, 0, bArr3, 0, i9);
                return bArr3;
            }
        }
        return b;
    }

    public static int d(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return 0;
        }
        return bigInteger.shiftLeft(1).add(bigInteger).xor(bigInteger).bitCount();
    }

    public static int f(int i2, int i3, int[] iArr) {
        int i4 = 0;
        while (i4 < iArr.length && i2 >= iArr[i4]) {
            i4++;
        }
        return Math.max(2, Math.min(i3, i4 + 2));
    }

    public static void g(q qVar) {
        if (qVar.i(false, false)) {
            return;
        }
        defpackage.e.f("Invalid result");
    }

    public static q h(q[] qVarArr, q[] qVarArr2, byte[] bArr, q[] qVarArr3, q[] qVarArr4, byte[] bArr2) {
        q qVarA;
        int iMax = Math.max(bArr.length, bArr2.length);
        q qVarL = qVarArr[0].f89751a.l();
        int i2 = iMax - 1;
        int i3 = 0;
        q qVarX = qVarL;
        while (i2 >= 0) {
            byte b2 = i2 < bArr.length ? bArr[i2] : (byte) 0;
            byte b3 = i2 < bArr2.length ? bArr2[i2] : (byte) 0;
            if ((b2 | b3) == 0) {
                i3++;
            } else {
                if (b2 != 0) {
                    qVarA = qVarL.a((b2 < 0 ? qVarArr2 : qVarArr)[Math.abs((int) b2) >>> 1]);
                } else {
                    qVarA = qVarL;
                }
                if (b3 != 0) {
                    qVarA = qVarA.a((b3 < 0 ? qVarArr4 : qVarArr3)[Math.abs((int) b3) >>> 1]);
                }
                if (i3 > 0) {
                    qVarX = qVarX.v(i3);
                    i3 = 0;
                }
                qVarX = qVarX.x(qVarA);
            }
            i2--;
        }
        return i3 > 0 ? qVarX.v(i3) : qVarX;
    }

    public static a0 k(int i2, q qVar) {
        h hVar = qVar.f89751a;
        return (a0) hVar.p(qVar, "bc_wnaf", new androidx.compose.foundation.lazy.staggeredgrid.j(i2, qVar, hVar));
    }

    public static q l(q qVar, BigInteger bigInteger) {
        BigInteger bigIntegerAbs = bigInteger.abs();
        q qVarL = qVar.f89751a.l();
        int iBitLength = bigIntegerAbs.bitLength();
        if (iBitLength > 0) {
            if (bigIntegerAbs.testBit(0)) {
                qVarL = qVar;
            }
            for (int i2 = 1; i2 < iBitLength; i2++) {
                qVar = qVar.w();
                if (bigIntegerAbs.testBit(i2)) {
                    qVarL = qVarL.a(qVar);
                }
            }
        }
        return bigInteger.signum() < 0 ? qVarL.m() : qVarL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static q m(q qVar, BigInteger bigInteger, q qVar2, BigInteger bigInteger2) {
        q qVarH;
        q qVarA;
        q qVarK;
        int i2;
        int[] iArr = f89560a;
        h hVar = qVar.f89751a;
        if (!hVar.i(qVar2.f89751a)) {
            com.google.gson.internal.c.t("Point must be on the same curve");
            return null;
        }
        q qVarM = hVar.m(qVar2);
        if ((hVar instanceof c) && ((c) hVar).t()) {
            q qVarA2 = qVar.l(bigInteger).a(qVarM.l(bigInteger2));
            g(qVarA2);
            return qVarA2;
        }
        org.bouncycastle.math.ec.endo.b bVar = hVar.f89739g;
        int i3 = 8;
        byte b2 = 1;
        byte b3 = 0;
        if (!(bVar instanceof org.bouncycastle.math.ec.endo.b)) {
            boolean z = bigInteger.signum() < 0;
            boolean z2 = bigInteger2.signum() < 0;
            BigInteger bigIntegerAbs = bigInteger.abs();
            BigInteger bigIntegerAbs2 = bigInteger2.abs();
            int iF = f(bigIntegerAbs.bitLength(), 8, iArr);
            int iF2 = f(bigIntegerAbs2.bitLength(), 8, iArr);
            a0 a0VarK = k(iF, qVar);
            h hVar2 = qVar.f89751a;
            a0 a0VarK2 = k(iF2, qVarM);
            int iO = in.swiggy.android.instamart_widgets.di.a.o(hVar2);
            if (z || z2 || bigInteger.bitLength() > iO || bigInteger2.bitLength() > iO || a0VarK.f89551a > 0 || a0VarK2.f89551a > 0) {
                qVarH = h(z ? a0VarK.f89553d : a0VarK.f89552c, z ? a0VarK.f89552c : a0VarK.f89553d, c(bigIntegerAbs, Math.min(8, a0VarK.f89555f)), z2 ? a0VarK2.f89553d : a0VarK2.f89552c, z2 ? a0VarK2.f89552c : a0VarK2.f89553d, c(bigIntegerAbs2, Math.min(8, a0VarK2.f89555f)));
            } else {
                int iO2 = in.swiggy.android.instamart_widgets.di.a.o(hVar2);
                if (bigInteger.bitLength() > iO2 || bigInteger2.bitLength() > iO2) {
                    defpackage.e.f("fixed-point comb doesn't support scalars larger than the curve order");
                    return null;
                }
                h hVar3 = qVar.f89751a;
                s sVar = (s) hVar3.p(qVar, "bc_fixed_point", new com.google.net.cronet.okhttptransport.b(hVar3, qVar));
                h hVar4 = qVarM.f89751a;
                s sVar2 = (s) hVar4.p(qVarM, "bc_fixed_point", new com.google.net.cronet.okhttptransport.b(hVar4, qVarM));
                b0 b0Var = sVar.b;
                b0 b0Var2 = sVar2.b;
                int i4 = sVar.f89775c;
                if (i4 != sVar2.f89775c) {
                    r rVar = new r(b3);
                    qVarA = rVar.K(qVar, bigInteger);
                    qVarK = rVar.K(qVarM, bigInteger2);
                } else {
                    int i5 = ((iO2 + i4) - 1) / i4;
                    q qVarL = hVar2.l();
                    int i6 = i4 * i5;
                    int[] iArrR = in.swiggy.android.orderdetails.utils.b.r(bigInteger, i6);
                    int[] iArrR2 = in.swiggy.android.orderdetails.utils.b.r(bigInteger2, i6);
                    int i7 = i6 - 1;
                    for (int i8 = 0; i8 < i5; i8++) {
                        int i9 = 0;
                        int i10 = 0;
                        for (int i11 = i7 - i8; i11 >= 0; i11 -= i5) {
                            int i12 = i11 >>> 5;
                            int i13 = i11 & 31;
                            int i14 = iArrR[i12] >>> i13;
                            i9 = ((i9 ^ (i14 >>> 1)) << 1) ^ i14;
                            int i15 = iArrR2[i12] >>> i13;
                            i10 = ((i10 ^ (i15 >>> 1)) << 1) ^ i15;
                        }
                        qVarL = qVarL.x(b0Var.j(i9).a(b0Var2.j(i10)));
                    }
                    qVarA = qVarL.a(sVar.f89774a);
                    qVarK = sVar2.f89774a;
                }
                qVarH = qVarA.a(qVarK);
            }
            g(qVarH);
            return qVarH;
        }
        q[] qVarArr = {qVar, qVarM};
        BigInteger[] bigIntegerArr = {bigInteger, bigInteger2};
        BigInteger bigInteger3 = qVarArr[0].f89751a.f89736d;
        int i16 = 4;
        BigInteger[] bigIntegerArr2 = new BigInteger[4];
        int i17 = 0;
        int i18 = 0;
        while (true) {
            if (i17 >= 2) {
                break;
            }
            BigInteger[] bigIntegerArrA = bVar.a(bigIntegerArr[i17].mod(bigInteger3));
            int i19 = i18 + 1;
            bigIntegerArr2[i18] = bigIntegerArrA[0];
            i18 += 2;
            bigIntegerArr2[i19] = bigIntegerArrA[1];
            i17++;
        }
        boolean[] zArr = new boolean[4];
        a0[] a0VarArr = new a0[4];
        byte[][] bArr = new byte[4][];
        in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = bVar.b;
        int i20 = 0;
        for (i2 = 2; i20 < i2; i2 = 2) {
            int i21 = i20 << 1;
            int i22 = i21 + 1;
            BigInteger bigInteger4 = bigIntegerArr2[i21];
            zArr[i21] = bigInteger4.signum() < 0 ? b2 : b3;
            byte b4 = b2;
            BigInteger bigIntegerAbs3 = bigInteger4.abs();
            BigInteger bigInteger5 = bigIntegerArr2[i22];
            zArr[i22] = bigInteger5.signum() < 0 ? b4 : b3;
            BigInteger bigIntegerAbs4 = bigInteger5.abs();
            byte b5 = b3;
            int iF3 = f(Math.max(bigIntegerAbs3.bitLength(), bigIntegerAbs4.bitLength()), i3, iArr);
            q qVar3 = qVarArr[i20];
            a0 a0VarK3 = k(iF3, qVar3);
            q[] qVarArr2 = qVarArr;
            boolean[] zArr2 = zArr;
            q qVar4 = ((org.bouncycastle.math.ec.endo.a) qVar3.f89751a.p(qVar3, "bc_endo", new in.swiggy.android.web.intentChooser.a(27, bVar, qVar3))).b;
            a0 a0Var = (a0) qVar4.f89751a.p(qVar4, "bc_wnaf", new in.swiggy.android.mndutils.m(27, a0VarK3, gVar));
            int iMin = Math.min(8, a0VarK3.f89555f);
            int iMin2 = Math.min(8, a0Var.f89555f);
            a0VarArr[i21] = a0VarK3;
            a0VarArr[i22] = a0Var;
            bArr[i21] = c(bigIntegerAbs3, iMin);
            bArr[i22] = c(bigIntegerAbs4, iMin2);
            i20++;
            b2 = b4;
            zArr = zArr2;
            b3 = b5;
            qVarArr = qVarArr2;
            i16 = 4;
            i3 = 8;
        }
        boolean[] zArr3 = zArr;
        byte b6 = b2;
        byte b7 = b3;
        int i23 = b7;
        int iMax = i23;
        while (i23 < i16) {
            iMax = Math.max(iMax, bArr[i23].length);
            i23++;
            i16 = 4;
        }
        q qVarL2 = a0VarArr[b7].f89552c[b7].f89751a.l();
        int i24 = iMax - 1;
        q qVarV = qVarL2;
        int i25 = b7;
        while (i24 >= 0) {
            q qVarA3 = qVarL2;
            for (int i26 = b7; i26 < 4; i26++) {
                byte[] bArr2 = bArr[i26];
                byte b8 = i24 < bArr2.length ? bArr2[i24] : b7;
                if (b8 != 0) {
                    int iAbs = Math.abs((int) b8);
                    a0 a0Var2 = a0VarArr[i26];
                    qVarA3 = qVarA3.a(((b8 < 0 ? b6 : b7) == zArr3[i26] ? a0Var2.f89552c : a0Var2.f89553d)[iAbs >>> 1]);
                }
            }
            if (qVarA3 == qVarL2) {
                i25++;
            } else {
                if (i25 > 0) {
                    qVarV = qVarV.v(i25);
                    i25 = b7;
                }
                qVarV = qVarV.x(qVarA3);
            }
            i24--;
        }
        if (i25 > 0) {
            qVarV = qVarV.v(i25);
        }
        g(qVarV);
        return qVarV;
    }

    public abstract int e();

    public abstract q i(int i2);

    public abstract q j(int i2);
}
