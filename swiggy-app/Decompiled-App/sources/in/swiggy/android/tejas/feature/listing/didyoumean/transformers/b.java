package in.swiggy.android.tejas.feature.listing.didyoumean.transformers;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.SpellCorrection;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.didyoumean.model.d;
import in.swiggy.android.tejas.feature.listing.didyoumean.model.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.sequences.s;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c fontTransformer;

    public b(c cVar) {
        cVar.getClass();
        this.fontTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Regex regexB;
        Regex regexB2;
        SpellCorrection spellCorrection = (SpellCorrection) obj;
        spellCorrection.getClass();
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.C0115a c0115a = in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.Companion;
        String title_pre_string = spellCorrection.getTitle_pre_string();
        c0115a.getClass();
        String strA = in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.C0115a.a(title_pre_string);
        String strA2 = in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.C0115a.a(spellCorrection.getTitle_post_string());
        int length = spellCorrection.getTitle_pre_string().length();
        int length2 = spellCorrection.getTitle_post_string().length();
        LabelFont labelFont = (LabelFont) this.fontTransformer.transform(spellCorrection.getTitle_font());
        String title_color = spellCorrection.getTitle_color();
        String strP = l.p(strA, in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.patternWildcard, "?", strA2);
        String title = spellCorrection.getTitle();
        int i2 = 0;
        if (!StringsKt.T(title) && (regexB2 = in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.C0115a.b(strP)) != null) {
            List listI = regexB2.i(title);
            kotlin.sequences.l lVarC = Regex.c(regexB2, title);
            int i3 = 0;
            for (Object obj2 : listI) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                String str = (String) obj2;
                if (str.length() > 0) {
                    if (labelFont == null || title_color == null || title_color.length() == 0) {
                        arrayList.add(new in.swiggy.android.tejas.feature.listing.didyoumean.model.c(str));
                    } else {
                        arrayList.add(new d(str, labelFont, title_color));
                    }
                    MatchResult matchResult = (MatchResult) s.e(lVarC, i3);
                    if (matchResult != null) {
                        String strSubstring = matchResult.getValue().substring(length, matchResult.getValue().length() - length2);
                        if (labelFont == null || title_color == null || title_color.length() == 0) {
                            arrayList.add(new in.swiggy.android.tejas.feature.listing.didyoumean.model.c(strSubstring));
                        } else {
                            arrayList.add(new d(strSubstring, labelFont, title_color));
                        }
                    }
                }
                i3 = i4;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.C0115a c0115a2 = in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.Companion;
        String sub_title_pre_string = spellCorrection.getSub_title_pre_string();
        c0115a2.getClass();
        String strA3 = in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.C0115a.a(sub_title_pre_string);
        String strA4 = in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.C0115a.a(spellCorrection.getSub_title_post_string());
        int length3 = spellCorrection.getSub_title_pre_string().length();
        int length4 = spellCorrection.getSub_title_post_string().length();
        LabelFont labelFont2 = (LabelFont) this.fontTransformer.transform(spellCorrection.getSub_title_font());
        String sub_title_color = spellCorrection.getSub_title_color();
        LabelFont labelFont3 = (LabelFont) this.fontTransformer.transform(spellCorrection.getSub_title_highlight_font());
        String sub_title_highlight_color = spellCorrection.getSub_title_highlight_color();
        String strP2 = l.p(strA3, in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.patternWildcard, "?", strA4);
        String sub_title = spellCorrection.getSub_title();
        if (!StringsKt.T(sub_title) && (regexB = in.swiggy.android.tejas.feature.listing.spellcorrection.transformers.a.C0115a.b(strP2)) != null) {
            List listI2 = regexB.i(sub_title);
            kotlin.sequences.l lVarC2 = Regex.c(regexB, sub_title);
            for (Object obj3 : listI2) {
                int i5 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                String str2 = (String) obj3;
                if (str2.length() > 0) {
                    if (labelFont2 == null || sub_title_color.length() == 0) {
                        arrayList2.add(new in.swiggy.android.tejas.feature.listing.didyoumean.model.c(str2));
                    } else {
                        arrayList2.add(new d(str2, labelFont2, sub_title_color));
                    }
                    MatchResult matchResult2 = (MatchResult) s.e(lVarC2, i2);
                    if (matchResult2 != null) {
                        String strSubstring2 = matchResult2.getValue().substring(length3, matchResult2.getValue().length() - length4);
                        if (labelFont3 == null || sub_title_highlight_color.length() == 0) {
                            arrayList2.add(new e(strSubstring2));
                        } else {
                            arrayList2.add(new d(strSubstring2, labelFont3, sub_title_highlight_color));
                        }
                    }
                }
                i2 = i5;
            }
        }
        return new in.swiggy.android.tejas.feature.listing.didyoumean.model.b(arrayList, arrayList2, spellCorrection.getCta());
    }
}
