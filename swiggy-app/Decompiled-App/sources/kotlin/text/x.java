package kotlin.text;

import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class x extends StringsKt__StringNumberConversionsKt {
    public static String i(String str) {
        str.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        return j(str, locale);
    }

    public static String j(String str, Locale locale) {
        str.getClass();
        locale.getClass();
        if (str.length() <= 0) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLowerCase(cCharAt)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char titleCase = Character.toTitleCase(cCharAt);
        if (titleCase != Character.toUpperCase(cCharAt)) {
            sb.append(titleCase);
        } else {
            String upperCase = str.substring(0, 1).toUpperCase(locale);
            upperCase.getClass();
            sb.append(upperCase);
        }
        sb.append(str.substring(1));
        return sb.toString();
    }

    public static String k(char[] cArr, int i2, int i3) {
        kotlin.collections.c cVar = kotlin.collections.f.Companion;
        int length = cArr.length;
        cVar.getClass();
        kotlin.collections.c.a(i2, i3, length);
        return new String(cArr, i2, i3 - i2);
    }

    public static boolean l(String str, CharSequence charSequence, boolean z) {
        if (z) {
            if (str != null && (charSequence instanceof String)) {
                return str.equalsIgnoreCase((String) charSequence);
            }
            if (str != charSequence) {
                if (str != null && charSequence != null && str.length() == charSequence.length()) {
                    int length = str.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        if (a.b(str.charAt(i2), charSequence.charAt(i2), true)) {
                        }
                    }
                }
                return false;
            }
            return true;
        }
        if (str != null && charSequence != null) {
            return str.contentEquals(charSequence);
        }
        if (str != null && (charSequence instanceof String)) {
            return str.equals(charSequence);
        }
        if (str != charSequence) {
            if (str != null && charSequence != null && str.length() == charSequence.length()) {
                int length2 = str.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    if (str.charAt(i3) == charSequence.charAt(i3)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static String m(byte[] bArr) {
        bArr.getClass();
        return new String(bArr, Charsets.UTF_8);
    }

    public static String n(int i2, byte[] bArr, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = bArr.length;
        }
        boolean z = (i4 & 4) == 0;
        bArr.getClass();
        kotlin.collections.c cVar = kotlin.collections.f.Companion;
        int length = bArr.length;
        cVar.getClass();
        kotlin.collections.c.a(i2, i3, length);
        if (!z) {
            return new String(bArr, i2, i3 - i2, Charsets.UTF_8);
        }
        CharsetDecoder charsetDecoderNewDecoder = Charsets.UTF_8.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i2, i3 - i2)).toString();
        string.getClass();
        return string;
    }

    public static byte[] o(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return bytes;
    }

    public static boolean p(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.endsWith(str2) : str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    public static boolean q(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static boolean r(int i2, int i3, int i4, String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.regionMatches(i2, str2, i3, i4) : str.regionMatches(z, i2, str2, i3, i4);
    }

    public static String s(int i2, String str) {
        if (i2 < 0) {
            com.google.gson.internal.c.g(i2, 46, "Count 'n' must be non-negative, but was ");
            return null;
        }
        if (i2 == 0) {
            return "";
        }
        int i3 = 1;
        if (i2 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length != 1) {
            StringBuilder sb = new StringBuilder(str.length() * i2);
            if (1 <= i2) {
                while (true) {
                    sb.append((CharSequence) str);
                    if (i3 == i2) {
                        break;
                    }
                    i3++;
                }
            }
            return sb.toString();
        }
        char cCharAt = str.charAt(0);
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = cCharAt;
        }
        return new String(cArr);
    }

    public static String t(String str, String str2, String str3, boolean z) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        int i2 = 0;
        int iP = StringsKt.P(0, str, str2, z);
        if (iP < 0) {
            return str;
        }
        int length = str2.length();
        int i3 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            com.google.gson.internal.c.e();
            return null;
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i2, iP);
            sb.append(str3);
            i2 = iP + length;
            if (iP >= str.length()) {
                break;
            }
            iP = StringsKt.P(iP + i3, str, str2, z);
        } while (iP > 0);
        sb.append((CharSequence) str, i2, str.length());
        return sb.toString();
    }

    public static String u(String str, char c2, char c3) {
        str.getClass();
        String strReplace = str.replace(c2, c3);
        strReplace.getClass();
        return strReplace;
    }

    public static String v(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        int iR = StringsKt.R(str, str2, 0, false, 2);
        return iR < 0 ? str : StringsKt.b0(str, iR, str2.length() + iR, str3).toString();
    }

    public static boolean w(int i2, String str, String str2, boolean z) {
        str.getClass();
        return !z ? str.startsWith(str2, i2) : r(i2, 0, str2.length(), str, str2, z);
    }

    public static boolean x(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2) : r(0, 0, str2.length(), str, str2, z);
    }
}
