package in.swiggy.android.mxn.analytics;

import android.content.SharedPreferences;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.collection.model.RestaurantCollectionCtaEntity;
import in.swiggy.android.tejas.feature.listing.collection.model.f;
import in.swiggy.android.tejas.feature.restaurant.model.j;
import in.swiggy.android.tejas.feature.restaurant.model.m;
import in.swiggy.android.tejas.feature.restaurant.model.q;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.listingkit.interfaces.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58279a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f58280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f58281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f58282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f58283f;

    public d(String str, String str2, String str3, c cVar, SharedPreferences sharedPreferences) {
        str.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        this.f58279a = str;
        this.b = str2;
        this.f58280c = str3;
        this.f58281d = cVar;
        this.f58282e = sharedPreferences;
        this.f58283f = LazyKt.lazy(new in.swiggy.android.instamart_widgets.pdp.infocard.d(this, 29));
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x011e  */
    /* JADX WARN: Code duplicated, block: B:58:0x012d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0132  */
    /* JADX WARN: Code duplicated, block: B:69:0x0156  */
    /* JADX WARN: Code duplicated, block: B:70:0x015b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0163  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:79:0x016f  */
    /* JADX WARN: Code duplicated, block: B:81:0x017d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0188  */
    /* JADX WARN: Code duplicated, block: B:85:0x0192  */
    /* JADX WARN: Code duplicated, block: B:86:0x0197  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c0  */
    @Override // in.swiggy.android.listingkit.interfaces.e
    public final Object a(int i2, ListingCardEntity listingCardEntity) {
        String requestId;
        String requestId2;
        String str;
        String strN;
        FeaturedSection featuredSection;
        String sectionTitle;
        AnalyticsData analyticsData;
        Map<String, String> extraData;
        AnalyticsData analyticsData2;
        CollectionMetadata collectionMetadata;
        Integer numValueOf;
        RequestContextMetadata contextMetadata;
        String requestId3;
        boolean z;
        HashMap mapL;
        RequestContextMetadata contextMetadata2;
        Map<String, String> metaData;
        AnalyticsData analyticsData3;
        String requestId4;
        listingCardEntity.getClass();
        String str2 = "null";
        if (listingCardEntity instanceof f) {
            f fVar = (f) listingCardEntity;
            AnalyticsData analyticsData4 = fVar.getAnalyticsData();
            if (analyticsData4 != null) {
                String widgetId = fVar.getWidgetId();
                RequestContextMetadata contextMetadata3 = fVar.getContextMetadata();
                if (contextMetadata3 != null && (requestId4 = contextMetadata3.getRequestId()) != null) {
                    str2 = requestId4;
                }
                AnalyticsData analyticsDataCopyWithExtraParams = analyticsData4.copyWithExtraParams(widgetId, str2);
                if (analyticsDataCopyWithExtraParams != null) {
                    return analyticsDataCopyWithExtraParams;
                }
            }
            String strF = fVar.a().f();
            String strA = fVar.a().a();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata4 = fVar.getContextMetadata();
            requestId2 = contextMetadata4 != null ? contextMetadata4.getRequestId() : null;
            String widgetId2 = fVar.getWidgetId();
            aVar.getClass();
            return new AnalyticsData(this.f58279a, strA, strF, "impression-delivering-now-widget", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId2), 112, null);
        }
        if (listingCardEntity instanceof RestaurantCollectionCtaEntity) {
            RestaurantCollectionCtaEntity restaurantCollectionCtaEntity = (RestaurantCollectionCtaEntity) listingCardEntity;
            String collectionId = restaurantCollectionCtaEntity.getCollectionId();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata5 = restaurantCollectionCtaEntity.getContextMetadata();
            requestId2 = contextMetadata5 != null ? contextMetadata5.getRequestId() : null;
            String widgetId3 = restaurantCollectionCtaEntity.getWidgetId();
            aVar2.getClass();
            return new AnalyticsData(this.f58279a, null, collectionId, "impression-delivering-now-see-more", "click-delivering-now-see-more", null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId3), 98, null);
        }
        boolean z2 = listingCardEntity instanceof GridEntity;
        c cVar = this.f58281d;
        String str3 = this.b;
        if (z2) {
            GridWidgetItem widgetItem = ((GridEntity) listingCardEntity).getData().getWidgetItem();
            if (!(widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b)) {
                return cVar.a(i2, listingCardEntity);
            }
            in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem;
            bVar.e(str3);
            if (bVar.getWidgetType() != WidgetType.WIDGET_TYPE_ALL_GOURMET) {
                return cVar.a(i2, listingCardEntity);
            }
        } else {
            boolean z3 = listingCardEntity instanceof RestaurantEntity;
            String str4 = this.f58280c;
            if (z3) {
                RestaurantEntity restaurantEntity = (RestaurantEntity) listingCardEntity;
                Restaurant data = restaurantEntity.getData();
                String str5 = data.adTrackingID;
                str5.getClass();
                String str6 = !StringsKt.T(str5) ? "-ad" : "";
                String str7 = data.adTrackingID;
                str7.getClass();
                String strConcat = "impression-restaurant";
                if (StringsKt.T(str7)) {
                    if (!((Boolean) this.f58283f.getF87262a()).booleanValue()) {
                        str = null;
                    }
                    String str8 = data.adTrackingID;
                    str8.getClass();
                    strN = StringsKt.T(str8) ? "" : com.airbnb.lottie.compose.a.n(data.adTrackingID, "~", str4, "~", str3);
                    featuredSection = restaurantEntity.getData().featuredSectionInfo;
                    if (featuredSection != null) {
                        sectionTitle = featuredSection.getSectionTitle();
                    } else {
                        sectionTitle = null;
                    }
                    if (sectionTitle != null && !StringsKt.T(sectionTitle) && (analyticsData3 = restaurantEntity.getAnalyticsData()) != null) {
                        analyticsData3.addExtraParam(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SUB_SECTION, sectionTitle));
                    }
                    analyticsData = restaurantEntity.getAnalyticsData();
                    if (analyticsData != null) {
                        extraData = analyticsData.getExtraData();
                    } else {
                        extraData = null;
                    }
                    if (!u.K(extraData)) {
                        extraData = null;
                    }
                    if (extraData != null) {
                        coil3.svg.internal.a.g(data, extraData);
                    }
                    analyticsData2 = restaurantEntity.getAnalyticsData();
                    if (analyticsData2 == null) {
                        return analyticsData2;
                    }
                    String strConcat2 = "click-restaurant".concat(str6);
                    String str9 = data.mId;
                    collectionMetadata = restaurantEntity.getCollectionMetadata();
                    if (collectionMetadata != null) {
                        numValueOf = Integer.valueOf(collectionMetadata.getPosition());
                    } else {
                        numValueOf = null;
                    }
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    contextMetadata = restaurantEntity.getContextMetadata();
                    if (contextMetadata != null) {
                        requestId3 = contextMetadata.getRequestId();
                    } else {
                        requestId3 = null;
                    }
                    String widgetId4 = restaurantEntity.getWidgetId();
                    in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                    if (h0.T(data) && data.pocketHeroMenuPopup == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    String strL = x0.l("PH", String.valueOf(z), dVarA);
                    FeaturedSection featuredSection2 = restaurantEntity.getData().featuredSectionInfo;
                    requestId2 = featuredSection2 != null ? featuredSection2.getSectionTitle() : null;
                    aVar3.getClass();
                    mapL = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.l(requestId3, widgetId4, strL, requestId2, data);
                    contextMetadata2 = restaurantEntity.getContextMetadata();
                    if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
                        mapL.putAll(metaData);
                    }
                    return new AnalyticsData(this.f58279a, str9, strN, str, strConcat2, numValueOf, null, mapL, 64, null);
                }
                strConcat = "impression-restaurant".concat(str6);
                str = strConcat;
                String str10 = data.adTrackingID;
                str10.getClass();
                strN = StringsKt.T(str10) ? "" : com.airbnb.lottie.compose.a.n(data.adTrackingID, "~", str4, "~", str3);
                featuredSection = restaurantEntity.getData().featuredSectionInfo;
                if (featuredSection != null) {
                    sectionTitle = featuredSection.getSectionTitle();
                } else {
                    sectionTitle = null;
                }
                if (sectionTitle != null) {
                    analyticsData3.addExtraParam(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SUB_SECTION, sectionTitle));
                }
                analyticsData = restaurantEntity.getAnalyticsData();
                if (analyticsData != null) {
                    extraData = analyticsData.getExtraData();
                } else {
                    extraData = null;
                }
                if (!u.K(extraData)) {
                    extraData = null;
                }
                if (extraData != null) {
                    coil3.svg.internal.a.g(data, extraData);
                }
                analyticsData2 = restaurantEntity.getAnalyticsData();
                if (analyticsData2 == null) {
                    return analyticsData2;
                }
                String strConcat3 = "click-restaurant".concat(str6);
                String str11 = data.mId;
                collectionMetadata = restaurantEntity.getCollectionMetadata();
                if (collectionMetadata != null) {
                    numValueOf = Integer.valueOf(collectionMetadata.getPosition());
                } else {
                    numValueOf = null;
                }
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                contextMetadata = restaurantEntity.getContextMetadata();
                if (contextMetadata != null) {
                    requestId3 = contextMetadata.getRequestId();
                } else {
                    requestId3 = null;
                }
                String widgetId5 = restaurantEntity.getWidgetId();
                in.swiggy.android.commons.utils.gson.d dVarA2 = in.swiggy.android.tejas.commons.utils.a.a();
                if (h0.T(data)) {
                    z = true;
                } else {
                    z = true;
                }
                String strL2 = x0.l("PH", String.valueOf(z), dVarA2);
                FeaturedSection featuredSection3 = restaurantEntity.getData().featuredSectionInfo;
                if (featuredSection3 != null) {
                }
                aVar4.getClass();
                mapL = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.l(requestId3, widgetId5, strL2, requestId2, data);
                contextMetadata2 = restaurantEntity.getContextMetadata();
                if (contextMetadata2 != null) {
                    mapL.putAll(metaData);
                }
                return new AnalyticsData(this.f58279a, str11, strN, str, strConcat3, numValueOf, null, mapL, 64, null);
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
                RequestContextMetadata contextMetadata6 = bVar2.getContextMetadata();
                requestId2 = contextMetadata6 != null ? contextMetadata6.getRequestId() : null;
                String widgetId6 = bVar2.getWidgetId();
                aVar5.getClass();
                HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId6);
                String str12 = this.f58279a;
                str12.getClass();
                return new AnalyticsData(str12, null, w.m(str4, "~", str3), "impression-image-card-item", "click-image-card-item", null, null, mapC, 98, null);
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.stackedwidget.e) {
                return cVar.a(i2, listingCardEntity);
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.fliptext.model.a) {
                Integer numValueOf2 = Integer.valueOf(i2);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                in.swiggy.android.tejas.feature.listing.fliptext.model.a aVar7 = (in.swiggy.android.tejas.feature.listing.fliptext.model.a) listingCardEntity;
                RequestContextMetadata contextMetadata7 = aVar7.getContextMetadata();
                requestId2 = contextMetadata7 != null ? contextMetadata7.getRequestId() : null;
                String widgetId7 = aVar7.getWidgetId();
                aVar6.getClass();
                return new AnalyticsData(this.f58279a, null, null, "impression-flip-text-comm", "click-flip-text-comm", numValueOf2, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId7), 70, null);
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.timernudge.model.b) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                in.swiggy.android.tejas.feature.listing.timernudge.model.b bVar3 = (in.swiggy.android.tejas.feature.listing.timernudge.model.b) listingCardEntity;
                RequestContextMetadata contextMetadata8 = bVar3.getContextMetadata();
                requestId2 = contextMetadata8 != null ? contextMetadata8.getRequestId() : null;
                String widgetId8 = bVar3.getWidgetId();
                aVar8.getClass();
                return new AnalyticsData(this.f58279a, null, null, "impression-header-banner", "click-header-banner", Integer.valueOf(i2), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId8), 70, null);
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.fyibanner.model.b) {
                return new AnalyticsData(this.f58279a, null, null, "offer_bundle_fyi_banner", null, Integer.valueOf(i2), null, null, 214, null);
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.u) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar9 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                in.swiggy.android.tejas.feature.restaurant.model.u uVar = (in.swiggy.android.tejas.feature.restaurant.model.u) listingCardEntity;
                RequestContextMetadata contextMetadata9 = uVar.getContextMetadata();
                requestId2 = contextMetadata9 != null ? contextMetadata9.getRequestId() : null;
                String widgetId9 = uVar.getWidgetId();
                aVar9.getClass();
                return new AnalyticsData(this.f58279a, null, null, "impression-pp-potentialsavings", "click-pp-potentialsavings", null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId9), 102, null);
            }
            if (listingCardEntity instanceof q) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar10 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                q qVar = (q) listingCardEntity;
                RequestContextMetadata contextMetadata10 = qVar.getContextMetadata();
                requestId2 = contextMetadata10 != null ? contextMetadata10.getRequestId() : null;
                String widgetId10 = qVar.getWidgetId();
                aVar10.getClass();
                return new AnalyticsData(this.f58279a, null, null, "impression-savings-banner", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId10), 118, null);
            }
            if (listingCardEntity instanceof m) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar11 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                m mVar = (m) listingCardEntity;
                RequestContextMetadata contextMetadata11 = mVar.getContextMetadata();
                requestId2 = contextMetadata11 != null ? contextMetadata11.getRequestId() : null;
                String widgetId11 = mVar.getWidgetId();
                aVar11.getClass();
                return new AnalyticsData(this.f58279a, null, null, "impression-membership-banner", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId11), 118, null);
            }
            if (listingCardEntity instanceof j) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar12 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                j jVar = (j) listingCardEntity;
                RequestContextMetadata contextMetadata12 = jVar.getContextMetadata();
                requestId2 = contextMetadata12 != null ? contextMetadata12.getRequestId() : null;
                String widgetId12 = jVar.getWidgetId();
                aVar12.getClass();
                return new AnalyticsData(this.f58279a, null, null, "impression-benefit-tracker-banner", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, widgetId12), 118, null);
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.rdg.model.a) {
                return new AnalyticsData(this.f58279a, null, null, null, null, null, null, null, 254, null);
            }
            AnalyticsData analyticsData5 = listingCardEntity.getAnalyticsData();
            if (analyticsData5 != null) {
                RequestContextMetadata contextMetadata13 = listingCardEntity.getContextMetadata();
                if (contextMetadata13 == null || (requestId = contextMetadata13.getRequestId()) == null) {
                    requestId = "null";
                }
                return analyticsData5.copyWithExtraParams(requestId, "null");
            }
        }
        return null;
    }
}
