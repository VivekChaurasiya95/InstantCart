package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.DynamicWidget;
import com.swiggy.presentation.food.v2.WidgetBadgeElement;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dwTransformer;

    public a0(in.swiggy.android.tejas.feature.dynamicwidget.transformer.b bVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.dwTransformer = bVar;
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        WidgetBadgeElement widgetBadgeElement = (WidgetBadgeElement) obj;
        widgetBadgeElement.getClass();
        if (widgetBadgeElement.equals(new WidgetBadgeElement(null, null, null, null, 15, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.dwTransformer;
        DynamicWidget badge = widgetBadgeElement.getBadge();
        if (badge == null) {
            badge = new DynamicWidget(null, null, null, null, null, null, 63, null);
        }
        DynamicWidgetConfig dynamicWidgetConfig = (DynamicWidgetConfig) cVar.transform(badge);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
        Analytics analytics = widgetBadgeElement.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        AnalyticsData analyticsData = (AnalyticsData) cVar2.transform(analytics);
        if (dynamicWidgetConfig == null) {
            return null;
        }
        return new in.swiggy.android.tejas.commons.oldapi.models.menu.e(widgetBadgeElement.getId(), dynamicWidgetConfig, analyticsData);
    }
}
