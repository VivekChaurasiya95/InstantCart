package in.swiggy.android.tejas.feature.listing.facets.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.SortConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    public i(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SortConfig sortConfig = (SortConfig) obj;
        sortConfig.getClass();
        String key = sortConfig.getKey();
        String title = sortConfig.getTitle();
        boolean selected = sortConfig.getSelected();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics analytics = sortConfig.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new n(key, title, selected, (AnalyticsData) cVar.transform(analytics), sortConfig.getDefault_selection(), sortConfig.getOpen_sort(), sortConfig.getOpen_sort_label(), sortConfig.getIcon());
    }
}
