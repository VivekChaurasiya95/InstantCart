package in.swiggy.android.tejas.feature.search.suggestions.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c searchSuggestionTransformer;

    public g(c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar2.getClass();
        this.searchSuggestionTransformer = cVar;
        this.analyticsTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GlobalAutoSuggestion globalAutoSuggestion = (GlobalAutoSuggestion) obj;
        globalAutoSuggestion.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics analytics = globalAutoSuggestion.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar.transform(analytics);
        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = (in.swiggy.android.tejas.feature.search.suggestions.model.b) this.searchSuggestionTransformer.transform(globalAutoSuggestion);
        if (bVar != null) {
            return new in.swiggy.android.tejas.feature.search.suggestions.model.f(bVar, analyticsData, 2);
        }
        return null;
    }
}
