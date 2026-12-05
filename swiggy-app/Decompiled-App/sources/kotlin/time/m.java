package kotlin.time;

import defpackage.w;
import kotlin.jvm.functions.Function1;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f87584a = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    public static final int[] b = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f87585c = {3, 6};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f87586d = {1, 2, 4, 5, 7, 8};

    public static final String a(Instant instant) {
        long j2;
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        instant.getClass();
        long j3 = instant.f87571a;
        long j4 = j3 / 86400;
        if ((j3 ^ 86400) < 0 && j4 * 86400 != j3) {
            j4--;
        }
        long j5 = j3 % 86400;
        int i2 = (int) (j5 + (86400 & (((j5 ^ 86400) & ((-j5) | j5)) >> 63)));
        long j6 = 719468 + j4;
        if (j6 < 0) {
            long j7 = ((j4 + 719469) / 146097) - 1;
            j2 = j7 * 400;
            j6 += (-j7) * 146097;
        } else {
            j2 = 0;
        }
        long j8 = ((400 * j6) + 591) / 146097;
        long j9 = j6 - ((j8 / 400) + (((j8 / 4) + (365 * j8)) - (j8 / 100)));
        if (j9 < 0) {
            j8--;
            j9 = j6 - ((j8 / 400) + (((j8 / 4) + (365 * j8)) - (j8 / 100)));
        }
        int i3 = (int) j9;
        int i4 = ((i3 * 5) + 2) / 153;
        int i5 = ((i4 + 2) % 12) + 1;
        int i6 = (i3 - (((i4 * 306) + 5) / 10)) + 1;
        int i7 = (int) (j8 + j2 + ((long) (i4 / 10)));
        int i8 = i2 / 3600;
        int i9 = i2 - (i8 * 3600);
        int i10 = i9 / 60;
        int i11 = i9 - (i10 * 60);
        int i12 = instant.b;
        int i13 = 0;
        if (Math.abs(i7) < 1000) {
            StringBuilder sb2 = new StringBuilder();
            if (i7 >= 0) {
                sb2.append(i7 + 10000);
                sb2.deleteCharAt(0).getClass();
            } else {
                sb2.append(i7 - 10000);
                sb2.deleteCharAt(1).getClass();
            }
            sb.append((CharSequence) sb2);
        } else {
            if (i7 >= 10000) {
                sb.append('+');
            }
            sb.append(i7);
        }
        sb.append('-');
        c(sb, sb, i5);
        sb.append('-');
        c(sb, sb, i6);
        sb.append('T');
        c(sb, sb, i8);
        sb.append(':');
        c(sb, sb, i10);
        sb.append(':');
        c(sb, sb, i11);
        if (i12 != 0) {
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            while (true) {
                int i14 = i13 + 1;
                iArr = f87584a;
                if (i12 % iArr[i14] != 0) {
                    break;
                }
                i13 = i14;
            }
            int i15 = i13 - (i13 % 3);
            String strValueOf = String.valueOf((i12 / iArr[i15]) + iArr[9 - i15]);
            strValueOf.getClass();
            sb.append(strValueOf.substring(1));
        }
        sb.append('Z');
        return sb.toString();
    }

    public static final p b(CharSequence charSequence) {
        int i2;
        int i3;
        int iA;
        int i4;
        char cCharAt;
        char cCharAt2;
        if (charSequence.length() == 0) {
            return new n(charSequence, "An empty string is not a valid Instant");
        }
        char cCharAt3 = charSequence.charAt(0);
        if (cCharAt3 == '+' || cCharAt3 == '-') {
            i2 = 1;
        } else {
            i2 = 0;
            cCharAt3 = ' ';
        }
        int iCharAt = 0;
        int i5 = i2;
        while (i5 < charSequence.length() && '0' <= (cCharAt2 = charSequence.charAt(i5)) && cCharAt2 < ':') {
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i5) - '0');
            i5++;
        }
        int i6 = i5 - i2;
        int i7 = 10;
        if (i6 > 10) {
            return f(charSequence, "Expected at most 10 digits for the year number, got " + i6 + " digits");
        }
        if (i6 == 10 && charSequence.charAt(i2) >= '2') {
            return f(charSequence, "Expected at most 9 digits for the year number or year 1000000000, got " + i6 + " digits");
        }
        if (i6 < 4) {
            return f(charSequence, "The year number must be padded to 4 digits, got " + i6 + " digits");
        }
        if (cCharAt3 == '+' && i6 == 4) {
            return f(charSequence, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
        }
        if (cCharAt3 == ' ' && i6 != 4) {
            return f(charSequence, "A '+' or '-' sign is required for year numbers longer than 4 digits");
        }
        if (cCharAt3 == '-') {
            iCharAt = -iCharAt;
        }
        int i8 = i5 + 16;
        if (charSequence.length() < i8) {
            return f(charSequence, "The input string is too short");
        }
        n nVarE = e(charSequence, "'-'", i5, new io.ktor.client.b(i7));
        if (nVarE != null) {
            return nVarE;
        }
        n nVarE2 = e(charSequence, "'-'", i5 + 3, new io.ktor.client.b(11));
        if (nVarE2 != null) {
            return nVarE2;
        }
        n nVarE3 = e(charSequence, "'T' or 't'", i5 + 6, new io.ktor.client.b(12));
        if (nVarE3 != null) {
            return nVarE3;
        }
        n nVarE4 = e(charSequence, "':'", i5 + 9, new io.ktor.client.b(13));
        if (nVarE4 != null) {
            return nVarE4;
        }
        n nVarE5 = e(charSequence, "':'", i5 + 12, new io.ktor.client.b(14));
        if (nVarE5 != null) {
            return nVarE5;
        }
        int i9 = 0;
        while (true) {
            int i10 = 15;
            if (i9 >= 10) {
                int iG = g(i5 + 1, charSequence);
                int iG2 = g(i5 + 4, charSequence);
                int iG3 = g(i5 + 7, charSequence);
                int iG4 = g(i5 + 10, charSequence);
                int iG5 = g(i5 + 13, charSequence);
                int i11 = i5 + 15;
                if (charSequence.charAt(i11) == '.') {
                    i11 = i8;
                    int iCharAt2 = 0;
                    while (i11 < charSequence.length() && '0' <= (cCharAt = charSequence.charAt(i11)) && cCharAt < ':') {
                        iCharAt2 = (iCharAt2 * 10) + (charSequence.charAt(i11) - '0');
                        i11++;
                    }
                    int i12 = i11 - i8;
                    if (1 > i12 || i12 >= 10) {
                        return f(charSequence, "1..9 digits are supported for the fraction of the second, got " + i12 + " digits");
                    }
                    i3 = iCharAt2 * f87584a[9 - i12];
                } else {
                    i3 = 0;
                }
                if (i11 >= charSequence.length()) {
                    return f(charSequence, "The UTC offset at the end of the string is missing");
                }
                char cCharAt4 = charSequence.charAt(i11);
                if (cCharAt4 == '+' || cCharAt4 == '-') {
                    int length = charSequence.length() - i11;
                    if (length > 9) {
                        return f(charSequence, "The UTC offset string \"" + i(16, charSequence.subSequence(i11, charSequence.length()).toString()) + "\" is too long");
                    }
                    if (length % 3 != 0) {
                        return f(charSequence, "Invalid UTC offset string \"" + charSequence.subSequence(i11, charSequence.length()).toString() + '\"');
                    }
                    int i13 = 0;
                    for (int i14 = 2; i13 < i14; i14 = 2) {
                        int i15 = i11 + f87585c[i13];
                        if (i15 >= charSequence.length()) {
                            break;
                        }
                        if (charSequence.charAt(i15) != ':') {
                            StringBuilder sbR = w.r(i15, "Expected ':' at index ", ", got '");
                            sbR.append(charSequence.charAt(i15));
                            sbR.append('\'');
                            return f(charSequence, sbR.toString());
                        }
                        i13++;
                    }
                    int i16 = 0;
                    while (i16 < 6 && (i4 = f87586d[i16] + i11) < charSequence.length()) {
                        char cCharAt5 = charSequence.charAt(i4);
                        int i17 = i16;
                        if ('0' > cCharAt5 || cCharAt5 >= ':') {
                            StringBuilder sbR2 = w.r(i4, "Expected an ASCII digit at index ", ", got '");
                            sbR2.append(charSequence.charAt(i4));
                            sbR2.append('\'');
                            return f(charSequence, sbR2.toString());
                        }
                        i16 = i17 + 1;
                    }
                    int iG6 = g(i11 + 1, charSequence);
                    int iG7 = length > 3 ? g(i11 + 4, charSequence) : 0;
                    int iG8 = length > 6 ? g(i11 + 7, charSequence) : 0;
                    if (iG7 > 59) {
                        return f(charSequence, "Expected offset-minute-of-hour in 0..59, got " + iG7);
                    }
                    if (iG8 > 59) {
                        return f(charSequence, "Expected offset-second-of-minute in 0..59, got " + iG8);
                    }
                    if (iG6 > 17 && (iG6 != 18 || iG7 != 0 || iG8 != 0)) {
                        return f(charSequence, "Expected an offset in -18:00..+18:00, got " + charSequence.subSequence(i11, charSequence.length()).toString());
                    }
                    iA = androidx.compose.ui.unit.a.a(iG7, 60, iG6 * 3600, iG8) * (cCharAt4 == '-' ? -1 : 1);
                } else {
                    if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                        return f(charSequence, "Expected the UTC offset at position " + i11 + ", got '" + cCharAt4 + '\'');
                    }
                    int i18 = i11 + 1;
                    if (charSequence.length() != i18) {
                        return f(charSequence, "Extra text after the instant at position " + i18);
                    }
                    iA = 0;
                }
                if (1 > iG || iG >= 13) {
                    return f(charSequence, "Expected a month number in 1..12, got " + iG);
                }
                if (1 <= iG2) {
                    int i19 = iCharAt & 3;
                    if (iG2 <= (iG != 2 ? (iG == 4 || iG == 6 || iG == 9 || iG == 11) ? 30 : 31 : i19 == 0 && (iCharAt % 100 != 0 || iCharAt % in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST == 0) ? 29 : 28)) {
                        if (iG3 > 23) {
                            return f(charSequence, "Expected hour in 0..23, got " + iG3);
                        }
                        if (iG4 > 59) {
                            return f(charSequence, "Expected minute-of-hour in 0..59, got " + iG4);
                        }
                        if (iG5 > 59) {
                            return f(charSequence, "Expected second-of-minute in 0..59, got " + iG5);
                        }
                        long j2 = iCharAt;
                        long j3 = 365 * j2;
                        long j4 = (j2 >= 0 ? ((j2 + 399) / 400) + (((j2 + 3) / 4) - ((j2 + 99) / 100)) + j3 : j3 - ((j2 / (-400)) + ((j2 / (-4)) - (j2 / (-100))))) + ((long) (((iG * 367) - 362) / 12)) + ((long) (iG2 - 1));
                        if (iG > 2) {
                            j4 = (i19 != 0 || (iCharAt % 100 == 0 && iCharAt % in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST != 0)) ? j4 - 2 : (-1) + j4;
                        }
                        return new o((((j4 - 719528) * 86400) + ((long) androidx.compose.ui.unit.a.a(iG4, 60, iG3 * 3600, iG5))) - ((long) iA), i3);
                    }
                }
                StringBuilder sbU = w.u("Expected a valid day-of-month for month ", " of year ", iG, iCharAt, ", got ");
                sbU.append(iG2);
                return f(charSequence, sbU.toString());
            }
            n nVarE6 = e(charSequence, "an ASCII digit", b[i9] + i5, new io.ktor.client.b(i10));
            if (nVarE6 != null) {
                return nVarE6;
            }
            i9++;
        }
    }

    public static final void c(StringBuilder sb, StringBuilder sb2, int i2) {
        if (i2 < 10) {
            sb.append('0');
        }
        sb2.append(i2);
    }

    public static final long d(long j2) {
        if (j2 < 0) {
            f.b.getClass();
            return f.f87577d;
        }
        f.b.getClass();
        return f.f87576c;
    }

    public static final n e(CharSequence charSequence, String str, int i2, Function1 function1) {
        char cCharAt = charSequence.charAt(i2);
        if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return f(charSequence, "Expected " + str + ", but got '" + cCharAt + "' at position " + i2);
    }

    public static final n f(CharSequence charSequence, String str) {
        StringBuilder sbZ = androidx.camera.camera2.internal.l.z(str, " when parsing an Instant from \"");
        sbZ.append(i(64, charSequence));
        sbZ.append('\"');
        return new n(charSequence, sbZ.toString());
    }

    public static final int g(int i2, CharSequence charSequence) {
        return (charSequence.charAt(i2 + 1) - '0') + ((charSequence.charAt(i2) - '0') * 10);
    }

    public static final long h(long j2, long j3, DurationUnit durationUnit) {
        long j4 = j2 - j3;
        if (((j4 ^ j2) & (~(j4 ^ j3))) >= 0) {
            return com.google.android.play.core.appupdate.b.K0(j4, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return f.l(d(j4));
        }
        durationUnit2.getClass();
        long jConvert = durationUnit.getTimeUnit().convert(1L, durationUnit2.getTimeUnit());
        long j5 = (j2 / jConvert) - (j3 / jConvert);
        long j6 = (j2 % jConvert) - (j3 % jConvert);
        e eVar = f.b;
        return f.j(com.google.android.play.core.appupdate.b.K0(j5, durationUnit2), com.google.android.play.core.appupdate.b.K0(j6, durationUnit));
    }

    public static final String i(int i2, CharSequence charSequence) {
        if (charSequence.length() <= i2) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i2).toString() + "...";
    }
}
