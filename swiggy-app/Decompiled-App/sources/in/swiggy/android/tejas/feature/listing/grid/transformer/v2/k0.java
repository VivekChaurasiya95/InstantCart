package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.TextDecoration;
import in.swiggy.android.tejas.commons.listing.grid.model.TextStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textDecorationTransformer;

    public k0(in.swiggy.android.tejas.commons.transformers.c cVar, j0 j0Var) {
        cVar.getClass();
        this.fontTransformer = cVar;
        this.textDecorationTransformer = j0Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ImageInfoLayoutCard.TextStyle textStyle = (ImageInfoLayoutCard.TextStyle) obj;
        textStyle.getClass();
        LabelFont labelFont = (LabelFont) this.fontTransformer.transform(textStyle.getFont_name());
        if (labelFont == null) {
            return null;
        }
        Padding padding = textStyle.getPadding();
        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float left = padding != null ? padding.getLeft() : 0.0f;
        Padding padding2 = textStyle.getPadding();
        float top = padding2 != null ? padding2.getTop() : 0.0f;
        Padding padding3 = textStyle.getPadding();
        float right = padding3 != null ? padding3.getRight() : 0.0f;
        Padding padding4 = textStyle.getPadding();
        if (padding4 != null) {
            bottom = padding4.getBottom();
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding5 = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left, top, right, bottom);
        TextDecoration textDecoration = (TextDecoration) this.textDecorationTransformer.transform(textStyle.getDecoration());
        if (textDecoration == null) {
            textDecoration = TextDecoration.NONE;
        }
        return new TextStyle(textStyle.getText_color(), labelFont, padding5, textDecoration);
    }
}
