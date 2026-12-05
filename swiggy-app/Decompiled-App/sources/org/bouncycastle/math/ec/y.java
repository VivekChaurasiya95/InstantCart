package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f89780a;
    public static final BigInteger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final in.swiggy.android.mndutils.n[] f89781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[][] f89782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final in.swiggy.android.mndutils.n[] f89783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[][] f89784f;

    static {
        BigInteger bigInteger = a.b;
        BigInteger bigIntegerNegate = bigInteger.negate();
        f89780a = bigIntegerNegate;
        b = a.f89547c.negate();
        BigInteger bigIntegerNegate2 = a.f89548d.negate();
        BigInteger bigInteger2 = a.f89546a;
        boolean z = false;
        int i2 = 27;
        f89781c = new in.swiggy.android.mndutils.n[]{null, new in.swiggy.android.mndutils.n(bigInteger, bigInteger2, z, i2), null, new in.swiggy.android.mndutils.n(bigIntegerNegate2, bigIntegerNegate, z, i2), null, new in.swiggy.android.mndutils.n(bigIntegerNegate, bigIntegerNegate, z, i2), null, new in.swiggy.android.mndutils.n(bigInteger, bigIntegerNegate, z, i2), null};
        f89782d = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, 1}};
        f89783e = new in.swiggy.android.mndutils.n[]{null, new in.swiggy.android.mndutils.n(bigInteger, bigInteger2, z, i2), null, new in.swiggy.android.mndutils.n(bigIntegerNegate2, bigInteger, z, i2), null, new in.swiggy.android.mndutils.n(bigIntegerNegate, bigInteger, z, i2), null, new in.swiggy.android.mndutils.n(bigInteger, bigInteger, z, i2), null};
        f89784f = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, -1}};
    }

    public static x a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte b2, int i2) {
        int i3 = (i2 + 5) / 2;
        BigInteger bigIntegerMultiply = bigInteger2.multiply(bigInteger.shiftRight(((i2 - (i3 + 10)) - 2) + b2));
        BigInteger bigIntegerAdd = bigIntegerMultiply.add(bigInteger3.multiply(bigIntegerMultiply.shiftRight(i2)));
        BigInteger bigIntegerShiftRight = bigIntegerAdd.shiftRight(i3);
        if (bigIntegerAdd.testBit(i3 - 1)) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(a.b);
        }
        return new x(bigIntegerShiftRight, 10);
    }

    public static BigInteger[] b(byte b2, int i2, boolean z) {
        BigInteger bigInteger;
        BigInteger bigIntegerSubtract;
        if (b2 != 1 && b2 != -1) {
            com.google.gson.internal.c.t("mu must be 1 or -1");
            return null;
        }
        if (z) {
            bigInteger = a.f89547c;
            bigIntegerSubtract = BigInteger.valueOf(b2);
        } else {
            bigInteger = a.f89546a;
            bigIntegerSubtract = a.b;
        }
        int i3 = 1;
        while (i3 < i2) {
            i3++;
            BigInteger bigInteger2 = bigIntegerSubtract;
            bigIntegerSubtract = (b2 == 1 ? bigIntegerSubtract : bigIntegerSubtract.negate()).subtract(bigInteger.shiftLeft(1));
            bigInteger = bigInteger2;
        }
        return new BigInteger[]{bigInteger, bigIntegerSubtract};
    }

    public static BigInteger[] c(c cVar) {
        int i2;
        if (!cVar.t()) {
            com.google.gson.internal.c.t("si is defined for Koblitz curves only");
            return null;
        }
        int iK = cVar.k();
        int iIntValue = cVar.b.t().intValue();
        byte b2 = (byte) (iIntValue == 0 ? -1 : 1);
        BigInteger bigInteger = cVar.f89737e;
        if (bigInteger != null) {
            if (bigInteger.equals(a.f89547c)) {
                i2 = 1;
            } else if (bigInteger.equals(a.f89549e)) {
                i2 = 2;
            }
            BigInteger[] bigIntegerArrB = b(b2, (iK + 3) - iIntValue, false);
            if (b2 == 1) {
                bigIntegerArrB[0] = bigIntegerArrB[0].negate();
                bigIntegerArrB[1] = bigIntegerArrB[1].negate();
            }
            BigInteger bigInteger2 = a.b;
            return new BigInteger[]{bigInteger2.add(bigIntegerArrB[1]).shiftRight(i2), bigInteger2.add(bigIntegerArrB[0]).shiftRight(i2).negate()};
        }
        com.google.gson.internal.c.t("h (Cofactor) must be 2 or 4");
        return null;
    }
}
