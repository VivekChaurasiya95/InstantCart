package in.swiggy.android.tejas.feature.home.model.staggeredgrid;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.IConsumeParentWidgetStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ListingCardEntity implements IScrollAnchor, IConsumeParentWidgetStyling {

    @NotNull
    private final f data;
    private CardListStyle parentStyling;
    private String scrollAnchorId;

    public d(f fVar, String str) {
        super(null, null, false, null, 15, null);
        this.data = fVar;
        this.scrollAnchorId = str;
        this.parentStyling = null;
    }

    public final f a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.data, dVar.data) && Intrinsics.e(this.scrollAnchorId, dVar.scrollAnchorId) && Intrinsics.e(this.parentStyling, dVar.parentStyling);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IConsumeParentWidgetStyling
    public final CardListStyle getParentStyling() {
        return this.parentStyling;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public final String getScrollAnchorId() {
        return this.scrollAnchorId;
    }

    public final int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        String str = this.scrollAnchorId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CardListStyle cardListStyle = this.parentStyling;
        return iHashCode2 + (cardListStyle != null ? cardListStyle.hashCode() : 0);
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IConsumeParentWidgetStyling
    public final void setParentStyling(CardListStyle cardListStyle) {
        this.parentStyling = cardListStyle;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public final void setScrollAnchorId(String str) {
        this.scrollAnchorId = str;
    }

    public final String toString() {
        return "StaggeredGridEntity(data=" + this.data + ", scrollAnchorId=" + this.scrollAnchorId + ", parentStyling=" + this.parentStyling + ")";
    }
}
