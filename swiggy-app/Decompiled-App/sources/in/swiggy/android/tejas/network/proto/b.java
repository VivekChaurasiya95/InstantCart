package in.swiggy.android.tejas.network.proto;

import defpackage.w;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final b INSTANCE = new b();

    @NotNull
    private static final List<Pair<Regex, String>> stringEnumReplacements;

    static {
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        stringEnumReplacements = a0.j(new Pair(new Regex("\"bannerType\"\\s*:\\s*\"LOTTIE\"", regexOption), "\"bannerType\":\"BANNER_TYPE_LOTTIE\""), new Pair(new Regex("\"cardType\"\\s*:\\s*\"FULL_SCREEN\"", regexOption), "\"cardType\":\"CARD_TYPE_FULL_SCREEN\""), new Pair(new Regex("\"position\"\\s*:\\s*\"TOP_RIGHT\"", regexOption), "\"position\":\"CROSS_BUTTON_POSITION_TOP_RIGHT\""));
    }

    private b() {
    }

    public static int a(int i2, String str) {
        if (i2 >= str.length() || str.charAt(i2) != '{') {
            return -1;
        }
        int length = str.length();
        boolean z = false;
        boolean z2 = false;
        int i3 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (z) {
                if (z2) {
                    z2 = false;
                } else if (cCharAt == '\\') {
                    z2 = true;
                } else if (cCharAt == '\"') {
                    z = false;
                }
            } else if (cCharAt == '\"') {
                z = true;
            } else if (cCharAt == '{') {
                i3++;
            } else if (cCharAt == '}' && (i3 = i3 - 1) == 0) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static String b(String str) {
        str.getClass();
        for (String str2 : in.swiggy.android.tejas.feature.dineout.restaurantcollection.c.a()) {
            if (StringsKt.K(str, str2, true)) {
                Regex.b.getClass();
                String strQuote = Pattern.quote(str2);
                strQuote.getClass();
                str = new Regex(w.D("\"(widgetType|widget_type)\"\\s*:\\s*\"", strQuote, "\""), RegexOption.IGNORE_CASE).g(str, new in.swiggy.android.tejas.feature.tracking.a(7));
            }
        }
        Iterator<T> it = stringEnumReplacements.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            str = ((Regex) pair.f87263a).replace(str, (String) pair.b);
        }
        return c(c(str, "info", new in.swiggy.android.tejas.feature.tracking.a(6)), "brandLogo", new in.swiggy.android.tejas.feature.tracking.a(5));
    }

    public static String c(String str, String str2, Function1 function1) {
        String strD = w.D("\"", str2, "\"");
        StringBuilder sb = new StringBuilder(str.length());
        int length = 0;
        while (length < str.length()) {
            int iR = StringsKt.R(str, strD, length, false, 4);
            if (iR == -1) {
                sb.append((CharSequence) str, length, str.length());
                break;
            }
            sb.append((CharSequence) str, length, iR);
            int iD = d(iR, str, strD);
            if (iD >= str.length() || str.charAt(iD) != '{') {
                sb.append((CharSequence) str, iR, strD.length() + iR);
                length = strD.length() + iR;
            } else {
                int iA = a(iD, str);
                if (iA == -1) {
                    sb.append((CharSequence) str, iR, str.length());
                    break;
                }
                int i2 = iD + 1;
                sb.append((CharSequence) str, iR, i2);
                sb.append((String) function1.invoke(str.substring(i2, iA)));
                sb.append('}');
                length = iA + 1;
            }
        }
        return sb.toString();
    }

    public static int d(int i2, String str, String str2) {
        int length = str2.length() + i2;
        while (length < str.length() && CharsKt.c(str.charAt(length))) {
            length++;
        }
        if (length < str.length() && str.charAt(length) == ':') {
            do {
                length++;
                if (length >= str.length()) {
                    break;
                }
            } while (CharsKt.c(str.charAt(length)));
        }
        return length;
    }
}
