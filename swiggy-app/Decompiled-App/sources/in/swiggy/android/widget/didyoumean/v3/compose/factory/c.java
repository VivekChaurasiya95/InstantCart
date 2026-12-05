package in.swiggy.android.widget.didyoumean.v3.compose.factory;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.services.k;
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
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f70254a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f70255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f70256d;

    public c(k kVar, IFeatureFlags iFeatureFlags, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.analytics.interfaces.a aVar) {
        kVar.getClass();
        iFeatureFlags.getClass();
        kVar2.getClass();
        aVar.getClass();
        this.f70254a = kVar;
        this.b = iFeatureFlags;
        this.f70255c = kVar2;
        this.f70256d = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.listing.didyoumean.model.a.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.listing.didyoumean.model.a aVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.didyoumean.model.a ? (in.swiggy.android.tejas.feature.listing.didyoumean.model.a) listingCardEntity : null;
        if (aVar == null) {
            return null;
        }
        return e(aVar, hVar, false, null);
    }

    public final h0 e(in.swiggy.android.tejas.feature.listing.didyoumean.model.a aVar, h hVar, boolean z, b2 b2Var) {
        int i2 = hVar.f69877a;
        AnalyticsData analyticsData = aVar.getAnalyticsData();
        AnalyticsData analyticsDataCopyWithExtraParams = null;
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(i2 + 1));
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = aVar.getContextMetadata();
            String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            String widgetId = aVar.getWidgetId();
            aVar2.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId));
            Map<? extends String, ? extends String> mapC = hVar.f69881f;
            if (mapC == null) {
                mapC = p0.c();
            }
            linkedHashMap.putAll(mapC);
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData == null) {
                extraData = p0.c();
            }
            linkedHashMap.putAll(extraData);
            analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(linkedHashMap);
        }
        AnalyticsData analyticsData2 = analyticsDataCopyWithExtraParams;
        String strI = hVar.f69883h;
        if (StringsKt.T(strI)) {
            strI = androidx.compose.ui.unit.a.i(i2, aVar.getWidgetId(), ":");
        }
        b bVar = new b(aVar, strI, analyticsData2, hVar.f69886k, z, this.f70254a, this.b, this.f70255c, this.f70256d, b2Var);
        return new h0(bVar.f70253i, new DidYouMeanV3ComposeWidgetFactory$createItemSlot$1(1, bVar, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new DidYouMeanV3ComposeWidgetFactory$createItemSlot$2(0, bVar, b.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
