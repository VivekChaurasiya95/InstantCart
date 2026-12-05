package in.swiggy.android.widget.rdg.compose.factory;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f76625a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f76626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f76627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f76628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f76629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f76630g;

    public e(b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, dagger.a aVar2, io.reactivex.internal.disposables.a aVar3, in.swiggy.android.listingkit.interfaces.e eVar, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar4) {
        b2Var.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        eVar.getClass();
        iFeatureFlags.getClass();
        aVar4.getClass();
        this.f76625a = b2Var;
        this.b = aVar;
        this.f76626c = aVar2;
        this.f76627d = aVar3;
        this.f76628e = eVar;
        this.f76629f = iFeatureFlags;
        this.f76630g = aVar4;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.listing.rdg.model.a.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        LinkedHashMap linkedHashMap;
        AnalyticsData analyticsDataCopyWithExtraParams;
        Map<String, String> metaData;
        listingCardEntity.getClass();
        String str = null;
        in.swiggy.android.tejas.feature.listing.rdg.model.a aVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.rdg.model.a ? (in.swiggy.android.tejas.feature.listing.rdg.model.a) listingCardEntity : null;
        if (aVar == null) {
            return null;
        }
        int i2 = hVar.f69877a;
        AnalyticsData analyticsData = aVar.getAnalyticsData();
        if (analyticsData == null) {
            analyticsData = (AnalyticsData) this.f76628e.a(i2, aVar);
        }
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(i2 + 1));
        }
        RequestContextMetadata contextMetadata = aVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String widgetId = aVar.getWidgetId();
        HashMap map = hVar.f69881f;
        if (analyticsData == null) {
            analyticsDataCopyWithExtraParams = null;
        } else {
            Map<String, String> extraData = analyticsData.getExtraData();
            if (extraData == null || extraData.isEmpty()) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                analyticsData.setExtraData(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId));
            }
            Map<String, String> extraData2 = analyticsData.getExtraData();
            if (extraData2 != null) {
                linkedHashMap = new LinkedHashMap(extraData2);
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
            } else {
                linkedHashMap = null;
            }
            analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(linkedHashMap);
        }
        aVar.setAnalyticsData(analyticsDataCopyWithExtraParams);
        String strValueOf = String.valueOf(i2);
        HashMap map2 = hVar.f69881f;
        RequestContextMetadata contextMetadata2 = aVar.getContextMetadata();
        if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
            str = metaData.get("collection_id");
        }
        c cVar = new c(aVar, this.f76629f, analyticsDataCopyWithExtraParams, strValueOf, map2, this.b, this.f76625a, new d(this, aVar), this.f76627d, hVar.p, str, ((in.swiggy.android.repositories.saveablecontexts.f) this.f76630g).Q().booleanValue());
        cVar.init();
        return new h0(cVar.v, new RdgComposeWidgetFactory$toItemSlots$1(1, cVar, c.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RdgComposeWidgetFactory$toItemSlots$2(0, cVar, c.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
