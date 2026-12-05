package com.nimbusds.jose.util;

import com.facebook.appevents.iap.t;
import com.google.gson.internal.c;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class Base64 implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25070a;

    public Base64(String str) {
        if (str != null) {
            this.f25070a = str;
        } else {
            c.t("The Base64 value must not be null");
            throw null;
        }
    }

    public final byte[] a() {
        char c2;
        String str = this.f25070a;
        if (str == null || str.isEmpty()) {
            return new byte[0];
        }
        byte[] bytes = str.getBytes(a.f25071a);
        int length = bytes.length;
        long j2 = (((long) length) * 6) >> 3;
        int i2 = (int) j2;
        if (i2 != j2) {
            throw new IllegalArgumentException(j2 + " cannot be cast to int without changing its value.");
        }
        byte[] bArr = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        while (i3 < bytes.length) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < 4 && i3 < length) {
                int i7 = i3 + 1;
                byte b = bytes[i3];
                int iV = t.V(b, 64) & t.W(b, 91);
                int iV2 = t.V(b, 96) & t.W(b, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
                int iV3 = t.V(b, 47) & t.W(b, 58);
                int iU = t.U(b, 45) | t.U(b, 43);
                int iU2 = t.U(b, 47) | t.U(b, 95);
                byte[] bArr2 = bytes;
                int iX = t.X(iV2, b - 71, 0) | t.X(iV, b - 65, 0) | t.X(iV3, b + 4, 0) | t.X(iU, 62, 0) | t.X(iU2, 63, 0) | t.X(iV | iV2 | iV3 | iU | iU2, 0, -1);
                if (iX >= 0) {
                    i6 |= iX << (18 - (i5 * 6));
                    i5++;
                }
                i3 = i7;
                bytes = bArr2;
            }
            byte[] bArr3 = bytes;
            if (i5 >= 2) {
                int i8 = i4 + 1;
                bArr[i4] = (byte) (i6 >> 16);
                c2 = 3;
                if (i5 >= 3) {
                    int i9 = i4 + 2;
                    bArr[i8] = (byte) (i6 >> 8);
                    if (i5 >= 4) {
                        i4 += 3;
                        bArr[i9] = (byte) i6;
                    } else {
                        i4 = i9;
                    }
                } else {
                    i4 = i8;
                }
            } else {
                c2 = 3;
            }
            bytes = bArr3;
        }
        return Arrays.copyOf(bArr, i4);
    }

    public final BigInteger b() {
        return new BigInteger(1, a());
    }

    public boolean equals(Object obj) {
        return (obj instanceof Base64) && this.f25070a.equals(obj.toString());
    }

    public final int hashCode() {
        return this.f25070a.hashCode();
    }

    public final String toString() {
        return this.f25070a;
    }
}
