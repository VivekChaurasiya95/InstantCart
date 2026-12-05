package in.swiggy.android.widget.deal.and.offer.compose.factory;

import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealAndOfferInfo;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealAndOfferInfoEntity;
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
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f70068a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f70069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f70070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f70071e;

    public c(b2 b2Var, e eVar, in.swiggy.android.analytics.interfaces.a aVar, j jVar, p pVar) {
        b2Var.getClass();
        eVar.getClass();
        aVar.getClass();
        jVar.getClass();
        pVar.getClass();
        this.f70068a = b2Var;
        this.b = eVar;
        this.f70069c = aVar;
        this.f70070d = jVar;
        this.f70071e = pVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(DealAndOfferInfoEntity.class));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        AnalyticsData analyticsDataCopy$default;
        Map<String, String> mapC;
        int i2 = hVar.f69877a;
        listingCardEntity.getClass();
        AnalyticsData analyticsDataCopyWithExtraParams = null;
        DealAndOfferInfoEntity dealAndOfferInfoEntity = listingCardEntity instanceof DealAndOfferInfoEntity ? (DealAndOfferInfoEntity) listingCardEntity : null;
        if (dealAndOfferInfoEntity == null) {
            return null;
        }
        String scrollAnchorId = dealAndOfferInfoEntity.getScrollAnchorId();
        if (scrollAnchorId == null) {
            scrollAnchorId = "";
        }
        AnalyticsData analyticsData = dealAndOfferInfoEntity.getData().getAnalyticsData();
        if (analyticsData == null || (analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, Integer.valueOf(i2), null, null, 223, null)) == null) {
            analyticsDataCopy$default = (AnalyticsData) this.b.a(i2, dealAndOfferInfoEntity);
        }
        RequestContextMetadata contextMetadata = dealAndOfferInfoEntity.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String strK = com.airbnb.lottie.compose.a.k(i2, "do_deal_and_offer_", "_", scrollAnchorId, requestId != null ? requestId : "");
        DealAndOfferInfo data = dealAndOfferInfoEntity.getData();
        RequestContextMetadata contextMetadata2 = dealAndOfferInfoEntity.getContextMetadata();
        String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
        if (analyticsDataCopy$default != null) {
            Map<String, String> extraData = analyticsDataCopy$default.getExtraData();
            if (extraData == null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, scrollAnchorId);
            } else {
                mapC = extraData.isEmpty() ? null : extraData;
                if (mapC == null) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                    mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, scrollAnchorId);
                }
            }
            analyticsDataCopyWithExtraParams = analyticsDataCopy$default.copyWithExtraParams(new LinkedHashMap(mapC));
        }
        b bVar = new b(strK, data, this.f70068a, this.f70069c, analyticsDataCopyWithExtraParams, hVar.f69878c, this.f70070d, this.f70071e);
        return new h0(bVar.r, new DealAndOfferComposeWidgetFactory$toItemSlots$1(1, bVar, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new DealAndOfferComposeWidgetFactory$toItemSlots$2(0, bVar, b.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
