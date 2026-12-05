package in.swiggy.android.widget.rxcards.viewmodels;

import android.text.SpannableString;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBundle;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77959a;
    public final /* synthetic */ in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b b;

    public /* synthetic */ g(in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b bVar, int i2) {
        this.f77959a = i2;
        this.b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01fc  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map<String, String> metaData;
        String discountTag;
        Map<String, String> extraData;
        int i2 = this.f77959a;
        boolean z = true;
        in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b bVar = this.b;
        switch (i2) {
            case 0:
                j jVar = (j) bVar;
                Map<String, String> extraData2 = jVar.u;
                RestaurantEntity restaurantEntity = jVar.f77987k;
                if (extraData2 == null) {
                    AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
                    extraData2 = analyticsData != null ? analyticsData.getExtraData() : null;
                    if (extraData2 == null) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = restaurantEntity.getWidgetId();
                        Restaurant data = restaurantEntity.getData();
                        data.getClass();
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        if (!h0.T(data) && data.pocketHeroMenuPopup == null) {
                            z = false;
                        }
                        String strL = x0.l("PH", String.valueOf(z), dVarA);
                        Restaurant data2 = restaurantEntity.getData();
                        aVar.getClass();
                        extraData2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(requestId, widgetId, strL, data2);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(extraData2);
                RequestContextMetadata contextMetadata2 = restaurantEntity.getContextMetadata();
                if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
                    linkedHashMap.putAll(metaData);
                }
                return linkedHashMap;
            case 1:
                j jVar2 = (j) bVar;
                kotlin.jvm.functions.c cVar = jVar2.n;
                Lazy lazy = jVar2.W;
                jVar2.Z0((Map) lazy.getF87262a());
                jVar2.p3(jVar2.f77988l, jVar2.f77987k.getData().a(), jVar2.r, (Map) lazy.getF87262a());
                Restaurant restaurant = jVar2.S;
                CTA cta = restaurant.cta;
                Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(restaurant.isPromoted));
                RestaurantBundle.INSTANCE.getClass();
                HashMap mapE = p0.e(pair, new Pair("restaurant_meta_data", RestaurantBundle.Companion.a(restaurant)), new Pair("source-widget-id", jVar2.y), new Pair("sourceWidgetCached", Boolean.valueOf(jVar2.z)));
                if ("menu".equals(jVar2.s)) {
                    cVar.invoke("similar_restaurants", restaurant.mId, mapE);
                } else if (cta != null) {
                    String type = cta.getType();
                    if (type == null) {
                        type = "";
                    }
                    if (StringsKt.T(type)) {
                        cVar.invoke("menu", restaurant.mId, mapE);
                    } else {
                        String link = cta.getLink();
                        if (link == null) {
                            link = "";
                        }
                        if (StringsKt.T(link)) {
                            cVar.invoke("menu", restaurant.mId, mapE);
                        } else {
                            String type2 = cta.getType();
                            if (type2 == null) {
                                type2 = "";
                            }
                            String link2 = cta.getLink();
                            cVar.invoke(type2, link2 != null ? link2 : "", mapE);
                        }
                    }
                } else {
                    cVar.invoke("menu", restaurant.mId, mapE);
                }
                jVar2.D.a();
                return Unit.f87273a;
            case 2:
                j jVar3 = (j) bVar;
                Restaurant restaurant2 = jVar3.S;
                String strQ0 = jVar3.g1;
                IFeatureFlags iFeatureFlags = jVar3.J;
                OfferType offerTypeM = h0.M(restaurant2, true, g0.d(iFeatureFlags));
                boolean z2 = i.f77961a[offerTypeM.ordinal()] == 1;
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant2);
                String header = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeader() : null;
                if ((header == null || StringsKt.T(header)) && !z2) {
                    return null;
                }
                Boolean boolValueOf = Boolean.valueOf(restaurant2.isPromoted);
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant2);
                HeaderTypeV2 headerType = aggregatedDiscountInfoV3X2 != null ? aggregatedDiscountInfoV3X2.getHeaderType() : null;
                if ((headerType == null ? -1 : i.b[headerType.ordinal()]) == 1) {
                    discountTag = strQ0;
                } else {
                    AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant2);
                    discountTag = aggregatedDiscountInfoV3X3 != null ? aggregatedDiscountInfoV3X3.getDiscountTag() : null;
                }
                in.swiggy.dls.componentkit.overlay.h hVar = new in.swiggy.dls.componentkit.overlay.h(boolValueOf, discountTag, false);
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X4 = h0.x(restaurant2);
                HeaderTypeV2 headerType2 = aggregatedDiscountInfoV3X4 != null ? aggregatedDiscountInfoV3X4.getHeaderType() : null;
                if ((headerType2 == null ? -1 : i.b[headerType2.ordinal()]) == 1) {
                    strQ0 = jVar3.Q0();
                }
                String str = strQ0;
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X5 = h0.x(restaurant2);
                HeaderTypeV2 headerType3 = aggregatedDiscountInfoV3X5 != null ? aggregatedDiscountInfoV3X5.getHeaderType() : null;
                String strQ1 = (headerType3 != null ? i.b[headerType3.ordinal()] : -1) != 1 ? jVar3.Q0() : null;
                String strL2 = h0.L(restaurant2, true, true, g0.d(iFeatureFlags));
                OfferType offerType = OfferType.CRAZY_DEAL;
                return new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(hVar, str, strQ1, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(strL2, offerTypeM == offerType ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BLACK, offerTypeM, offerTypeM == offerType ? in.swiggy.android.commonsui.ui.g.dimen_30dp : in.swiggy.android.commonsui.ui.g.dimen_24dp), null, 48));
            case 3:
                Restaurant restaurant3 = ((j) bVar).S;
                String strC = restaurant3.c();
                strC.getClass();
                if (strC.length() > 0) {
                    return new SpannableString(restaurant3.c());
                }
                return null;
            case 4:
                j jVar4 = (j) bVar;
                return h0.O(jVar4.S.swiggyOneInfo, jVar4.q);
            case 5:
                j jVar5 = (j) bVar;
                return new in.swiggy.android.dls.a(String.valueOf(jVar5.X.b), String.valueOf(jVar5.Y.b));
            case 6:
                return String.valueOf(((j) bVar).X.b);
            default:
                q qVar = (q) bVar;
                Map mapP0 = qVar.P0();
                if (mapP0 == null || mapP0.isEmpty()) {
                    AnalyticsData analyticsData2 = qVar.f78009k.getAnalyticsData();
                    return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? p0.c() : extraData;
                }
                Map mapP1 = qVar.P0();
                return mapP1 == null ? p0.c() : mapP1;
        }
    }
}
