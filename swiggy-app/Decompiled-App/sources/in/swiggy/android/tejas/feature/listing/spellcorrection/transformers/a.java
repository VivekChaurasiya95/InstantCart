package in.swiggy.android.tejas.feature.listing.spellcorrection.transformers;

import com.swiggy.gandalf.widgets.v2.DidYouMean;
import defpackage.w;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.spellcorrection.model.b;
import in.swiggy.android.tejas.feature.listing.spellcorrection.model.d;
import in.swiggy.android.tejas.utils.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.x;
import kotlin.sequences.l;
import kotlin.sequences.s;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    public static final C0115a Companion = new C0115a(0);

    @NotNull
    private static final char[] escapeChars = {'<', '(', '[', '{', IOUtils.DIR_SEPARATOR_WINDOWS, '^', '-', '=', '$', '!', '|', ']', '}', ')', '?', '*', '+', FilenameUtils.EXTENSION_SEPARATOR, '>'};

    @NotNull
    private static HashMap<String, Regex> cachedRegexes = new HashMap<>();

    @NotNull
    private static final String patternWildcard = g.patternWildcard;

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DidYouMean didYouMean = (DidYouMean) obj;
        didYouMean.getClass();
        C0115a c0115a = Companion;
        String spell_correction_highlight_pre_string = didYouMean.getSpell_correction_highlight_pre_string();
        c0115a.getClass();
        String strA = C0115a.a(spell_correction_highlight_pre_string);
        String strA2 = C0115a.a(didYouMean.getSpell_correction_highlight_post_string());
        int length = didYouMean.getSpell_correction_highlight_pre_string().length();
        int length2 = didYouMean.getSpell_correction_highlight_post_string().length();
        String strM = w.m(strA, patternWildcard, strA2);
        String spell_correction_string = didYouMean.getSpell_correction_string();
        if (!StringsKt.T(spell_correction_string)) {
            Regex regexB = C0115a.b(strM);
            ArrayList arrayList = new ArrayList();
            if (regexB != null) {
                List listI = regexB.i(spell_correction_string);
                l lVarC = Regex.c(regexB, spell_correction_string);
                int i2 = 0;
                for (Object obj2 : listI) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    String str = (String) obj2;
                    if (str.length() > 0) {
                        arrayList.add(new b(str));
                        MatchResult matchResult = (MatchResult) s.e(lVarC, i2);
                        if (matchResult != null) {
                            arrayList.add(new b(matchResult.getValue().substring(length, matchResult.getValue().length() - length2)));
                        }
                    }
                    i2 = i3;
                }
                return new d(arrayList);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a$a, reason: collision with other inner class name */
    public static final class C0115a {
        public /* synthetic */ C0115a(int i2) {
            this();
        }

        public static String a(String str) {
            str.getClass();
            String strO = "";
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                a.Companion.getClass();
                strO = androidx.camera.camera2.internal.l.o(strO, x.t(a.escapeChars, cCharAt) ? "\\" + cCharAt : String.valueOf(cCharAt));
            }
            return strO;
        }

        public static Regex b(String str) {
            if (!a.cachedRegexes.containsKey(str)) {
                a.cachedRegexes.put(str, new Regex(str));
            }
            return (Regex) a.cachedRegexes.get(str);
        }

        private C0115a() {
        }
    }
}
