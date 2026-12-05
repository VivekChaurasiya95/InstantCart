package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f89779a;
    public final int b;

    public x(BigInteger bigInteger, int i2) {
        if (i2 < 0) {
            com.google.gson.internal.c.t("scale may not be negative");
            throw null;
        }
        this.f89779a = bigInteger;
        this.b = i2;
    }

    public final x a(x xVar) {
        int i2 = xVar.b;
        int i3 = this.b;
        if (i3 == i2) {
            return new x(this.f89779a.add(xVar.f89779a), i3);
        }
        com.google.gson.internal.c.t("Only SimpleBigDecimal of same scale allowed in arithmetic operations");
        return null;
    }

    public final int b(BigInteger bigInteger) {
        return this.f89779a.compareTo(bigInteger.shiftLeft(this.b));
    }

    public final BigInteger c() {
        BigInteger bigInteger = a.b;
        x xVar = new x(bigInteger, 1);
        int i2 = this.b;
        if (i2 < 0) {
            com.google.gson.internal.c.t("scale may not be negative");
            return null;
        }
        if (i2 != 1) {
            xVar = new x(bigInteger.shiftLeft(i2 - 1), i2);
        }
        x xVarA = a(xVar);
        return xVarA.f89779a.shiftRight(xVarA.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f89779a.equals(xVar.f89779a) && this.b == xVar.b;
    }

    public final int hashCode() {
        return this.b ^ this.f89779a.hashCode();
    }

    public final String toString() {
        BigInteger bigInteger = this.f89779a;
        int i2 = this.b;
        if (i2 == 0) {
            return bigInteger.toString();
        }
        BigInteger bigIntegerShiftRight = bigInteger.shiftRight(i2);
        BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(i2));
        if (bigInteger.signum() == -1) {
            bigIntegerSubtract = a.b.shiftLeft(i2).subtract(bigIntegerSubtract);
        }
        if (bigIntegerShiftRight.signum() == -1 && !bigIntegerSubtract.equals(a.f89546a)) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(a.b);
        }
        String string = bigIntegerShiftRight.toString();
        char[] cArr = new char[i2];
        String string2 = bigIntegerSubtract.toString(2);
        int length = string2.length();
        int i3 = i2 - length;
        for (int i4 = 0; i4 < i3; i4++) {
            cArr[i4] = '0';
        }
        for (int i5 = 0; i5 < length; i5++) {
            cArr[i3 + i5] = string2.charAt(i5);
        }
        String str = new String(cArr);
        StringBuffer stringBuffer = new StringBuffer(string);
        stringBuffer.append(CLConstants.DOT_SALT_DELIMETER);
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
