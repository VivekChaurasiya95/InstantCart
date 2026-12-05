package kotlin.text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"kotlin/text/q", "kotlin/text/r", "kotlin/text/s", "kotlin/text/t", "kotlin/text/u", "kotlin/text/v", "kotlin/text/w", "kotlin/text/StringsKt__StringNumberConversionsKt", "kotlin/text/x", "kotlin/text/StringsKt__StringsKt", "kotlin/text/a0", "kotlin/text/b0"}, d2 = {}, k = 4, mv = {2, 4, 0}, xi = 49)
public final class StringsKt extends b0 {
    public static boolean K(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (R(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (StringsKt__StringsKt.y(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean L(CharSequence charSequence, char c2) {
        charSequence.getClass();
        return Q(charSequence, c2, 0, 2) >= 0;
    }

    public static boolean M(CharSequence charSequence, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        return ((charSequence instanceof String) && (charSequence2 instanceof String)) ? x.p((String) charSequence, (String) charSequence2, false) : StringsKt__StringsKt.A(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), false);
    }

    public static boolean N(String str, char c2) {
        str.getClass();
        return str.length() > 0 && a.b(str.charAt(str.length() - 1), c2, false);
    }

    public static int O(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static int P(int i2, CharSequence charSequence, String str, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? StringsKt__StringsKt.y(charSequence, str, i2, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i2);
    }

    public static int Q(CharSequence charSequence, char c2, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? StringsKt__StringsKt.z(charSequence, new char[]{c2}, i2, false) : ((String) charSequence).indexOf(c2, i2);
    }

    public static /* synthetic */ int R(CharSequence charSequence, String str, int i2, boolean z, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return P(i2, charSequence, str, z);
    }

    public static boolean T(CharSequence charSequence) {
        charSequence.getClass();
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (!CharsKt.c(charSequence.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static int U(int i2, String str, String str2) {
        int iO = (i2 & 2) != 0 ? O(str) : 0;
        str.getClass();
        str2.getClass();
        return str.lastIndexOf(str2, iO);
    }

    public static int V(CharSequence charSequence, char c2, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = O(charSequence);
        }
        charSequence.getClass();
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c2, i2);
        }
        char[] cArr = {c2};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(kotlin.collections.x.N(cArr), i2);
        }
        int length = charSequence.length() - 1;
        if (i2 > length) {
            i2 = length;
        }
        while (-1 < i2) {
            if (a.b(cArr[0], charSequence.charAt(i2), false)) {
                return i2;
            }
            i2--;
        }
        return -1;
    }

    public static String W(int i2, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i2 < 0) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.j(i2, "Desired length ", " is less than zero."));
            return null;
        }
        if (i2 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i2);
            int length = i2 - str.length();
            int i3 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i3 == length) {
                        break;
                    }
                    i3++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static String X(String str, String str2) {
        str.getClass();
        return g0(str, str2, false) ? str.substring(str2.length()) : str;
    }

    public static CharSequence Y(CharSequence charSequence, int i2, int i3) {
        charSequence.getClass();
        if (i3 < i2) {
            kotlinx.io.a.i(defpackage.w.l("End index (", ") is less than start index (", i3, i2, ")."));
            return null;
        }
        if (i3 == i2) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(charSequence.length() - (i3 - i2));
        sb.append(charSequence, 0, i2);
        sb.append(charSequence, i3, charSequence.length());
        return sb;
    }

    public static String Z(String str, String str2) {
        str.getClass();
        return M(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static String a0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return (str.length() >= str3.length() + str2.length() && g0(str, str2, false) && M(str, str3)) ? str.substring(str2.length(), str.length() - str3.length()) : str;
    }

    public static StringBuilder b0(CharSequence charSequence, int i2, int i3, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i3 < i2) {
            kotlinx.io.a.i(defpackage.w.l("End index (", ") is less than start index (", i3, i2, ")."));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i2);
        sb.append(charSequence2);
        sb.append(charSequence, i3, charSequence.length());
        return sb;
    }

    public static List c0(CharSequence charSequence, String[] strArr, final boolean z, int i2) {
        charSequence.getClass();
        strArr.getClass();
        int i3 = 1;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() > 0) {
                return StringsKt__StringsKt.C(i2, charSequence, str, z);
            }
        }
        StringsKt__StringsKt.B(i2);
        final List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        kotlin.collections.v vVar = new kotlin.collections.v(new c(charSequence, i2, new Function2() { // from class: kotlin.text.z
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Object next;
                Pair pair;
                String str2;
                Pair pair2;
                boolean z2;
                Object next2;
                Object objO0;
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                charSequence2.getClass();
                List list = listAsList;
                boolean z3 = z;
                if (z3 || list.size() != 1) {
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    IntRange intRange = new IntRange(iIntValue, charSequence2.length(), 1);
                    boolean z4 = charSequence2 instanceof String;
                    int i4 = intRange.f87488c;
                    int i5 = intRange.b;
                    if (z4) {
                        if ((i4 > 0 && iIntValue <= i5) || (i4 < 0 && i5 <= iIntValue)) {
                            int i6 = iIntValue;
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z2 = z3;
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it.next();
                                    String str3 = (String) next2;
                                    z2 = z3;
                                    if (x.r(0, i6, str3.length(), str3, (String) charSequence2, z2)) {
                                        break;
                                    }
                                    z3 = z2;
                                }
                                String str4 = (String) next2;
                                if (str4 != null) {
                                    pair = new Pair(Integer.valueOf(i6), str4);
                                    pair2 = pair;
                                } else if (i6 != i5) {
                                    i6 += i4;
                                    z3 = z2;
                                }
                            }
                        }
                    } else {
                        if ((i4 > 0 && iIntValue <= i5) || (i4 < 0 && i5 <= iIntValue)) {
                            int i7 = iIntValue;
                            while (true) {
                                Iterator it2 = list.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                    str2 = (String) next;
                                } while (!StringsKt__StringsKt.A(str2, 0, charSequence2, i7, str2.length(), z3));
                                String str5 = (String) next;
                                if (str5 != null) {
                                    pair = new Pair(Integer.valueOf(i7), str5);
                                    pair2 = pair;
                                } else if (i7 != i5) {
                                    i7 += i4;
                                }
                            }
                        }
                    }
                } else {
                    List list2 = list;
                    if (list2 instanceof List) {
                        objO0 = CollectionsKt.o0(list2);
                    } else {
                        Iterator it3 = list2.iterator();
                        if (!it3.hasNext()) {
                            com.google.gson.internal.c.u("Collection is empty.");
                            return null;
                        }
                        Object next3 = it3.next();
                        if (it3.hasNext()) {
                            com.google.gson.internal.c.t("Collection has more than one element.");
                            return null;
                        }
                        objO0 = next3;
                    }
                    String str6 = (String) objO0;
                    int iR = StringsKt.R(charSequence2, str6, iIntValue, false, 4);
                    pair2 = iR < 0 ? null : new Pair(Integer.valueOf(iR), str6);
                }
                if (pair2 != null) {
                    return new Pair(pair2.f87263a, Integer.valueOf(((String) pair2.b).length()));
                }
                return null;
            }
        }), i3);
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(vVar, 10));
        Iterator it = vVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            IntRange intRange = (IntRange) bVar.next();
            intRange.getClass();
            arrayList.add(charSequence.subSequence(intRange.f87487a, intRange.b + 1).toString());
        }
    }

    public static List d0(CharSequence charSequence, final char[] cArr) {
        charSequence.getClass();
        int i2 = 1;
        if (cArr.length == 1) {
            return StringsKt__StringsKt.C(0, charSequence, String.valueOf(cArr[0]), false);
        }
        StringsKt__StringsKt.B(0);
        kotlin.collections.v vVar = new kotlin.collections.v(new c(charSequence, 0, new Function2() { // from class: kotlin.text.y
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                charSequence2.getClass();
                int iZ = StringsKt__StringsKt.z(charSequence2, cArr, iIntValue, false);
                if (iZ < 0) {
                    return null;
                }
                return new Pair(Integer.valueOf(iZ), 1);
            }
        }), i2);
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(vVar, 10));
        Iterator it = vVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            IntRange intRange = (IntRange) bVar.next();
            intRange.getClass();
            arrayList.add(charSequence.subSequence(intRange.f87487a, intRange.b + 1).toString());
        }
    }

    public static boolean f0(int i2, String str) {
        return StringsKt__StringsKt.A(str, i2, "boundary=", 0, 9, true);
    }

    public static boolean g0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? x.x((String) charSequence, (String) charSequence2, false) : StringsKt__StringsKt.A(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static boolean h0(String str, char c2) {
        str.getClass();
        return str.length() > 0 && a.b(str.charAt(0), c2, false);
    }

    public static String i0(char c2, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iQ = Q(str, c2, 0, 6);
        return iQ == -1 ? str2 : str.substring(iQ + 1, str.length());
    }

    public static String j0(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        int iR = R(str, str2, 0, false, 6);
        return iR == -1 ? str3 : str.substring(str2.length() + iR, str.length());
    }

    public static String k0(char c2, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iV = V(str, c2, 0, 6);
        return iV == -1 ? str2 : str.substring(iV + 1, str.length());
    }

    public static String l0(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iU = U(6, str, str2);
        return iU == -1 ? str3 : str.substring(str2.length() + iU, str.length());
    }

    public static String m0(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iR = R(str, str2, 0, false, 6);
        return iR == -1 ? str3 : str.substring(0, iR);
    }

    public static String n0(String str, char c2) {
        str.getClass();
        str.getClass();
        int iQ = Q(str, c2, 0, 6);
        return iQ == -1 ? str : str.substring(0, iQ);
    }

    public static String o0(String str, char c2) {
        str.getClass();
        str.getClass();
        int iV = V(str, c2, 0, 6);
        return iV == -1 ? str : str.substring(0, iV);
    }

    public static String p0(String str, String str2) {
        str.getClass();
        str.getClass();
        int iU = U(6, str, str2);
        return iU == -1 ? str : str.substring(0, iU);
    }

    public static Boolean q0(String str) {
        str.getClass();
        if (Intrinsics.e(str, "true")) {
            return Boolean.TRUE;
        }
        if (Intrinsics.e(str, in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static Integer r0(int i2, String str) {
        boolean z;
        int i3;
        int i4;
        str.getClass();
        CharsKt__CharJVMKt.checkRadix(i2);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i5 = 0;
        char cCharAt = str.charAt(0);
        int i6 = -2147483647;
        if (cCharAt < '0') {
            i3 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i6 = Integer.MIN_VALUE;
                z = true;
            }
        } else {
            z = false;
            i3 = 0;
        }
        int i7 = -59652323;
        while (i3 < length) {
            int iDigit = Character.digit((int) str.charAt(i3), i2);
            if (iDigit < 0) {
                return null;
            }
            if ((i5 < i7 && (i7 != -59652323 || i5 < (i7 = i6 / i2))) || (i4 = i5 * i2) < i6 + iDigit) {
                return null;
            }
            i5 = i4 - iDigit;
            i3++;
        }
        return z ? Integer.valueOf(i5) : Integer.valueOf(-i5);
    }

    public static Long s0(int i2, String str) {
        boolean z;
        str.getClass();
        CharsKt__CharJVMKt.checkRadix(i2);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        long j2 = -9223372036854775807L;
        if (cCharAt < '0') {
            z = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
                i3 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j2 = Long.MIN_VALUE;
                i3 = 1;
            }
        } else {
            z = false;
        }
        long j3 = 0;
        long j4 = -256204778801521550L;
        while (i3 < length) {
            int iDigit = Character.digit((int) str.charAt(i3), i2);
            if (iDigit < 0) {
                return null;
            }
            if (j3 < j4) {
                if (j4 != -256204778801521550L) {
                    return null;
                }
                j4 = j2 / ((long) i2);
                if (j3 < j4) {
                    return null;
                }
            }
            long j5 = j3 * ((long) i2);
            long j6 = iDigit;
            if (j5 < j2 + j6) {
                return null;
            }
            j3 = j5 - j6;
            i3++;
        }
        return z ? Long.valueOf(j3) : Long.valueOf(-j3);
    }

    public static Long t0(String str) {
        str.getClass();
        return s0(10, str);
    }

    public static CharSequence u0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean zC = CharsKt.c(charSequence.charAt(!z ? i2 : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i2++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i2, length + 1);
    }

    public static String v0(String str, char... cArr) {
        str.getClass();
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean zT = kotlin.collections.x.t(cArr, str.charAt(!z ? i2 : length));
            if (z) {
                if (!zT) {
                    break;
                }
                length--;
            } else if (zT) {
                i2++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i2, length + 1).toString();
    }

    public static CharSequence w0(String str) {
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i2 = length - 1;
            if (!CharsKt.c(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i2 < 0) {
                return "";
            }
            length = i2;
        }
    }

    public static String x0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i2 = length - 1;
            if (!kotlin.collections.x.t(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i2 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i2;
        }
        return charSequenceSubSequence.toString();
    }

    public static CharSequence y0(String str) {
        str.getClass();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!CharsKt.c(str.charAt(i2))) {
                return str.subSequence(i2, str.length());
            }
        }
        return "";
    }

    public static String z0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!kotlin.collections.x.t(cArr, str.charAt(i2))) {
                charSequenceSubSequence = str.subSequence(i2, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }
}
