package in.swiggy.android.tejas.feature.events.grid.transformers;

import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TextLimiter;
import com.swiggy.gandalf.widgets.v2.TextWithLimiter;
import com.swiggy.gandalf.widgets.v2.ToggleTextOption;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoV2Transformer;

    public f(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.textInfoV2Transformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TextInfo textInfo;
        TextInfo textInfo2;
        TextInfo textInfo3;
        ToggleTextOption collapse_option;
        ToggleTextOption expand_option;
        TextWithLimiter textWithLimiter = (TextWithLimiter) obj;
        textWithLimiter.getClass();
        if (Intrinsics.e(textWithLimiter, new TextWithLimiter(null, null, null, 7, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoV2Transformer;
        TextInfo text = textWithLimiter.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(text);
        TextLimiter limiter = textWithLimiter.getLimiter();
        int max_concise_lines = limiter != null ? limiter.getMax_concise_lines() : 0;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textInfoV2Transformer;
        TextLimiter limiter2 = textWithLimiter.getLimiter();
        if (limiter2 == null || (expand_option = limiter2.getExpand_option()) == null || (textInfo = expand_option.getText()) == null) {
            textInfo = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV3 = (TextInfoV2) cVar2.transform(textInfo);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.textInfoV2Transformer;
        TextLimiter limiter3 = textWithLimiter.getLimiter();
        if (limiter3 == null || (collapse_option = limiter3.getCollapse_option()) == null || (textInfo2 = collapse_option.getText()) == null) {
            textInfo2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV4 = (TextInfoV2) cVar3.transform(textInfo2);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.textInfoV2Transformer;
        TextLimiter limiter4 = textWithLimiter.getLimiter();
        if (limiter4 == null || (textInfo3 = limiter4.getTrailing_text()) == null) {
            textInfo3 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new TextLimiterInternal(textInfoV2, max_concise_lines, (TextInfoV2) cVar4.transform(textInfo3), textInfoV3, textInfoV4);
    }
}
