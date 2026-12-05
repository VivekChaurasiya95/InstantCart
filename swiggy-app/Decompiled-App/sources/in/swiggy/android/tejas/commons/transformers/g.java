package in.swiggy.android.tejas.commons.transformers;

import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements c {

    @NotNull
    private final c fontTransformer;

    public g(c cVar) {
        cVar.getClass();
        this.fontTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final TextInfoV2 transform(TextInfo textInfo) {
        textInfo.getClass();
        if (Intrinsics.e(textInfo, new TextInfo(null, null, null, false, null, null, null, 127, null))) {
            return null;
        }
        String info = textInfo.getInfo();
        return new TextInfoV2(!StringsKt.T(info) ? info : null, textInfo.getColor(), (LabelFont) this.fontTransformer.transform(textInfo.getFont()), Boolean.valueOf(textInfo.getStrike_through()), textInfo.getBackground_color());
    }
}
