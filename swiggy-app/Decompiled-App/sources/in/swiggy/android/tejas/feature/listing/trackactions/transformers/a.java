package in.swiggy.android.tejas.feature.listing.trackactions.transformers;

import com.swiggy.gandalf.widgets.v2.ActionWidget;
import com.swiggy.gandalf.widgets.v2.Analytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    public a(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ActionWidget actionWidget = (ActionWidget) obj;
        actionWidget.getClass();
        in.swiggy.android.tejas.feature.listing.trackactions.model.a aVar = new in.swiggy.android.tejas.feature.listing.trackactions.model.a(actionWidget);
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics analytics = actionWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        aVar.setAnalyticsData((AnalyticsData) cVar.transform(analytics));
        return aVar;
    }
}
