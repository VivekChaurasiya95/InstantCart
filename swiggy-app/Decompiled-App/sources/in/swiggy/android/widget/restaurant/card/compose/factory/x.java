package in.swiggy.android.widget.restaurant.card.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76937a;
    public final in.swiggy.android.listingkit.interfaces.e b;

    public x(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.listingkit.interfaces.e eVar) {
        aVar.getClass();
        eVar.getClass();
        this.f76937a = aVar;
        this.b = eVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.restaurant.model.m.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.restaurant.model.m mVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.m ? (in.swiggy.android.tejas.feature.restaurant.model.m) listingCardEntity : null;
        if (mVar == null) {
            return null;
        }
        AnalyticsData analyticsData = mVar.getAnalyticsData();
        if (analyticsData == null) {
            analyticsData = (AnalyticsData) this.b.a(hVar.f69877a, mVar);
        }
        return e(mVar, hVar, analyticsData, new defpackage.h(23));
    }

    public final h0 e(in.swiggy.android.tejas.feature.restaurant.model.m mVar, in.swiggy.android.widget.compose.kit.h hVar, AnalyticsData analyticsData, Function0 function0) {
        Map<String, String> extraData;
        RequestContextMetadata contextMetadata = mVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String widgetId = mVar.getWidgetId();
        Map<String, String> extraData2 = analyticsData != null ? analyticsData.getExtraData() : null;
        if ((extraData2 == null || extraData2.isEmpty()) && analyticsData != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            analyticsData.setExtraData(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId));
        }
        in.swiggy.android.widget.p003super.savings.compose.a aVar = new in.swiggy.android.widget.p003super.savings.compose.a(mVar, this.f76937a, analyticsData != null ? analyticsData.copyWithExtraParams((analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? null : new LinkedHashMap(extraData)) : null, hVar.f69877a, function0);
        return new h0(aVar.f78766g, new SuperPlanValidityComposeWidgetFactory$createItemSlot$2(1, aVar, in.swiggy.android.widget.p003super.savings.compose.a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new SuperPlanValidityComposeWidgetFactory$createItemSlot$3(0, aVar, in.swiggy.android.widget.p003super.savings.compose.a.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
