package in.swiggy.android.tejas.instamart.inlineFilters.data;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ListingCardEntity {
    private int actualSelectedTabPos;

    @NotNull
    private final a data;

    @NotNull
    private HashMap<String, List<Facet>> selectedFacets;

    @NotNull
    private final String widgetId;

    public b(a aVar, String str) {
        HashMap<String, List<Facet>> map = new HashMap<>();
        super(null, null, false, null, 15, null);
        this.data = aVar;
        this.widgetId = str;
        this.selectedFacets = map;
        this.actualSelectedTabPos = 0;
    }

    public final int a() {
        return this.actualSelectedTabPos;
    }

    public final a b() {
        return this.data;
    }

    public final HashMap c() {
        return this.selectedFacets;
    }

    public final void d(int i2) {
        this.actualSelectedTabPos = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.data, bVar.data) && Intrinsics.e(this.widgetId, bVar.widgetId) && Intrinsics.e(this.selectedFacets, bVar.selectedFacets) && this.actualSelectedTabPos == bVar.actualSelectedTabPos;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.actualSelectedTabPos) + ((this.selectedFacets.hashCode() + w.b(this.data.hashCode() * 31, 31, this.widgetId)) * 31);
    }

    public final String toString() {
        return "InlineFilterWidgetEntity(data=" + this.data + ", widgetId=" + this.widgetId + ", selectedFacets=" + this.selectedFacets + ", actualSelectedTabPos=" + this.actualSelectedTabPos + ")";
    }
}
