package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.TextInfoWithBackground;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.PrimaryFacetTextInfoTag;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    public r(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.fontTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TextInfoWithBackground textInfoWithBackground = (TextInfoWithBackground) obj;
        textInfoWithBackground.getClass();
        if (!textInfoWithBackground.equals(new TextInfoWithBackground(null, null, null, null, null, null, 63, null))) {
            String text = textInfoWithBackground.getText();
            String str = !StringsKt.T(text) ? text : null;
            if (str != null) {
                LabelFont labelFont = (LabelFont) this.fontTransformer.transform(textInfoWithBackground.getFont());
                String text_color = textInfoWithBackground.getText_color();
                String str2 = !StringsKt.T(text_color) ? text_color : null;
                String background_color = textInfoWithBackground.getBackground_color();
                String str3 = !StringsKt.T(background_color) ? background_color : null;
                String border_color = textInfoWithBackground.getBorder_color();
                return new PrimaryFacetTextInfoTag(str, str2, str3, !StringsKt.T(border_color) ? border_color : null, labelFont);
            }
        }
        return null;
    }
}
