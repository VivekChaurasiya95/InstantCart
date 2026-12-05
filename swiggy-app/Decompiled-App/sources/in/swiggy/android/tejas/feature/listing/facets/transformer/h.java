package in.swiggy.android.tejas.feature.listing.facets.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.FacetWidget;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.SearchFilterSortWidget;
import com.swiggy.gandalf.widgets.v2.SortConfig;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.feature.listing.facets.model.CardFacetType;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.listing.facets.model.k;
import in.swiggy.android.tejas.feature.listing.facets.model.m;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c facetGroupTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c sortItemTransformer;

    public h(b bVar, i iVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.facetGroupTransformer = bVar;
        this.sortItemTransformer = iVar;
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SearchFilterSortWidget searchFilterSortWidget = (SearchFilterSortWidget) obj;
        searchFilterSortWidget.getClass();
        if (searchFilterSortWidget.equals(new SearchFilterSortWidget(null, null, null, null, 15, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = searchFilterSortWidget.getFacet_list().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) this.facetGroupTransformer.transform((FacetWidget.Facet) it.next());
            if (eVar != null) {
                arrayList.add(eVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = searchFilterSortWidget.getSort_configs().iterator();
        while (it2.hasNext()) {
            n nVar = (n) this.sortItemTransformer.transform((SortConfig) it2.next());
            if (nVar != null) {
                arrayList2.add(nVar);
            }
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics sort_analytics = searchFilterSortWidget.getSort_analytics();
        if (sort_analytics == null) {
            sort_analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.listing.facets.model.b(new in.swiggy.android.tejas.feature.listing.facets.model.a(arrayList, (List) arrayList2, (AnalyticsData) cVar.transform(sort_analytics), 0, 0, (in.swiggy.android.tejas.feature.listing.facets.model.h) null, (String) null, false, (GridLayout) null, (in.swiggy.android.tejas.feature.restaurant.model.i) null, (in.swiggy.android.tejas.feature.listing.facets.model.c) null, (CardFacetType) null, (k) null, (UIType) null, (RemoteLottieEntity) null, (Layout.Theme.ThemeInfo.ThemeType) null, (m) null, 261944), "null");
    }
}
