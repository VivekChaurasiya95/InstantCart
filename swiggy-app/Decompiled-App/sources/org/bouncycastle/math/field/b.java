package org.bouncycastle.math.field;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f89787a = new e(BigInteger.valueOf(2));
    public static final e b = new e(BigInteger.valueOf(3));

    public static d a(int[] iArr) {
        String str;
        if (iArr[0] == 0) {
            for (int i2 = 1; i2 < iArr.length; i2++) {
                if (iArr[i2] <= iArr[i2 - 1]) {
                    str = "Polynomial exponents must be monotonically increasing";
                }
            }
            return new d(f89787a, new c(iArr));
        }
        str = "Irreducible polynomials in GF(2) must have constant term";
        com.google.gson.internal.c.t(str);
        return null;
    }
}
