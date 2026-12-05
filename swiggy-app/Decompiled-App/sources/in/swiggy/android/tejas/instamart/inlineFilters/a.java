package in.swiggy.android.tejas.instamart.inlineFilters;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.FacetWidget;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.SortConfig;
import com.swiggy.im.v1.InlineFilterCard;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.facets.model.e;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import in.swiggy.android.tejas.feature.listing.facets.transformer.b;
import in.swiggy.android.tejas.feature.listing.facets.transformer.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c facetGroupTransformer;

    @NotNull
    private final c headerTransformer;

    @NotNull
    private final c layoutTransformer;

    @NotNull
    private final c sortItemTransformer;

    public a(c cVar, b bVar, c cVar2, c cVar3, i iVar) {
        j4.u(cVar, cVar2, cVar3);
        this.analyticsTransformer = cVar;
        this.facetGroupTransformer = bVar;
        this.headerTransformer = cVar2;
        this.layoutTransformer = cVar3;
        this.sortItemTransformer = iVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String str;
        Map<String, String> extra_fields;
        InlineFilterCard inlineFilterCard = (InlineFilterCard) obj;
        inlineFilterCard.getClass();
        if (inlineFilterCard.equals(new InlineFilterCard(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        c cVar = this.headerTransformer;
        Header header_ = inlineFilterCard.getHeader_();
        if (header_ == null) {
            header_ = new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null);
        }
        GridHeaderData gridHeaderData = (GridHeaderData) cVar.transform(header_);
        c cVar2 = this.layoutTransformer;
        Layout layout = inlineFilterCard.getLayout();
        if (layout == null) {
            layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
        }
        GridLayout gridLayout = (GridLayout) cVar2.transform(layout);
        List<FacetWidget.Facet> facet_list = inlineFilterCard.getFacet_list();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = facet_list.iterator();
        while (it.hasNext()) {
            e eVar = (e) this.facetGroupTransformer.transform((FacetWidget.Facet) it.next());
            if (eVar != null) {
                arrayList.add(eVar);
            }
        }
        List<SortConfig> sort_configs = inlineFilterCard.getSort_configs();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = sort_configs.iterator();
        while (it2.hasNext()) {
            n nVar = (n) this.sortItemTransformer.transform((SortConfig) it2.next());
            if (nVar != null) {
                arrayList2.add(nVar);
            }
        }
        c cVar3 = this.analyticsTransformer;
        Analytics analytics = inlineFilterCard.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        in.swiggy.android.tejas.instamart.inlineFilters.data.a aVar = new in.swiggy.android.tejas.instamart.inlineFilters.data.a(gridHeaderData, gridLayout, arrayList, arrayList2, (AnalyticsData) cVar3.transform(analytics));
        Analytics analytics2 = inlineFilterCard.getAnalytics();
        if (analytics2 == null || (extra_fields = analytics2.getExtra_fields()) == null || (str = extra_fields.get("widgetId")) == null) {
            str = "null";
        }
        return new in.swiggy.android.tejas.instamart.inlineFilters.data.b(aVar, str);
    }
}
