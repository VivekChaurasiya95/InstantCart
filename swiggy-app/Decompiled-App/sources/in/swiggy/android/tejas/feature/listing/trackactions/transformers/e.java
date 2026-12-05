package in.swiggy.android.tejas.feature.listing.trackactions.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.OrderInfoToolbarWidget;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    public e(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OrderInfoToolbarWidget orderInfoToolbarWidget = (OrderInfoToolbarWidget) obj;
        orderInfoToolbarWidget.getClass();
        in.swiggy.android.tejas.feature.listing.trackactions.model.d dVar = new in.swiggy.android.tejas.feature.listing.trackactions.model.d(orderInfoToolbarWidget);
        in.swiggy.android.tejas.commons.transformers.c cVar = this.analyticsTransformer;
        Analytics analytics = orderInfoToolbarWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        dVar.setAnalyticsData((AnalyticsData) cVar.transform(analytics));
        return dVar;
    }
}
