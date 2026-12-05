package com.moengage.core.internal.utils;

import j$.util.DesugarTimeZone;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeZone f24607a = DesugarTimeZone.getTimeZone("GMT");

    public static final boolean a(String str, int i2, char c2) {
        return i2 < str.length() && str.charAt(i2) == c2;
    }

    public static final void b(StringBuilder sb, int i2, int i3) {
        String strValueOf = String.valueOf(i2);
        for (int length = i3 - strValueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(strValueOf);
    }

    public static final int c(String str, int i2, int i3) {
        int i4;
        int i5;
        if (i2 < 0 || i3 > str.length() || i2 > i3) {
            throw new NumberFormatException(str);
        }
        if (i2 < i3) {
            i5 = i2 + 1;
            int iDigit = Character.digit((int) str.charAt(i2), 10);
            Integer numValueOf = Integer.valueOf(iDigit);
            if (iDigit < 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
            if (iIntValue < 0) {
                throw new NumberFormatException("Invalid number: ".concat(str.substring(i2, i3)));
            }
            i4 = -iIntValue;
        } else {
            i4 = 0;
            i5 = i2;
        }
        while (i5 < i3) {
            int i6 = i5 + 1;
            int iDigit2 = Character.digit((int) str.charAt(i5), 10);
            Integer numValueOf2 = Integer.valueOf(iDigit2);
            if (iDigit2 < 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : -1;
            if (iIntValue2 < 0) {
                throw new NumberFormatException("Invalid number: ".concat(str.substring(i2, i3)));
            }
            i4 = (i4 * 10) - iIntValue2;
            i5 = i6;
        }
        return -i4;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0113 A[Catch: IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, TRY_LEAVE, TryCatch #3 {IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, blocks: (B:40:0x009c, B:42:0x00a2, B:44:0x00ac, B:46:0x00b8, B:49:0x00c1, B:52:0x00cc, B:61:0x010d, B:63:0x0113, B:70:0x0123, B:71:0x013e, B:84:0x01a9, B:72:0x013f, B:74:0x014b, B:77:0x0154, B:79:0x0173, B:82:0x0186, B:83:0x01a8, B:86:0x01db, B:87:0x01e2, B:51:0x00c8), top: B:93:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:72:0x013f A[Catch: IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, TryCatch #3 {IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, blocks: (B:40:0x009c, B:42:0x00a2, B:44:0x00ac, B:46:0x00b8, B:49:0x00c1, B:52:0x00cc, B:61:0x010d, B:63:0x0113, B:70:0x0123, B:71:0x013e, B:84:0x01a9, B:72:0x013f, B:74:0x014b, B:77:0x0154, B:79:0x0173, B:82:0x0186, B:83:0x01a8, B:86:0x01db, B:87:0x01e2, B:51:0x00c8), top: B:93:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:74:0x014b A[Catch: IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, TryCatch #3 {IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, blocks: (B:40:0x009c, B:42:0x00a2, B:44:0x00ac, B:46:0x00b8, B:49:0x00c1, B:52:0x00cc, B:61:0x010d, B:63:0x0113, B:70:0x0123, B:71:0x013e, B:84:0x01a9, B:72:0x013f, B:74:0x014b, B:77:0x0154, B:79:0x0173, B:82:0x0186, B:83:0x01a8, B:86:0x01db, B:87:0x01e2, B:51:0x00c8), top: B:93:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0173 A[Catch: IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, TryCatch #3 {IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, blocks: (B:40:0x009c, B:42:0x00a2, B:44:0x00ac, B:46:0x00b8, B:49:0x00c1, B:52:0x00cc, B:61:0x010d, B:63:0x0113, B:70:0x0123, B:71:0x013e, B:84:0x01a9, B:72:0x013f, B:74:0x014b, B:77:0x0154, B:79:0x0173, B:82:0x0186, B:83:0x01a8, B:86:0x01db, B:87:0x01e2, B:51:0x00c8), top: B:93:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0185  */
    /* JADX WARN: Code duplicated, block: B:82:0x0186 A[Catch: IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, TryCatch #3 {IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, blocks: (B:40:0x009c, B:42:0x00a2, B:44:0x00ac, B:46:0x00b8, B:49:0x00c1, B:52:0x00cc, B:61:0x010d, B:63:0x0113, B:70:0x0123, B:71:0x013e, B:84:0x01a9, B:72:0x013f, B:74:0x014b, B:77:0x0154, B:79:0x0173, B:82:0x0186, B:83:0x01a8, B:86:0x01db, B:87:0x01e2, B:51:0x00c8), top: B:93:0x009c }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01db A[Catch: IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, TryCatch #3 {IllegalArgumentException -> 0x00f0, IndexOutOfBoundsException -> 0x00f3, blocks: (B:40:0x009c, B:42:0x00a2, B:44:0x00ac, B:46:0x00b8, B:49:0x00c1, B:52:0x00cc, B:61:0x010d, B:63:0x0113, B:70:0x0123, B:71:0x013e, B:84:0x01a9, B:72:0x013f, B:74:0x014b, B:77:0x0154, B:79:0x0173, B:82:0x0186, B:83:0x01a8, B:86:0x01db, B:87:0x01e2, B:51:0x00c8), top: B:93:0x009c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x0186, please report this as an issue */
    public static final Date d(String str) {
        Date date;
        int i2;
        int iPow;
        int i3;
        int iC;
        char cCharAt;
        TimeZone timeZone;
        String strSubstring;
        String str2;
        String id;
        char cCharAt2;
        int length;
        str.getClass();
        try {
            int iC2 = c(str, 0, 4);
            int i4 = a(str, 4, '-') ? 5 : 4;
            int i5 = i4 + 2;
            int iC3 = c(str, i4, i5);
            if (a(str, i5, '-')) {
                i5 = i4 + 3;
            }
            int i6 = i5 + 2;
            int iC4 = c(str, i5, i6);
            boolean zA = a(str, i6, 'T');
            if (!zA && str.length() <= i6) {
                Date time = new GregorianCalendar(iC2, iC3 - 1, iC4).getTime();
                time.getClass();
                return time;
            }
            if (zA) {
                int i7 = i5 + 5;
                int iC5 = c(str, i5 + 3, i7);
                if (a(str, i7, ':')) {
                    i7 = i5 + 6;
                }
                int i8 = i7 + 2;
                int iC6 = c(str, i7, i8);
                if (a(str, i8, ':')) {
                    i8 = i7 + 3;
                }
                if (str.length() <= i8 || (cCharAt2 = str.charAt(i8)) == 'Z' || cCharAt2 == '+' || cCharAt2 == '-') {
                    i2 = iC5;
                    i6 = i8;
                    i3 = iC6;
                    iPow = 0;
                } else {
                    int i9 = i8 + 2;
                    iC = c(str, i8, i9);
                    date = null;
                    if (60 <= iC && iC < 63) {
                        iC = 59;
                    }
                    try {
                        if (a(str, i9, FilenameUtils.EXTENSION_SEPARATOR)) {
                            int i10 = i8 + 3;
                            int i11 = i8 + 4;
                            int length2 = str.length();
                            while (true) {
                                if (i11 >= length2) {
                                    length = str.length();
                                    break;
                                }
                                char cCharAt3 = str.charAt(i11);
                                if (Intrinsics.f(cCharAt3, 48) >= 0 && Intrinsics.f(cCharAt3, 57) <= 0) {
                                    i11++;
                                }
                                length = i11;
                                break;
                            }
                            int iMin = (int) Math.min(length, i8 + 6);
                            iPow = (int) (Math.pow(10.0d, 3 - (iMin - i10)) * ((double) c(str, i10, iMin)));
                            int i12 = length;
                            i2 = iC5;
                            i6 = i12;
                            i3 = iC6;
                            iC = iC;
                        } else {
                            i2 = iC5;
                            i6 = i9;
                            i3 = iC6;
                            iPow = 0;
                        }
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        retrofit2.b.c("Not an RFC 3339 date: ".concat(str), e);
                        return date;
                    } catch (IndexOutOfBoundsException e3) {
                        e = e3;
                        retrofit2.b.c("Not an RFC 3339 date: ".concat(str), e);
                        return date;
                    }
                }
                if (str.length() > i6) {
                    throw new IllegalArgumentException("No time zone indicator");
                }
                cCharAt = str.charAt(i6);
                timeZone = f24607a;
                if (cCharAt != '+' || cCharAt == '-') {
                    strSubstring = str.substring(i6);
                    if (!"+0000".equals(strSubstring) && !"+00:00".equals(strSubstring)) {
                        str2 = "GMT" + strSubstring;
                        timeZone = DesugarTimeZone.getTimeZone(str2);
                        id = timeZone.getID();
                        if (!Intrinsics.e(id, str2)) {
                            id.getClass();
                            if (!x.t(id, ":", "", false).equals(str2)) {
                                throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone.getID());
                            }
                        }
                    }
                } else if (cCharAt != 'Z') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt + '\'');
                }
                GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
                gregorianCalendar.setLenient(false);
                gregorianCalendar.set(1, iC2);
                gregorianCalendar.set(2, iC3 - 1);
                gregorianCalendar.set(5, iC4);
                gregorianCalendar.set(11, i2);
                gregorianCalendar.set(12, i3);
                gregorianCalendar.set(13, iC);
                gregorianCalendar.set(14, iPow);
                Date time2 = gregorianCalendar.getTime();
                time2.getClass();
                return time2;
            }
            i2 = 0;
            iPow = 0;
            i3 = 0;
            iC = 0;
            if (str.length() > i6) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            cCharAt = str.charAt(i6);
            timeZone = f24607a;
            if (cCharAt != '+') {
                strSubstring = str.substring(i6);
                if (!"+0000".equals(strSubstring)) {
                    str2 = "GMT" + strSubstring;
                    timeZone = DesugarTimeZone.getTimeZone(str2);
                    id = timeZone.getID();
                    if (!Intrinsics.e(id, str2)) {
                        id.getClass();
                        if (!x.t(id, ":", "", false).equals(str2)) {
                            throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone.getID());
                        }
                    }
                }
            } else {
                strSubstring = str.substring(i6);
                if (!"+0000".equals(strSubstring)) {
                    str2 = "GMT" + strSubstring;
                    timeZone = DesugarTimeZone.getTimeZone(str2);
                    id = timeZone.getID();
                    if (!Intrinsics.e(id, str2)) {
                        id.getClass();
                        if (!x.t(id, ":", "", false).equals(str2)) {
                            throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone.getID());
                        }
                    }
                }
            }
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
            gregorianCalendar2.setLenient(false);
            gregorianCalendar2.set(1, iC2);
            gregorianCalendar2.set(2, iC3 - 1);
            gregorianCalendar2.set(5, iC4);
            gregorianCalendar2.set(11, i2);
            gregorianCalendar2.set(12, i3);
            gregorianCalendar2.set(13, iC);
            gregorianCalendar2.set(14, iPow);
            Date time3 = gregorianCalendar2.getTime();
            time3.getClass();
            return time3;
        } catch (IllegalArgumentException e4) {
            e = e4;
            date = null;
        } catch (IndexOutOfBoundsException e5) {
            e = e5;
            date = null;
        }
    }
}
