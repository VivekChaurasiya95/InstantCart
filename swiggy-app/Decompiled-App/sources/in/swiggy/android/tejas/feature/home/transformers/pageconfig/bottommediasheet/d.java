package in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet;

import com.swiggy.gandalf.widgets.v2.DismissButton;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButtonPosition;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c crossButtonPositionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c paddingTransformer;

    public d(c cVar, in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f fVar) {
        this.crossButtonPositionTransformer = cVar;
        this.paddingTransformer = fVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CrossButton transform(DismissButton dismissButton) {
        dismissButton.getClass();
        Padding padding = dismissButton.getPadding();
        PaddingInfo paddingInfo = padding != null ? (PaddingInfo) this.paddingTransformer.transform(padding) : null;
        CrossButtonPosition crossButtonPosition = (CrossButtonPosition) this.crossButtonPositionTransformer.transform(dismissButton.getPosition());
        if (crossButtonPosition == null) {
            crossButtonPosition = CrossButtonPosition.Invalid;
        }
        return new CrossButton(crossButtonPosition, dismissButton.getCreative_id(), paddingInfo);
    }
}
