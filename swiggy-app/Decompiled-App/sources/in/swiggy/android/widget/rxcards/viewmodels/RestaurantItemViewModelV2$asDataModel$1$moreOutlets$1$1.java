package in.swiggy.android.widget.rxcards.viewmodels;

import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RestaurantItemViewModelV2$asDataModel$1$moreOutlets$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer position;
        p pVar = (p) this.receiver;
        in.swiggy.android.listingkit.handlers.c cVar = pVar.v;
        if (cVar != null) {
            RestaurantEntity restaurantEntity = pVar.f77997a;
            AnalyticsData analyticsDataL = pVar.l();
            cVar.J1(restaurantEntity, analyticsDataL != null ? analyticsDataL.getExtraData() : null, ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) pVar.C).f85010f.getValue()).f84864a, pVar.f77999d, new l(pVar, 1));
        }
        AnalyticsData analytics = pVar.f78003h.showMoreOutlets.getAnalytics();
        if (analytics != null) {
            in.swiggy.android.analytics.interfaces.a aVar = pVar.t;
            String screenName = analytics.getScreenName();
            String clickObjectName = analytics.getClickObjectName();
            String value = analytics.getValue();
            AnalyticsData analyticsDataL2 = pVar.l();
            int iIntValue = (analyticsDataL2 == null || (position = analyticsDataL2.getPosition()) == null) ? 9999 : position.intValue();
            String context = analytics.getContext();
            AnalyticsData analyticsDataL3 = pVar.l();
            pVar.t.d(aVar.s(screenName, clickObjectName, value, iIntValue, context, analyticsDataL3 != null ? analyticsDataL3.getExtraData() : null));
        }
        return Unit.f87273a;
    }
}
