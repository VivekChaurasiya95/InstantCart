package in.swiggy.android.dls.span;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dls.textview.TextStyle;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.x;
import kotlin.sequences.s;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f45189a = {'<', '(', '[', '{', IOUtils.DIR_SEPARATOR_WINDOWS, '^', '-', '=', '$', '!', '|', ']', '}', ')', '?', '*', '+', FilenameUtils.EXTENSION_SEPARATOR, '>'};
    public static final HashMap b = new HashMap();

    public static String a(String str) {
        String strO = "";
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            strO = l.o(strO, x.t(f45189a, cCharAt) ? "\\" + cCharAt : String.valueOf(cCharAt));
        }
        return strO;
    }

    public static e b(String str, TextStyle textStyle) {
        str.getClass();
        textStyle.getClass();
        e eVar = new e();
        String strA = a("{{");
        String strA2 = a("}}");
        int length = "{{".length();
        int length2 = "}}".length();
        String strM = w.m(strA, ".*?", strA2);
        if (!StringsKt.T(str)) {
            HashMap map = b;
            if (!map.containsKey(strM)) {
                map.put(strM, new Regex(strM));
            }
            Regex regex = (Regex) map.get(strM);
            if (regex != null) {
                List listI = regex.i(str);
                kotlin.sequences.l lVarC = Regex.c(regex, str);
                int i2 = 0;
                for (Object obj : listI) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    eVar.i((String) obj);
                    MatchResult matchResult = (MatchResult) s.e(lVarC, i2);
                    if (matchResult != null) {
                        eVar.i(matchResult.getValue().substring(length, matchResult.getValue().length() - length2));
                        eVar.g(textStyle);
                    }
                    i2 = i3;
                }
            }
        }
        return eVar;
    }
}
