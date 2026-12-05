package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.GridWidget;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c cardTransformer;

    @NotNull
    private final ScrollAnchorTransformer scrollAnchorTransformer;

    public p(in.swiggy.android.tejas.commons.transformers.c cVar, ScrollAnchorTransformer scrollAnchorTransformer) {
        cVar.getClass();
        this.cardTransformer = cVar;
        this.scrollAnchorTransformer = scrollAnchorTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final GridEntity transform(GridWidget gridWidget) {
        gridWidget.getClass();
        ScrollAnchorTransformer scrollAnchorTransformer = this.scrollAnchorTransformer;
        ScrollAnchor scroll_anchor = gridWidget.getScroll_anchor();
        if (scroll_anchor == null) {
            scroll_anchor = new ScrollAnchor(null, null, false, 0, null, null, 63, null);
        }
        ScrollAnchorData scrollAnchorDataTransform = scrollAnchorTransformer.transform(scroll_anchor);
        CardGrid cardGrid = (CardGrid) this.cardTransformer.transform(gridWidget);
        if (cardGrid != null) {
            return new GridEntity(cardGrid, cardGrid.getId(), null, scrollAnchorDataTransform.getScrollAnchorId(), scrollAnchorDataTransform.getAnchorName(), scrollAnchorDataTransform.getScrollToAnchorPosition(), scrollAnchorDataTransform.getAnchorItemCount(), scrollAnchorDataTransform.getBehaviourType(), null, 260, null);
        }
        return null;
    }
}
