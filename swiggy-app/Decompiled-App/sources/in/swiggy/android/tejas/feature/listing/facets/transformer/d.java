package in.swiggy.android.tejas.feature.listing.facets.transformer;

import com.swiggy.gandalf.widgets.v2.FacetWidget;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FacetWidget.FacetInfo facetInfo = (FacetWidget.FacetInfo) obj;
        facetInfo.getClass();
        if (Intrinsics.e(facetInfo, new FacetWidget.FacetInfo(null, null, false, null, null, null, false, false, null, null, null, null, null, 0, null, 32767, null)) || StringsKt.T(facetInfo.getId())) {
            return null;
        }
        String id = facetInfo.getId();
        String label = facetInfo.getLabel();
        String operator_ = facetInfo.getOperator_();
        String description = facetInfo.getDescription();
        return new Facet(id, facetInfo.getId(), label, operator_, !StringsKt.T(description) ? description : null, facetInfo.getSelected(), facetInfo.getOpen_filter(), Intrinsics.e(facetInfo.getType(), FacetWidget.Type.TYPE_FIXED.INSTANCE) ? MultiLevelFacetType.FACET_TYPE_FIXED : MultiLevelFacetType.FACET_TYPE_QUICK, facetInfo.getIcon(), facetInfo.getSelected_icon(), Integer.valueOf(facetInfo.getRanking()));
    }
}
