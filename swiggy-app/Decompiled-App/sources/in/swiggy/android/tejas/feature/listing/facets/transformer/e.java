package in.swiggy.android.tejas.feature.listing.facets.transformer;

import com.swiggy.gandalf.widgets.v2.FacetWidget;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.feature.listing.facets.model.CardFacetType;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.listing.facets.model.k;
import in.swiggy.android.tejas.feature.listing.facets.model.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c facetGroupTransformer;

    public e(b bVar) {
        this.facetGroupTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FacetWidget facetWidget = (FacetWidget) obj;
        facetWidget.getClass();
        if (!facetWidget.equals(new FacetWidget(null, null, null, null, null, null, null, 127, null))) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = facetWidget.getFacets().iterator();
            while (it.hasNext()) {
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) this.facetGroupTransformer.transform((FacetWidget.Facet) it.next());
                if (eVar != null) {
                    arrayList.add(eVar);
                }
            }
            FacetWidget.Icon icon = facetWidget.getIcon();
            String filter_icon = icon != null ? icon.getFilter_icon() : null;
            if (filter_icon == null) {
                filter_icon = "";
            }
            FacetWidget.Icon icon2 = facetWidget.getIcon();
            String close_icon = icon2 != null ? icon2.getClose_icon() : null;
            in.swiggy.android.tejas.feature.listing.facets.model.c cVar = new in.swiggy.android.tejas.feature.listing.facets.model.c(filter_icon, close_icon != null ? close_icon : "");
            CardFacetType cardFacetType = Intrinsics.e(facetWidget.getType(), FacetWidget.FacetWidgetType.FACET_WIDGET_TYPE_FLATTENED_CIRCLE.INSTANCE) ? CardFacetType.FACET_WIDGET_TYPE_FLATTENED_CIRCLE : CardFacetType.FACET_WIDGET_TYPE_DEFAULT;
            if (!arrayList.isEmpty()) {
                return new in.swiggy.android.tejas.feature.listing.facets.model.b(new in.swiggy.android.tejas.feature.listing.facets.model.a(arrayList, (List) EmptyList.f87280a, (AnalyticsData) null, 0, 0, (in.swiggy.android.tejas.feature.listing.facets.model.h) null, (String) null, false, (GridLayout) null, (in.swiggy.android.tejas.feature.restaurant.model.i) null, cVar, cardFacetType, (k) null, (UIType) null, (RemoteLottieEntity) null, (Layout.Theme.ThemeInfo.ThemeType) null, (m) null, 255804), "null");
            }
        }
        return null;
    }
}
