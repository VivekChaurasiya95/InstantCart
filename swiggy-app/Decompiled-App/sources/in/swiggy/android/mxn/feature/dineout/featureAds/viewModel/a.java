package in.swiggy.android.mxn.feature.dineout.featureAds.viewModel;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.CarouselInfoItem;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58594a;
    public final /* synthetic */ d b;

    public /* synthetic */ a(d dVar, int i2) {
        this.f58594a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnalyticsData analyticsData;
        in.swiggy.android.mxn.feature.dynamicwidget.e eVar;
        DynamicCreativeConfig dynamicCreativeConfig;
        AnalyticsData analytics;
        String impressionObjectName;
        String value;
        AutoscrollConfig autoscrollConfig;
        int i2 = this.f58594a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                CarouselInfoItem carouselInfoItem = (CarouselInfoItem) CollectionsKt.W(iIntValue, dVar.f58597a.getData().getInfo());
                if (carouselInfoItem instanceof CarouselInfoItem.DynamicWidget) {
                    analyticsData = ((CarouselInfoItem.DynamicWidget) carouselInfoItem).getConfig().getAnalytics();
                } else if (carouselInfoItem instanceof CarouselInfoItem.FoodBytes) {
                    analyticsData = ((CarouselInfoItem.FoodBytes) carouselInfoItem).getReelEntity().getData().a();
                } else if (carouselInfoItem instanceof CarouselInfoItem.Meal) {
                    Object objW = CollectionsKt.W(iIntValue, dVar.G);
                    in.swiggy.android.widget.item.meals.c cVar = objW instanceof in.swiggy.android.widget.item.meals.c ? (in.swiggy.android.widget.item.meals.c) objW : null;
                    analyticsData = (cVar == null || (eVar = cVar.f74515a) == null || (dynamicCreativeConfig = eVar.f58776k) == null || (analytics = dynamicCreativeConfig.getAnalytics()) == null) ? ((CarouselInfoItem.Meal) carouselInfoItem).getEntity().getAnalyticsData() : analytics;
                } else {
                    if (carouselInfoItem != null) {
                        p.j();
                        return null;
                    }
                    analyticsData = null;
                }
                if (analyticsData != null && (impressionObjectName = analyticsData.getImpressionObjectName()) != null && !StringsKt.T(impressionObjectName) && (value = analyticsData.getValue()) != null && !StringsKt.T(value)) {
                    in.swiggy.android.analytics.interfaces.a aVar = dVar.w;
                    if (aVar == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    String screenName = analyticsData.getScreenName();
                    String impressionObjectName2 = analyticsData.getImpressionObjectName();
                    if (impressionObjectName2 == null) {
                        impressionObjectName2 = "";
                    }
                    String value2 = analyticsData.getValue();
                    if (value2 == null) {
                        value2 = "";
                    }
                    String strValueOf = String.valueOf(iIntValue);
                    String context = analyticsData.getContext();
                    if (context == null) {
                        context = "";
                    }
                    in.swiggy.android.analytics.gtm.c cVarI = aVar.i(screenName, impressionObjectName2, value2, strValueOf, context, analyticsData.getExtraData());
                    in.swiggy.android.analytics.interfaces.a aVar2 = dVar.w;
                    if (aVar2 == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    aVar2.a(cVarI);
                }
                return Unit.f87273a;
            case 1:
                Integer num = (Integer) obj;
                num.getClass();
                dVar.I.setValue(num);
                return Unit.f87273a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                GridLayout layout = dVar.f58597a.getData().getLayout();
                if (layout != null && (autoscrollConfig = layout.getAutoscrollConfig()) != null && autoscrollConfig.isEnabled()) {
                    dVar.c0.f(zBooleanValue);
                }
                return Unit.f87273a;
        }
    }
}
