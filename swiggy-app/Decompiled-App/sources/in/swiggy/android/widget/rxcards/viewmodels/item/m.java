package in.swiggy.android.widget.rxcards.viewmodels.item;

import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77970a;
    public final /* synthetic */ p b;

    public /* synthetic */ m(p pVar, int i2) {
        this.f77970a = i2;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String discountTag;
        int i2 = this.f77970a;
        p pVar = this.b;
        switch (i2) {
            case 0:
                return new in.swiggy.android.dls.a(String.valueOf(pVar.g1.b), String.valueOf(pVar.p1.b));
            case 1:
                return String.valueOf(pVar.g1.b);
            case 2:
                Map mapP0 = pVar.P0();
                RestaurantEntity restaurantEntity = pVar.x;
                if (mapP0 != null && !mapP0.isEmpty()) {
                    Map mapP1 = pVar.P0();
                    return mapP1 == null ? p0.c() : mapP1;
                }
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = restaurantEntity.getWidgetId();
                aVar.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            case 3:
                pVar.M0();
                return Unit.f87273a;
            case 4:
                Restaurant restaurant = pVar.p0;
                String strK1 = pVar.W1;
                IFeatureFlags iFeatureFlags = pVar.S;
                OfferType offerTypeM = h0.M(restaurant, true, g0.d(iFeatureFlags));
                boolean z = o.f77972a[offerTypeM.ordinal()] == 1;
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
                String header = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeader() : null;
                if ((header == null || StringsKt.T(header)) && !z) {
                    return null;
                }
                Boolean boolValueOf = Boolean.valueOf(restaurant.isPromoted);
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
                HeaderTypeV2 headerType = aggregatedDiscountInfoV3X2 != null ? aggregatedDiscountInfoV3X2.getHeaderType() : null;
                if ((headerType == null ? -1 : o.b[headerType.ordinal()]) == 1) {
                    discountTag = strK1;
                } else {
                    AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
                    discountTag = aggregatedDiscountInfoV3X3 != null ? aggregatedDiscountInfoV3X3.getDiscountTag() : null;
                }
                in.swiggy.dls.componentkit.overlay.h hVar = new in.swiggy.dls.componentkit.overlay.h(boolValueOf, discountTag, false);
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X4 = h0.x(restaurant);
                HeaderTypeV2 headerType2 = aggregatedDiscountInfoV3X4 != null ? aggregatedDiscountInfoV3X4.getHeaderType() : null;
                if ((headerType2 == null ? -1 : o.b[headerType2.ordinal()]) == 1) {
                    strK1 = pVar.k1();
                }
                String str = strK1;
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X5 = h0.x(restaurant);
                HeaderTypeV2 headerType3 = aggregatedDiscountInfoV3X5 != null ? aggregatedDiscountInfoV3X5.getHeaderType() : null;
                String strK2 = (headerType3 != null ? o.b[headerType3.ordinal()] : -1) != 1 ? pVar.k1() : null;
                String strL = h0.L(pVar.x.getData(), true, true, g0.d(iFeatureFlags));
                OfferType offerType = OfferType.CRAZY_DEAL;
                return new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(hVar, str, strK2, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(strL, offerTypeM == offerType ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BLACK, offerTypeM, offerTypeM == offerType ? in.swiggy.android.commonsui.ui.g.dimen_30dp : in.swiggy.android.commonsui.ui.g.dimen_24dp), null, 48));
            default:
                return h0.O(pVar.p0.swiggyOneInfo, pVar.C);
        }
    }
}
