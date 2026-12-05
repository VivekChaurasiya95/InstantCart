package org.jose4j.keys;

import androidx.core.view.d2;
import java.math.BigInteger;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final boolean a(char c2) {
        return '0' <= c2 && c2 < ':';
    }

    public static final String b(int i2, String str) {
        int iQ;
        if (str.length() >= i2 + 12) {
            int i3 = 0;
            if (StringsKt.L("+-", str.charAt(0)) && (iQ = StringsKt.Q(str, '-', 1, 4)) >= 12) {
                while (true) {
                    int i4 = i3 + 1;
                    if (str.charAt(i4) != '0') {
                        break;
                    }
                    i3 = i4;
                }
                if (iQ - i3 < 12) {
                    return StringsKt.Y(str, 1, iQ - 10).toString();
                }
            }
        }
        return str;
    }

    public static byte[] c(BigInteger bigInteger) {
        if (bigInteger.signum() >= 0) {
            byte[] byteArray = bigInteger.toByteArray();
            return (bigInteger.bitLength() % 8 == 0 && byteArray[0] == 0 && byteArray.length > 1) ? org.jose4j.lang.a.i(byteArray, 1, byteArray.length - 1) : byteArray;
        }
        d2.q(bigInteger, "Cannot convert negative values to an unsigned magnitude byte array: ");
        return null;
    }
}
