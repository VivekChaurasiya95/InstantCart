package in.swiggy.android.tejas.feature.listing.removefilter.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FilterType;
import com.swiggy.gandalf.widgets.v2.RemoveFilter;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.removefilter.model.RemoveFilterType;
import in.swiggy.android.tejas.feature.listing.removefilter.model.j;
import in.swiggy.android.tejas.utils.g;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c analyticsTransformer;

    public b(c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String string;
        RemoveFilterType removeFilterTypeValueOf;
        RemoveFilter removeFilter = (RemoveFilter) obj;
        removeFilter.getClass();
        c cVar = this.analyticsTransformer;
        Analytics analytics = removeFilter.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        ArrayList arrayListC = g.c(g.INSTANCE, removeFilter.getTitle(), removeFilter.getTitle_pre_string(), removeFilter.getTitle_post_string());
        Cta cta = removeFilter.getCta();
        FilterType filter_type = removeFilter.getFilter_type();
        if (filter_type != null) {
            try {
                string = filter_type instanceof FilterType.Unrecognized ? "UNRECOGNIZED" : filter_type.toString();
                if (string == null) {
                    string = "";
                }
                removeFilterTypeValueOf = RemoveFilterType.valueOf(string);
            } catch (Exception unused) {
                removeFilterTypeValueOf = RemoveFilterType.FILTER_TYPE_DEFAULT;
            }
        } else {
            string = "";
            removeFilterTypeValueOf = RemoveFilterType.valueOf(string);
        }
        return new j(arrayListC, cta, removeFilterTypeValueOf, analyticsData);
    }
}
