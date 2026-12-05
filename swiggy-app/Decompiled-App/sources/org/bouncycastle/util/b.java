package org.bouncycastle.util;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f90040a = BigInteger.valueOf(0);
    public static final BigInteger b = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f90041c = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f90042d = BigInteger.valueOf(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f90043e = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f90044f = BigInteger.valueOf(743).bitLength();

    public static void a(BigInteger bigInteger, byte[] bArr, int i2, int i3) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i3) {
            System.arraycopy(byteArray, 0, bArr, i2, i3);
            return;
        }
        int i4 = byteArray[0] == 0 ? 1 : 0;
        int length = byteArray.length - i4;
        if (length > i3) {
            com.google.gson.internal.c.t("standard length exceeded for value");
            return;
        }
        int i5 = (i3 - length) + i2;
        Arrays.fill(bArr, i2, i5, (byte) 0);
        System.arraycopy(byteArray, i4, bArr, i5, length);
    }

    public static byte[] b(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] != 0) {
            return byteArray;
        }
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 1, bArr, 0, length);
        return bArr;
    }

    public static byte[] c(BigInteger bigInteger, int i2) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i2) {
            return byteArray;
        }
        int i3 = byteArray[0] == 0 ? 1 : 0;
        int length = byteArray.length - i3;
        if (length > i2) {
            com.google.gson.internal.c.t("standard length exceeded for value");
            return null;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(byteArray, i3, bArr, i2 - length, length);
        return bArr;
    }

    public static byte[] d(SecureRandom secureRandom, int i2) {
        if (i2 < 1) {
            com.google.gson.internal.c.t("bitLength must be at least 1");
            return null;
        }
        int i3 = (i2 + 7) / 8;
        byte[] bArr = new byte[i3];
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & ((byte) (255 >>> ((i3 * 8) - i2))));
        return bArr;
    }

    public static BigInteger e(SecureRandom secureRandom, int i2) {
        return new BigInteger(1, d(secureRandom, i2));
    }

    public static BigInteger f(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        int iCompareTo = bigInteger.compareTo(bigInteger2);
        if (iCompareTo >= 0) {
            if (iCompareTo <= 0) {
                return bigInteger;
            }
            com.google.gson.internal.c.t("'min' may not be greater than 'max'");
            return null;
        }
        if (bigInteger.bitLength() > bigInteger2.bitLength() / 2) {
            return f(f90040a, bigInteger2.subtract(bigInteger), secureRandom).add(bigInteger);
        }
        for (int i2 = 0; i2 < 1000; i2++) {
            BigInteger bigIntegerE = e(secureRandom, bigInteger2.bitLength());
            if (bigIntegerE.compareTo(bigInteger) >= 0 && bigIntegerE.compareTo(bigInteger2) <= 0) {
                return bigIntegerE;
            }
        }
        return e(secureRandom, bigInteger2.subtract(bigInteger).bitLength() - 1).add(bigInteger);
    }

    public static BigInteger g(int i2, int i3, SecureRandom secureRandom) {
        BigInteger bigInteger;
        if (i2 < 2) {
            com.google.gson.internal.c.t("bitLength < 2");
            return null;
        }
        BigInteger bigInteger2 = f90041c;
        if (i2 == 2) {
            return secureRandom.nextInt() < 0 ? bigInteger2 : f90042d;
        }
        do {
            byte[] bArrD = d(secureRandom, i2);
            bArrD[0] = (byte) (((byte) (1 << (7 - ((bArrD.length * 8) - i2)))) | bArrD[0]);
            int length = bArrD.length - 1;
            bArrD[length] = (byte) (bArrD[length] | 1);
            bigInteger = new BigInteger(1, bArrD);
            if (i2 > f90044f) {
                while (!bigInteger.gcd(f90043e).equals(b)) {
                    bigInteger = bigInteger.add(bigInteger2);
                }
            }
        } while (!bigInteger.isProbablePrime(i3));
        return bigInteger;
    }

    public static BigInteger h(int i2, byte[] bArr, int i3) {
        if (i2 != 0 || i3 != bArr.length) {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, i2, bArr2, 0, i3);
            bArr = bArr2;
        }
        return new BigInteger(1, bArr);
    }

    public static int i(BigInteger bigInteger) {
        return (bigInteger.bitLength() + 7) / 8;
    }

    public static BigInteger j(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!bigInteger.testBit(0)) {
            com.google.gson.internal.c.t("'M' must be odd");
            return null;
        }
        if (bigInteger.signum() != 1) {
            kotlinx.io.a.C("BigInteger: modulus not positive");
            return null;
        }
        if (bigInteger2.signum() < 0 || bigInteger2.compareTo(bigInteger) >= 0) {
            bigInteger2 = bigInteger2.mod(bigInteger);
        }
        int iBitLength = bigInteger.bitLength();
        int[] iArrR = in.swiggy.android.orderdetails.utils.b.r(bigInteger, iBitLength);
        int[] iArrR2 = in.swiggy.android.orderdetails.utils.b.r(bigInteger2, iBitLength);
        int length = iArrR.length;
        int[] iArr = new int[length];
        if (in.swiggy.android.feature.egregiouscart.d.f0(iArrR, iArrR2, iArr) != 0) {
            return in.swiggy.android.orderdetails.utils.b.h0(length, iArr);
        }
        kotlinx.io.a.C("BigInteger not invertible.");
        return null;
    }

    public static BigInteger k(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!bigInteger.testBit(0)) {
            com.google.gson.internal.c.t("'M' must be odd");
            return null;
        }
        if (bigInteger.signum() != 1) {
            kotlinx.io.a.C("BigInteger: modulus not positive");
            return null;
        }
        BigInteger bigInteger3 = b;
        if (bigInteger.equals(bigInteger3)) {
            return f90040a;
        }
        if (bigInteger2.signum() < 0 || bigInteger2.compareTo(bigInteger) >= 0) {
            bigInteger2 = bigInteger2.mod(bigInteger);
        }
        if (bigInteger2.equals(bigInteger3)) {
            return bigInteger3;
        }
        int iBitLength = bigInteger.bitLength();
        int[] iArrR = in.swiggy.android.orderdetails.utils.b.r(bigInteger, iBitLength);
        int[] iArrR2 = in.swiggy.android.orderdetails.utils.b.r(bigInteger2, iBitLength);
        int length = iArrR.length;
        int[] iArr = new int[length];
        if (in.swiggy.android.feature.egregiouscart.d.g0(iArrR, iArrR2, iArr)) {
            return in.swiggy.android.orderdetails.utils.b.h0(length, iArr);
        }
        kotlinx.io.a.C("BigInteger not invertible.");
        return null;
    }
}
