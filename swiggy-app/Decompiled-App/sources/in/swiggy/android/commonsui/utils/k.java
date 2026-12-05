package in.swiggy.android.commonsui.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f32650a = {'<', '(', '[', '{', IOUtils.DIR_SEPARATOR_WINDOWS, '^', '-', '=', '$', '!', '|', ']', '}', ')', '?', '*', '+', FilenameUtils.EXTENSION_SEPARATOR, '>'};
    public static final HashMap b = new HashMap();

    public static String a(String str) {
        str.getClass();
        String strO = "";
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            strO = androidx.camera.camera2.internal.l.o(strO, kotlin.collections.x.t(f32650a, cCharAt) ? "\\" + cCharAt : String.valueOf(cCharAt));
        }
        return strO;
    }

    public static ArrayList b(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        try {
            ArrayList arrayList = new ArrayList();
            String strA = a(str2);
            String strA2 = a(str3);
            int length = str2.length();
            int length2 = str3.length();
            String str4 = strA + ".*?" + strA2;
            if (!StringsKt.T(str)) {
                HashMap map = b;
                if (!map.containsKey(str4)) {
                    map.put(str4, new Regex(str4));
                }
                Regex regex = (Regex) map.get(str4);
                if (regex != null) {
                    List listI = regex.i(str);
                    kotlin.sequences.l lVarC = Regex.c(regex, str);
                    int i2 = 0;
                    for (Object obj : listI) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        String str5 = (String) obj;
                        str5.getClass();
                        arrayList.add(new m(str5));
                        MatchResult matchResult = (MatchResult) kotlin.sequences.s.e(lVarC, i2);
                        if (matchResult != null) {
                            arrayList.add(new l(matchResult.getValue().substring(length, matchResult.getValue().length() - length2)));
                        }
                        i2 = i3;
                    }
                }
            }
            return arrayList;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("HighlightTextUtils", e2);
            return kotlin.collections.a0.e(new m(str));
        }
    }
}
