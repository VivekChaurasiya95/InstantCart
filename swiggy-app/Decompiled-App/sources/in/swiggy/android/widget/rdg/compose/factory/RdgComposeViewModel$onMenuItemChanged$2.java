package in.swiggy.android.widget.rdg.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RdgComposeViewModel$onMenuItemChanged$2 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AnalyticsData analyticsData;
        String screenName;
        Map<String, String> metaData;
        c cVar = (c) this.receiver;
        cVar.getClass();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        in.swiggy.android.tejas.feature.listing.rdg.model.a aVar2 = cVar.f76612a;
        RequestContextMetadata contextMetadata = aVar2.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String widgetId = aVar2.getWidgetId();
        AnalyticsData analyticsData2 = aVar2.getAnalyticsData();
        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
        aVar.getClass();
        LinkedHashMap linkedHashMapE = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(requestId, widgetId, extraData);
        RequestContextMetadata contextMetadata2 = aVar2.getContextMetadata();
        if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
            linkedHashMapE.putAll(metaData);
        }
        Restaurant restaurant = cVar.f76623m;
        AnalyticsData analyticsData3 = aVar2.getAnalyticsData();
        if (analyticsData3 == null || (screenName = analyticsData3.getScreenName()) == null) {
            analyticsData = cVar.f76613c;
            if (analyticsData != null || (screenName = analyticsData.getScreenName()) == null || StringsKt.T(screenName)) {
                screenName = null;
            }
            if (screenName == null) {
                screenName = "affordable-meals";
            }
        } else {
            if (StringsKt.T(screenName)) {
                screenName = null;
            }
            if (screenName == null) {
                analyticsData = cVar.f76613c;
                if (analyticsData != null) {
                    screenName = null;
                } else {
                    screenName = null;
                }
                if (screenName == null) {
                    screenName = "affordable-meals";
                }
            }
        }
        String str = screenName;
        Integer intOrNull = StringsKt.toIntOrNull(cVar.f76614d);
        Restaurant restaurant2 = cVar.f76623m;
        String str2 = restaurant2.campaignId;
        FeaturedSection featuredSection = restaurant2.featuredSectionInfo;
        cVar.f76616f.k(in.swiggy.android.listingkit.providers.a.a(restaurant, null, str, "dish_view", intOrNull, linkedHashMapE, str2, featuredSection != null ? featuredSection.getSectionTitle() : null));
        return Unit.f87273a;
    }
}
