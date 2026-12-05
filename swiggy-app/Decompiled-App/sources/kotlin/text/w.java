package kotlin.text;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes3.dex */
public class w extends v {
    /* JADX WARN: Code duplicated, block: B:106:0x0121  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    public static final boolean e(String str) {
        char c2;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        String str2;
        boolean z4;
        boolean z5 = true;
        int length = str.length() - 1;
        int i3 = 0;
        while (true) {
            c2 = SafeJsonPrimitive.NULL_CHAR;
            if (i3 > length || str.charAt(i3) > ' ') {
                break;
            }
            i3++;
        }
        if (i3 > length) {
            return false;
        }
        while (length > i3 && str.charAt(length) <= ' ') {
            length--;
        }
        if (str.charAt(i3) == '+' || str.charAt(i3) == '-') {
            i3++;
        }
        if (i3 > length) {
            return false;
        }
        if (str.charAt(i3) != '0') {
            z = true;
            z2 = false;
        } else {
            int i4 = i3 + 1;
            if (i4 > length) {
                return true;
            }
            if ((str.charAt(i4) | SafeJsonPrimitive.NULL_CHAR) == 120) {
                int i5 = i3 + 2;
                int i6 = i5;
                while (true) {
                    if (i6 > length) {
                        z = z5;
                        break;
                    }
                    char cCharAt = str.charAt(i6);
                    z = z5;
                    if (((cCharAt - '0') & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH) >= 10 && (((cCharAt | SafeJsonPrimitive.NULL_CHAR) - 97) & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH) >= 6) {
                        break;
                    }
                    i6++;
                    z5 = z;
                }
                boolean z6 = i5 != i6 ? z : false;
                if (i6 <= length) {
                    if (str.charAt(i6) == '.') {
                        int i7 = i6 + 1;
                        int i8 = i7;
                        while (i8 <= length) {
                            char cCharAt2 = str.charAt(i8);
                            char c3 = c2;
                            if (((cCharAt2 - '0') & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH) >= 10 && (((cCharAt2 | SafeJsonPrimitive.NULL_CHAR) - 97) & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH) >= 6) {
                                break;
                            }
                            i8++;
                            c2 = c3;
                        }
                        z4 = i7 != i8 ? z : false;
                        i6 = i8;
                    } else {
                        z4 = false;
                    }
                    if (z6 || z4) {
                        i3 = i6;
                    }
                    if (i3 != -1 || i3 > length) {
                        return false;
                    }
                    z2 = z;
                }
                i3 = -1;
                if (i3 != -1) {
                }
                return false;
            }
            z = true;
            z2 = false;
        }
        if (!z2) {
            int i9 = i3;
            while (i9 <= length && ((str.charAt(i9) - '0') & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH) < 10) {
                i9++;
            }
            boolean z7 = i3 != i9 ? z : false;
            if (i9 > length) {
                i3 = i9;
            } else {
                if (str.charAt(i9) == '.') {
                    int i10 = i9 + 1;
                    i2 = i10;
                    while (i2 <= length && ((str.charAt(i2) - '0') & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH) < 10) {
                        i2++;
                    }
                    if (i10 != i2) {
                        z3 = z;
                    }
                    if (!z7 || z3) {
                        i3 = i2;
                    } else {
                        if (length == i2 + 2) {
                            str2 = "NaN";
                        } else {
                            str2 = length == i2 + 7 ? "Infinity" : null;
                        }
                        i3 = (str2 != null && StringsKt.P(i2, str, str2, false) == i2) ? length + 1 : -1;
                    }
                } else {
                    i2 = i9;
                }
                z3 = false;
                if (z7) {
                    i3 = i2;
                } else {
                    i3 = i2;
                }
            }
            if (i3 == -1) {
                return false;
            }
            if (i3 > length) {
                return z;
            }
        }
        int i11 = i3 + 1;
        int iCharAt = str.charAt(i3) | SafeJsonPrimitive.NULL_CHAR;
        if (iCharAt != (z2 ? 112 : 101)) {
            if (z2 || (!(iCharAt == 102 || iCharAt == 100) || i11 <= length)) {
                return false;
            }
            return z;
        }
        if (i11 > length) {
            return false;
        }
        if ((str.charAt(i11) == '+' || str.charAt(i11) == '-') && (i11 = i3 + 2) > length) {
            return false;
        }
        while (i11 <= length && ((str.charAt(i11) - '0') & Blake2xsDigest.UNKNOWN_DIGEST_LENGTH) < 10) {
            i11++;
        }
        if (i11 > length) {
            return z;
        }
        if (i11 != length) {
            return false;
        }
        int iCharAt2 = str.charAt(i11) | SafeJsonPrimitive.NULL_CHAR;
        if (iCharAt2 == 102 || iCharAt2 == 100) {
            return z;
        }
        return false;
    }

    public static Double f(String str) {
        str.getClass();
        try {
            if (e(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    public static Float g(String str) {
        str.getClass();
        try {
            if (e(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }
}
