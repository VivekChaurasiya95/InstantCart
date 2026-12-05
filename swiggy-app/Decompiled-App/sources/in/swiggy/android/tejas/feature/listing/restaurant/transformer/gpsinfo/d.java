package in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo;

import com.swiggy.gandalf.widgets.v2.PositionNetflixStyle;
import in.swiggy.android.tejas.commons.events.grid.model.PositionRankingWidget;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    public d(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.fontTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PositionNetflixStyle positionNetflixStyle = (PositionNetflixStyle) obj;
        positionNetflixStyle.getClass();
        if (Intrinsics.e(positionNetflixStyle, new PositionNetflixStyle(null, null, 0, 0, null, null, null, null, null, 511, null))) {
            return null;
        }
        return new PositionRankingWidget(positionNetflixStyle.getText(), positionNetflixStyle.getAsset_id(), positionNetflixStyle.getOuter_stroke(), positionNetflixStyle.getInner_stroke(), positionNetflixStyle.getOuter_gradient_colours(), positionNetflixStyle.getInner_gradient_colours(), positionNetflixStyle.getFill_gradient_colours(), (LabelFont) this.fontTransformer.transform(positionNetflixStyle.getFont_name()));
    }
}
