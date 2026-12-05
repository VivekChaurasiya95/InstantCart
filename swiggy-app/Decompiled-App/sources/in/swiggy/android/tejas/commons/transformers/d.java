package in.swiggy.android.tejas.commons.transformers;

import com.swiggy.gandalf.widgets.v2.InlineSeparatorConfig;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.model.InlineSeparatorType;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements c {

    @NotNull
    private final GridPaddingTransformer gridPaddingTransformer;

    @NotNull
    private final c textInfoV2Transformer;

    public d(GridPaddingTransformer gridPaddingTransformer, c cVar) {
        cVar.getClass();
        this.gridPaddingTransformer = gridPaddingTransformer;
        this.textInfoV2Transformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        InlineSeparatorType inlineSeparatorType;
        InlineSeparatorConfig inlineSeparatorConfig = (InlineSeparatorConfig) obj;
        inlineSeparatorConfig.getClass();
        InlineSeparatorConfig.SeparatorType type = inlineSeparatorConfig.getType();
        type.getClass();
        if (type.equals(InlineSeparatorConfig.SeparatorType.SEPARATOR_TYPE_TEXT.INSTANCE)) {
            inlineSeparatorType = InlineSeparatorType.SEPARATOR_TYPE_TEXT;
        } else if (type.equals(InlineSeparatorConfig.SeparatorType.SEPARATOR_TYPE_SPACER.INSTANCE)) {
            inlineSeparatorType = InlineSeparatorType.SEPARATOR_TYPE_SPACER;
        } else {
            inlineSeparatorType = type.equals(InlineSeparatorConfig.SeparatorType.SEPARATOR_TYPE_INVALID.INSTANCE) ? InlineSeparatorType.SEPARATOR_TYPE_INVALID : InlineSeparatorType.SEPARATOR_TYPE_INVALID;
        }
        TextInfo text = inlineSeparatorConfig.getText();
        TextInfoV2 textInfoV2 = text != null ? (TextInfoV2) this.textInfoV2Transformer.transform(text) : null;
        GridPaddingTransformer gridPaddingTransformer = this.gridPaddingTransformer;
        InlineSeparatorConfig.InlineSeparatorConfigStyle style = inlineSeparatorConfig.getStyle();
        return new in.swiggy.android.tejas.commons.model.a(inlineSeparatorType, textInfoV2, gridPaddingTransformer.transform(style != null ? style.getPadding() : null));
    }
}
