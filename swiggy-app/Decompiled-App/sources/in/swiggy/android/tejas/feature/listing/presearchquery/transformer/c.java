package in.swiggy.android.tejas.feature.listing.presearchquery.transformer;

import com.swiggy.gandalf.widgets.v2.Alignment;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.SearchItem;
import com.swiggy.gandalf.widgets.v2.SearchQueryList;
import com.swiggy.gandalf.widgets.v2.WidgetType;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemTransformer;

    public c(a aVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.itemTransformer = aVar;
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        LayoutAlignment layoutAlignment;
        PreSearchQueryWidgetType preSearchQueryWidgetType;
        SearchQueryList searchQueryList = (SearchQueryList) obj;
        searchQueryList.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = searchQueryList.getSearch_items().iterator();
        while (it.hasNext()) {
            PreSearchQueryItem preSearchQueryItem = (PreSearchQueryItem) this.itemTransformer.transform((SearchItem) it.next());
            if (preSearchQueryItem != null) {
                arrayList.add(preSearchQueryItem);
            }
        }
        Alignment alignment = searchQueryList.getAlignment();
        if (Intrinsics.e(alignment, Alignment.ALIGNMENT_CENTER.INSTANCE)) {
            layoutAlignment = LayoutAlignment.LAYOUT_ALIGNMENT_CENTER;
        } else {
            layoutAlignment = (!Intrinsics.e(alignment, Alignment.ALIGNMENT_LEFT.INSTANCE) && Intrinsics.e(alignment, Alignment.ALIGNMENT_RIGHT.INSTANCE)) ? LayoutAlignment.LAYOUT_ALIGNMENT_RIGHT : LayoutAlignment.LAYOUT_ALIGNMENT_LEFT;
        }
        LayoutAlignment layoutAlignment2 = layoutAlignment;
        WidgetType widget_type = searchQueryList.getWidget_type();
        if (Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_RECENT_SEARCHES.INSTANCE)) {
            preSearchQueryWidgetType = PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES;
        } else if (Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_TRENDING_SEARCHES.INSTANCE)) {
            preSearchQueryWidgetType = PreSearchQueryWidgetType.WIDGET_TYPE_TRENDING_SEARCHES;
        } else if (Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_PREDICTED_SEARCHES.INSTANCE)) {
            preSearchQueryWidgetType = PreSearchQueryWidgetType.WIDGET_TYPE_PREDICTED_SEARCHES;
        } else if (Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_FREQUENT_SEARCHES.INSTANCE)) {
            preSearchQueryWidgetType = PreSearchQueryWidgetType.WIDGET_TYPE_FREQUENT_SEARCHES;
        } else if (Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES.INSTANCE)) {
            preSearchQueryWidgetType = PreSearchQueryWidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES;
        } else if (Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_GRADIENT_SEARCHES.INSTANCE)) {
            preSearchQueryWidgetType = PreSearchQueryWidgetType.WIDGET_TYPE_GRADIENT_SEARCHES;
        } else {
            preSearchQueryWidgetType = Intrinsics.e(widget_type, WidgetType.WIDGET_TYPE_GRADIENT_SEARCHES_V2.INSTANCE) ? PreSearchQueryWidgetType.WIDGET_TYPE_GRADIENT_SEARCHES_V2 : PreSearchQueryWidgetType.WIDGET_TYPE_INVALID;
        }
        PreSearchQueryWidgetType preSearchQueryWidgetType2 = preSearchQueryWidgetType;
        String id = searchQueryList.getId();
        String title = searchQueryList.getTitle();
        int max_items_to_display = searchQueryList.getMax_items_to_display();
        int min_items_to_display = searchQueryList.getMin_items_to_display();
        String leading_icon = searchQueryList.getLeading_icon();
        String subtitle = searchQueryList.getSubtitle();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics analytics = searchQueryList.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new in.swiggy.android.tejas.feature.listing.presearchquery.model.a(id, title, preSearchQueryWidgetType2, max_items_to_display, min_items_to_display, arrayList, leading_icon, subtitle, false, (AnalyticsData) cVar.transform(analytics), searchQueryList.getBackground_image(), layoutAlignment2, searchQueryList.getRow_count(), 256);
    }
}
