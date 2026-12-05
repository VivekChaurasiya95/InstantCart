package in.swiggy.android.tejas.feature.listing.clusterwidget.transformer;

import com.swiggy.gandalf.widgets.v2.CardListStyle;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Padding;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CardListStyle cardListStyle = (CardListStyle) obj;
        cardListStyle.getClass();
        if (cardListStyle.equals(new CardListStyle(null, null, null, 7, null))) {
            return null;
        }
        Padding padding = cardListStyle.getPadding();
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding2 = padding != null ? new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : null;
        CornerRadius corner_radius = cardListStyle.getCorner_radius();
        return new in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle(padding2, corner_radius != null ? new in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()) : null, 0, 0, 12);
    }
}
