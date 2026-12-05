package in.swiggy.android.feature.landing.analytics;

import defpackage.w;
import in.swiggy.android.listingkit.interfaces.e;
import in.swiggy.android.repositories.listing.d;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49241a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f49243d;

    public a(String str, String str2, String str3, int i2) {
        this.f49241a = i2;
        switch (i2) {
            case 1:
                str.getClass();
                this.b = str;
                this.f49242c = str2;
                this.f49243d = str3;
                break;
            case 2:
                str2.getClass();
                this.b = str;
                this.f49242c = str2;
                this.f49243d = str3;
                break;
            default:
                str.getClass();
                this.b = str;
                this.f49242c = str2;
                this.f49243d = str3;
                break;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.e
    public final Object a(int i2, ListingCardEntity listingCardEntity) {
        Map<String, String> metaData;
        String screenName;
        String screenName2;
        Integer position;
        String screenName3;
        Map<String, String> metaData2;
        String screenName4;
        String screenName5;
        String requestId;
        Map<String, String> metaData3;
        int i3 = this.f49241a;
        linkedHashMap = null;
        LinkedHashMap linkedHashMap = null;
        String str = this.b;
        Object obj = this.f49243d;
        switch (i3) {
            case 0:
                listingCardEntity.getClass();
                if (listingCardEntity instanceof RestaurantEntity) {
                    RestaurantEntity restaurantEntity = (RestaurantEntity) listingCardEntity;
                    Restaurant data = restaurantEntity.getData();
                    CollectionMetadata collectionMetadata = restaurantEntity.getCollectionMetadata();
                    String theme = collectionMetadata != null ? collectionMetadata.getTheme() : null;
                    CollectionMetadata collectionMetadata2 = restaurantEntity.getCollectionMetadata();
                    String id = collectionMetadata2 != null ? collectionMetadata2.getId() : null;
                    String strD = (theme == null || StringsKt.T(theme)) ? "" : w.D("t=", theme, "~");
                    if (id != null && !StringsKt.T(id)) {
                        strD = w.m(strD, "collid=", id);
                    }
                    AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
                    Integer numValueOf = Integer.valueOf((analyticsData == null || (position = analyticsData.getPosition()) == null) ? i2 : position.intValue());
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    String widgetId = restaurantEntity.getWidgetId();
                    aVar.getClass();
                    HashMap mapB = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(listingCardEntity, widgetId);
                    String str2 = restaurantEntity.getData().campaignId;
                    FeaturedSection featuredSection = restaurantEntity.getData().featuredSectionInfo;
                    return in.swiggy.android.listingkit.providers.a.a(data, strD, this.b, "delivering_now", numValueOf, mapB, str2, featuredSection != null ? featuredSection.getSectionTitle() : null);
                }
                if (listingCardEntity instanceof RIGEntity) {
                    RIGEntity rIGEntity = (RIGEntity) listingCardEntity;
                    AnalyticsData analyticsData2 = rIGEntity.getAnalyticsData();
                    String str3 = (analyticsData2 == null || (screenName2 = analyticsData2.getScreenName()) == null) ? str : screenName2;
                    Restaurant restaurant = rIGEntity.getData().getRestaurant();
                    String str4 = (String) obj;
                    Integer numValueOf2 = Integer.valueOf(i2);
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    String widgetId2 = rIGEntity.getWidgetId();
                    aVar2.getClass();
                    HashMap mapB2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(listingCardEntity, widgetId2);
                    String str5 = rIGEntity.getData().getRestaurant().campaignId;
                    FeaturedSection featuredSection2 = rIGEntity.getData().getRestaurant().featuredSectionInfo;
                    return in.swiggy.android.listingkit.providers.a.a(restaurant, this.f49242c, str3, str4, numValueOf2, mapB2, str5, featuredSection2 != null ? featuredSection2.getSectionTitle() : null);
                }
                if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.rdg.model.a)) {
                    return null;
                }
                in.swiggy.android.tejas.feature.listing.rdg.model.a aVar3 = (in.swiggy.android.tejas.feature.listing.rdg.model.a) listingCardEntity;
                AnalyticsData analyticsData3 = aVar3.getAnalyticsData();
                String str6 = (analyticsData3 == null || (screenName = analyticsData3.getScreenName()) == null) ? str : screenName;
                Restaurant restaurant2 = aVar3.a().a().getRestaurant();
                String str7 = (String) obj;
                Integer numValueOf3 = Integer.valueOf(i2);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = aVar3.getContextMetadata();
                String requestId2 = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId3 = aVar3.getWidgetId();
                AnalyticsData analyticsData4 = aVar3.getAnalyticsData();
                Map<String, String> extraData = analyticsData4 != null ? analyticsData4.getExtraData() : null;
                aVar4.getClass();
                LinkedHashMap linkedHashMapE = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(requestId2, widgetId3, extraData);
                RequestContextMetadata contextMetadata2 = aVar3.getContextMetadata();
                if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
                    linkedHashMapE.putAll(metaData);
                }
                String str8 = aVar3.a().a().getRestaurant().campaignId;
                FeaturedSection featuredSection3 = aVar3.a().a().getRestaurant().featuredSectionInfo;
                return in.swiggy.android.listingkit.providers.a.a(restaurant2, this.f49242c, str6, str7, numValueOf3, linkedHashMapE, str8, featuredSection3 != null ? featuredSection3.getSectionTitle() : null);
            case 1:
                listingCardEntity.getClass();
                if (!(listingCardEntity instanceof MenuItemV2Entity)) {
                    return null;
                }
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                AnalyticsData analyticsData5 = menuItemV2Entity.getAnalyticsData();
                String str9 = (analyticsData5 == null || (screenName3 = analyticsData5.getScreenName()) == null) ? str : screenName3;
                Restaurant restaurant3 = menuItemV2Entity.getData().getRestaurant();
                String str10 = (String) obj;
                Integer numValueOf4 = Integer.valueOf(i2);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String widgetId4 = menuItemV2Entity.getWidgetId();
                aVar5.getClass();
                HashMap mapB3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(listingCardEntity, widgetId4);
                String str11 = menuItemV2Entity.getData().getRestaurant().campaignId;
                FeaturedSection featuredSection4 = menuItemV2Entity.getData().getRestaurant().featuredSectionInfo;
                return in.swiggy.android.listingkit.providers.a.a(restaurant3, this.f49242c, str9, str10, numValueOf4, mapB3, str11, featuredSection4 != null ? featuredSection4.getSectionTitle() : null);
            case 2:
                return b(i2, listingCardEntity);
            default:
                d dVar = (d) obj;
                listingCardEntity.getClass();
                if (listingCardEntity instanceof RestaurantEntity) {
                    RestaurantEntity restaurantEntity2 = (RestaurantEntity) listingCardEntity;
                    Restaurant data2 = restaurantEntity2.getData();
                    ArrayList arrayList = dVar.f62807h;
                    arrayList.getClass();
                    String strF = in.swiggy.android.mxn.feature.filters.a.f(arrayList);
                    ArrayList arrayList2 = dVar.f62805f;
                    arrayList2.getClass();
                    boolean z = !in.swiggy.android.mxn.feature.filters.a.d(arrayList2).isEmpty();
                    String strA = data2.a();
                    AnalyticsData analyticsData6 = restaurantEntity2.getAnalyticsData();
                    Integer position2 = analyticsData6 != null ? analyticsData6.getPosition() : null;
                    String widgetId5 = restaurantEntity2.getWidgetId();
                    String str12 = restaurantEntity2.getData().campaignId;
                    FeaturedSection featuredSection5 = restaurantEntity2.getData().featuredSectionInfo;
                    String sectionTitle = featuredSection5 != null ? featuredSection5.getSectionTitle() : null;
                    RequestContextMetadata contextMetadata3 = restaurantEntity2.getContextMetadata();
                    if (contextMetadata3 == null || (requestId = contextMetadata3.getRequestId()) == null) {
                        requestId = "null";
                    }
                    String str13 = requestId;
                    RequestContextMetadata contextMetadata4 = restaurantEntity2.getContextMetadata();
                    if (contextMetadata4 != null && (metaData3 = contextMetadata4.getMetaData()) != null) {
                        linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, String> entry : metaData3.entrySet()) {
                            if (Intrinsics.e(entry.getKey(), "pathway_tab_name")) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    return new in.swiggy.android.analytics.attribution.b(this.b, "restaurant", data2.mId, (String) null, new in.swiggy.android.analytics.attribution.a(Boolean.valueOf(z), strF, position2, null, strA, this.f49242c, null, null, null, widgetId5, str13, str12, sectionTitle, linkedHashMap, 456), 40);
                }
                if (listingCardEntity instanceof RIGEntity) {
                    RIGEntity rIGEntity2 = (RIGEntity) listingCardEntity;
                    AnalyticsData analyticsData7 = rIGEntity2.getAnalyticsData();
                    String str14 = (analyticsData7 == null || (screenName5 = analyticsData7.getScreenName()) == null) ? str : screenName5;
                    Restaurant restaurant4 = rIGEntity2.getData().getRestaurant();
                    Integer numValueOf5 = Integer.valueOf(i2);
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    String widgetId6 = rIGEntity2.getWidgetId();
                    aVar6.getClass();
                    HashMap mapB4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(listingCardEntity, widgetId6);
                    String str15 = rIGEntity2.getData().getRestaurant().campaignId;
                    FeaturedSection featuredSection6 = rIGEntity2.getData().getRestaurant().featuredSectionInfo;
                    return in.swiggy.android.listingkit.providers.a.a(restaurant4, null, str14, "dish_view", numValueOf5, mapB4, str15, featuredSection6 != null ? featuredSection6.getSectionTitle() : null);
                }
                if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.rdg.model.a)) {
                    return null;
                }
                in.swiggy.android.tejas.feature.listing.rdg.model.a aVar7 = (in.swiggy.android.tejas.feature.listing.rdg.model.a) listingCardEntity;
                AnalyticsData analyticsData8 = aVar7.getAnalyticsData();
                String str16 = (analyticsData8 == null || (screenName4 = analyticsData8.getScreenName()) == null) ? str : screenName4;
                Restaurant restaurant5 = aVar7.a().a().getRestaurant();
                Integer numValueOf6 = Integer.valueOf(i2);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata5 = aVar7.getContextMetadata();
                String requestId3 = contextMetadata5 != null ? contextMetadata5.getRequestId() : null;
                String widgetId7 = aVar7.getWidgetId();
                AnalyticsData analyticsData9 = aVar7.getAnalyticsData();
                Map<String, String> extraData2 = analyticsData9 != null ? analyticsData9.getExtraData() : null;
                aVar8.getClass();
                LinkedHashMap linkedHashMapE2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(requestId3, widgetId7, extraData2);
                RequestContextMetadata contextMetadata6 = aVar7.getContextMetadata();
                if (contextMetadata6 != null && (metaData2 = contextMetadata6.getMetaData()) != null) {
                    linkedHashMapE2.putAll(metaData2);
                }
                String str17 = aVar7.a().a().getRestaurant().campaignId;
                FeaturedSection featuredSection7 = aVar7.a().a().getRestaurant().featuredSectionInfo;
                return in.swiggy.android.listingkit.providers.a.a(restaurant5, null, str16, "dish_view", numValueOf6, linkedHashMapE2, str17, featuredSection7 != null ? featuredSection7.getSectionTitle() : null);
        }
    }

    public in.swiggy.android.analytics.attribution.b b(int i2, ListingCardEntity listingCardEntity) {
        Map<String, String> metaData;
        String screenName;
        String screenName2;
        String str = (String) this.f49243d;
        listingCardEntity.getClass();
        boolean z = listingCardEntity instanceof RestaurantEntity;
        String str2 = this.b;
        if (z) {
            RestaurantEntity restaurantEntity = (RestaurantEntity) listingCardEntity;
            Restaurant data = restaurantEntity.getData();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            String widgetId = restaurantEntity.getWidgetId();
            aVar.getClass();
            HashMap mapB = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(listingCardEntity, widgetId);
            String str3 = restaurantEntity.getData().campaignId;
            FeaturedSection featuredSection = restaurantEntity.getData().featuredSectionInfo;
            return in.swiggy.android.listingkit.providers.a.b(data, this.f49242c, str2, "restaurant_view", null, mapB, str3, featuredSection != null ? featuredSection.getSectionTitle() : null, 16);
        }
        if (listingCardEntity instanceof RIGEntity) {
            RIGEntity rIGEntity = (RIGEntity) listingCardEntity;
            AnalyticsData analyticsData = rIGEntity.getAnalyticsData();
            String str4 = (analyticsData == null || (screenName2 = analyticsData.getScreenName()) == null) ? str2 : screenName2;
            Restaurant restaurant = rIGEntity.getData().getRestaurant();
            Integer numValueOf = Integer.valueOf(i2);
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            String widgetId2 = rIGEntity.getWidgetId();
            aVar2.getClass();
            HashMap mapB2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(listingCardEntity, widgetId2);
            String str5 = rIGEntity.getData().getRestaurant().campaignId;
            FeaturedSection featuredSection2 = rIGEntity.getData().getRestaurant().featuredSectionInfo;
            return in.swiggy.android.listingkit.providers.a.a(restaurant, this.f49242c, str4, str, numValueOf, mapB2, str5, featuredSection2 != null ? featuredSection2.getSectionTitle() : null);
        }
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.rdg.model.a)) {
            return null;
        }
        in.swiggy.android.tejas.feature.listing.rdg.model.a aVar3 = (in.swiggy.android.tejas.feature.listing.rdg.model.a) listingCardEntity;
        AnalyticsData analyticsData2 = aVar3.getAnalyticsData();
        String str6 = (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) ? str2 : screenName;
        Restaurant restaurant2 = aVar3.a().a().getRestaurant();
        Integer numValueOf2 = Integer.valueOf(i2);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = aVar3.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String widgetId3 = aVar3.getWidgetId();
        AnalyticsData analyticsData3 = aVar3.getAnalyticsData();
        Map<String, String> extraData = analyticsData3 != null ? analyticsData3.getExtraData() : null;
        aVar4.getClass();
        LinkedHashMap linkedHashMapE = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(requestId, widgetId3, extraData);
        RequestContextMetadata contextMetadata2 = aVar3.getContextMetadata();
        if (contextMetadata2 != null && (metaData = contextMetadata2.getMetaData()) != null) {
            linkedHashMapE.putAll(metaData);
        }
        String str7 = aVar3.a().a().getRestaurant().campaignId;
        FeaturedSection featuredSection3 = aVar3.a().a().getRestaurant().featuredSectionInfo;
        return in.swiggy.android.listingkit.providers.a.a(restaurant2, this.f49242c, str6, str, numValueOf2, linkedHashMapE, str7, featuredSection3 != null ? featuredSection3.getSectionTitle() : null);
    }

    public a(String str, d dVar, String str2) {
        this.f49241a = 3;
        str.getClass();
        dVar.getClass();
        this.b = str;
        this.f49243d = dVar;
        this.f49242c = str2;
    }
}
