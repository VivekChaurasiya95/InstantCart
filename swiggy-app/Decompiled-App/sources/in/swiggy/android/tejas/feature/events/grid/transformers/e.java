package in.swiggy.android.tejas.feature.events.grid.transformers;

import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.TextContainer;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TextWithLimiter;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.TextContainerV2;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c containerStyleV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textWithLimiterTransformer;

    public e(in.swiggy.android.tejas.commons.transformers.c cVar, f fVar, ContainerStyleV2Transformer containerStyleV2Transformer) {
        cVar.getClass();
        this.textInfoTransformer = cVar;
        this.textWithLimiterTransformer = fVar;
        this.containerStyleV2Transformer = containerStyleV2Transformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TextContainer textContainer = (TextContainer) obj;
        textContainer.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoTransformer;
        TextInfo text = textContainer.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(text);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textWithLimiterTransformer;
        TextWithLimiter text_with_limiter = textContainer.getText_with_limiter();
        if (text_with_limiter == null) {
            text_with_limiter = new TextWithLimiter(null, null, null, 7, null);
        }
        TextLimiterInternal textLimiterInternal = (TextLimiterInternal) cVar2.transform(text_with_limiter);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.containerStyleV2Transformer;
        ContainerStyle container_style = textContainer.getContainer_style();
        if (container_style == null) {
            container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        return new TextContainerV2(textInfoV2, textLimiterInternal, (ContainerStyleV2) cVar3.transform(container_style));
    }
}
