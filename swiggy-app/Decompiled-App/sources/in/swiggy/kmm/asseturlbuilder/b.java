package in.swiggy.kmm.asseturlbuilder;

import defpackage.w;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f84690a;

    static {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        charArray.getClass();
        f84690a = charArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    public static String a(String str) {
        ?? C;
        int i2;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' && (i2 = i3 + 2) < str.length()) {
                Integer numA = kotlin.text.a.a(str.charAt(i3 + 1));
                Integer numA2 = kotlin.text.a.a(str.charAt(i2));
                if (numA != null && numA2 != null) {
                    arrayList.add(Byte.valueOf((byte) ((numA.intValue() << 4) | numA2.intValue())));
                    i3 += 3;
                }
            }
            byte[] bArrO = x.o(String.valueOf(cCharAt));
            bArrO.getClass();
            int length = bArrO.length;
            if (length == 0) {
                C = EmptyList.f87280a;
            } else if (length != 1) {
                C = new ArrayList(bArrO.length);
                for (byte b : bArrO) {
                    C.add(Byte.valueOf(b));
                }
            } else {
                C = z.c(Byte.valueOf(bArrO[0]));
            }
            arrayList.addAll((Collection) C);
            i3++;
        }
        return x.m(CollectionsKt.z0(arrayList));
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder();
        for (byte b : x.o(str)) {
            int i2 = b & 255;
            if ((65 > i2 || i2 >= 91) && ((97 > i2 || i2 >= 123) && !((48 <= i2 && i2 < 58) || i2 == 45 || i2 == 95 || i2 == 46 || i2 == 126 || i2 == 33 || i2 == 39 || i2 == 40 || i2 == 41 || i2 == 42))) {
                sb.append('%');
                char[] cArr = f84690a;
                sb.append(cArr[(i2 >> 4) & 15]);
                sb.append(cArr[b & 15]);
            } else {
                sb.append((char) i2);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0106  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    public static String c(String str) {
        int i2;
        String strB;
        String strM;
        str.getClass();
        int iQ = StringsKt.Q(str, '?', 0, 6);
        if (iQ != -1) {
            String strSubstring = str.substring(0, iQ);
            String strSubstring2 = str.substring(iQ + 1);
            if (x.x(strSubstring2, "webview_url=", false)) {
                i2 = 0;
            } else {
                int iR = StringsKt.R(strSubstring2, "&webview_url=", 0, false, 6);
                i2 = iR == -1 ? -1 : iR + 1;
            }
            if (i2 != -1) {
                String strSubstring3 = strSubstring2.substring(i2 + 12);
                int iQ2 = StringsKt.Q(strSubstring3, '&', 0, 6);
                String strSubstring4 = iQ2 == -1 ? strSubstring3 : strSubstring3.substring(0, iQ2);
                if (strSubstring4.length() != 0) {
                    String strSubstring5 = i2 > 0 ? strSubstring2.substring(0, i2 - 1) : "";
                    String strSubstring6 = iQ2 != -1 ? strSubstring3.substring(iQ2 + 1) : "";
                    if (x.x(strSubstring4, "https%3A", true) || x.x(strSubstring4, "http%3A", true)) {
                        if (strSubstring6.length() == 0) {
                            String strA = a(strSubstring4);
                            if (!StringsKt.L(strA, '?') && StringsKt.L(strA, '&')) {
                                int iQ3 = StringsKt.Q(strA, '&', 0, 2);
                                if (iQ3 >= 0) {
                                    strA = StringsKt.b0(strA, iQ3, iQ3 + 1, String.valueOf('?')).toString();
                                }
                                strB = b(strA);
                            }
                        } else {
                            String strA2 = a(strSubstring4);
                            if (strSubstring6.length() > 0) {
                                strA2 = strA2 + (StringsKt.L(strA2, '?') ? '&' : '?') + strSubstring6;
                            }
                            strB = b(strA2);
                        }
                        if (strSubstring5.length() == 0) {
                            strM = "webview_url=".concat(strB);
                        } else {
                            strM = w.m(strSubstring5, "&webview_url=", strB);
                        }
                        return w.m(strSubstring, "?", strM);
                    }
                    if (x.x(strSubstring4, "https://", false) || x.x(strSubstring4, "http://", false)) {
                        char c2 = StringsKt.L(strSubstring4, '?') ? '&' : '?';
                        if (strSubstring6.length() > 0) {
                            strSubstring4 = strSubstring4 + c2 + strSubstring6;
                        }
                        strB = b(strSubstring4);
                        if (strSubstring5.length() == 0) {
                            strM = "webview_url=".concat(strB);
                        } else {
                            strM = w.m(strSubstring5, "&webview_url=", strB);
                        }
                        return w.m(strSubstring, "?", strM);
                    }
                }
            }
        }
        return str;
    }
}
