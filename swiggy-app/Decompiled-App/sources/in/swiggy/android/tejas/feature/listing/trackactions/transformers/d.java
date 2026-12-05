package in.swiggy.android.tejas.feature.listing.trackactions.transformers;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.OrderInfoInstructionsWidget;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    public d(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OrderInfoInstructionsWidget orderInfoInstructionsWidget = (OrderInfoInstructionsWidget) obj;
        orderInfoInstructionsWidget.getClass();
        in.swiggy.android.tejas.feature.listing.trackactions.model.c cVar = new in.swiggy.android.tejas.feature.listing.trackactions.model.c(orderInfoInstructionsWidget);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
        Analytics analytics = orderInfoInstructionsWidget.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        cVar.setAnalyticsData((AnalyticsData) cVar2.transform(analytics));
        return cVar;
    }
}
