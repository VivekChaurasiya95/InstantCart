package in.swiggy.android.widget.supersavings.card.compose.factory;

import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f78803a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78804c;

    public a(b2 b2Var, e eVar, in.swiggy.android.analytics.interfaces.a aVar) {
        b2Var.getClass();
        eVar.getClass();
        aVar.getClass();
        this.f78803a = b2Var;
        this.b = eVar;
        this.f78804c = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.restaurant.model.q.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.restaurant.model.q qVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.q ? (in.swiggy.android.tejas.feature.restaurant.model.q) listingCardEntity : null;
        if (qVar == null) {
            return null;
        }
        AnalyticsData analyticsData = qVar.getAnalyticsData();
        if (analyticsData == null) {
            analyticsData = (AnalyticsData) this.b.a(hVar.f69877a, qVar);
        }
        return e(qVar, hVar, analyticsData, this.f78803a, new defpackage.h(23));
    }

    public final h0 e(in.swiggy.android.tejas.feature.restaurant.model.q qVar, h hVar, AnalyticsData analyticsData, b2 b2Var, Function0 function0) {
        Map<String, String> extraData;
        b2Var.getClass();
        int i2 = hVar.f69877a;
        RequestContextMetadata contextMetadata = qVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String widgetId = qVar.getWidgetId();
        Map<String, String> extraData2 = analyticsData != null ? analyticsData.getExtraData() : null;
        if ((extraData2 == null || extraData2.isEmpty()) && analyticsData != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            analyticsData.setExtraData(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId));
        }
        in.swiggy.android.widget.supersavings.card.compose.f fVar = new in.swiggy.android.widget.supersavings.card.compose.f(qVar, b2Var, this.f78804c, i2, analyticsData != null ? analyticsData.copyWithExtraParams((analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? null : new LinkedHashMap(extraData)) : null, function0);
        return new h0(fVar.f78802i, new SuperSavingsCardComposeWidgetFactory$createItemSlot$2(1, fVar, in.swiggy.android.widget.supersavings.card.compose.f.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new SuperSavingsCardComposeWidgetFactory$createItemSlot$3(0, fVar, in.swiggy.android.widget.supersavings.card.compose.f.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
