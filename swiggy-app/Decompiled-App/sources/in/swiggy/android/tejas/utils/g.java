package in.swiggy.android.tejas.utils;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.listing.removefilter.model.HighlightedTextType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.a0;
import kotlin.collections.x;
import kotlin.sequences.s;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    private static final String TAG = "HighlightTextUtils";

    @NotNull
    public static final String patternWildcard = ".*";

    @NotNull
    public static final g INSTANCE = new g();

    @NotNull
    private static final char[] escapeChars = {'<', '(', '[', '{', IOUtils.DIR_SEPARATOR_WINDOWS, '^', '-', '=', '$', '!', '|', ']', '}', ')', '?', '*', '+', FilenameUtils.EXTENSION_SEPARATOR, '>'};

    @NotNull
    private static HashMap<String, Regex> cachedRegexes = new HashMap<>();

    private g() {
    }

    public static String a(String str) {
        str.getClass();
        String strO = "";
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            strO = l.o(strO, x.t(escapeChars, cCharAt) ? "\\" + cCharAt : String.valueOf(cCharAt));
        }
        return strO;
    }

    public static ArrayList b(String str, String str2, String str3, HighlightedTextType highlightedTextType) {
        Object eVar;
        str.getClass();
        str2.getClass();
        str3.getClass();
        highlightedTextType.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            String strA = a(str2);
            String strA2 = a(str3);
            int length = str2.length();
            int length2 = str3.length();
            String str4 = strA + ".*?" + strA2;
            if (!StringsKt.T(str)) {
                if (!cachedRegexes.containsKey(str4)) {
                    cachedRegexes.put(str4, new Regex(str4));
                }
                Regex regex = cachedRegexes.get(str4);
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
                        arrayList.add(new in.swiggy.android.tejas.feature.listing.removefilter.model.e((String) obj));
                        MatchResult matchResult = (MatchResult) s.e(lVarC, i2);
                        if (matchResult != null) {
                            String strSubstring = matchResult.getValue().substring(length, matchResult.getValue().length() - length2);
                            switch (f.$EnumSwitchMapping$0[highlightedTextType.ordinal()]) {
                                case 1:
                                    eVar = new in.swiggy.android.tejas.feature.listing.removefilter.model.e(strSubstring);
                                    break;
                                case 2:
                                    eVar = new in.swiggy.android.tejas.feature.listing.removefilter.model.a(strSubstring);
                                    break;
                                case 3:
                                    eVar = new in.swiggy.android.tejas.feature.listing.removefilter.model.d(strSubstring);
                                    break;
                                case 4:
                                    eVar = new in.swiggy.android.tejas.feature.listing.removefilter.model.f(strSubstring);
                                    break;
                                case 5:
                                    eVar = new in.swiggy.android.tejas.feature.listing.removefilter.model.b(strSubstring);
                                    break;
                                case 6:
                                    eVar = new in.swiggy.android.tejas.feature.listing.removefilter.model.g(strSubstring);
                                    break;
                                case 7:
                                    eVar = new in.swiggy.android.tejas.feature.listing.removefilter.model.c(strSubstring);
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            arrayList.add(eVar);
                        }
                        i2 = i3;
                    }
                }
            }
            return arrayList;
        } catch (Exception e2) {
            w.l(TAG, e2);
            return a0.e(new in.swiggy.android.tejas.feature.listing.removefilter.model.e(str));
        }
    }

    public static /* synthetic */ ArrayList c(g gVar, String str, String str2, String str3) {
        HighlightedTextType highlightedTextType = HighlightedTextType.Bold;
        gVar.getClass();
        return b(str, str2, str3, highlightedTextType);
    }
}
