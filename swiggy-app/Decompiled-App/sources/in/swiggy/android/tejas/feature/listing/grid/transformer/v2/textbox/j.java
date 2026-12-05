package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox;

import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.TextBoxHeaderStyling;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c alignmentTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    public j(i iVar, g gVar) {
        this.fontTransformer = iVar;
        this.alignmentTransformer = gVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TextBoxV2.TextStyle textStyle = (TextBoxV2.TextStyle) obj;
        textStyle.getClass();
        if (Intrinsics.e(textStyle, new TextBoxV2.TextStyle(0, null, null, 0, null, null, false, null, 255, null))) {
            return null;
        }
        return new TextBoxHeaderStyling(Integer.valueOf(textStyle.getText_size()), textStyle.getText_color(), (LabelFont) this.fontTransformer.transform(textStyle.getText_font_name()), Integer.valueOf(textStyle.getMax_lines()), (LabelAlignment) this.alignmentTransformer.transform(textStyle.getAlignment()), textStyle.getShow_separator());
    }
}
