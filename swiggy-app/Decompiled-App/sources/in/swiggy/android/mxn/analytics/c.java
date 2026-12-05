package in.swiggy.android.mxn.analytics;

import androidx.camera.camera2.internal.l;
import androidx.camera.core.impl.utils.executor.i;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDiscoveryCartSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class c implements in.swiggy.android.listingkit.interfaces.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58278a;
    public ArrayList b;

    public c(String str) {
        str.getClass();
        this.f58278a = str;
    }

    public static HashMap d(String str, String str2, GridWidgetItem gridWidgetItem, String str3) {
        if (!(gridWidgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) || ((in.swiggy.android.tejas.feature.home.grid.model.favourite.b) gridWidgetItem).getWidgetType() != WidgetType.WIDGET_TYPE_NEW_RX_DISCOVERY) {
            if (StringsKt.T(str)) {
                str = "null";
            }
            Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str);
            if (str2 == null || StringsKt.T(str2)) {
                str2 = "null";
            }
            return p0.e(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str2));
        }
        if (StringsKt.T(str)) {
            str = "null";
        }
        Pair pair2 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str);
        if (str2 == null || StringsKt.T(str2)) {
            str2 = "null";
        }
        Pair pair3 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str2);
        if (str3 == null || StringsKt.T(str3)) {
            str3 = "null";
        }
        return p0.e(pair2, pair3, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CUISINE_COLLECTION, str3));
    }

    public static String e(WidgetType widgetType) {
        int i2 = widgetType == null ? -1 : b.f58277a[widgetType.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return "impression-byo-restaurant-widget";
        }
        if (i2 != 3) {
            return i2 != 4 ? "impression-favorite-restaurant" : "impression-delivering-now-widget";
        }
        return "impression-similar-restaurant-widget";
    }

    public static String f(a aVar) {
        WidgetType widgetType = aVar.f58274a;
        String str = aVar.b;
        String strM = aVar.f58275c;
        String strM2 = aVar.f58276d;
        int i2 = b.f58277a[widgetType.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3) {
                return com.airbnb.lottie.compose.a.n(str, "~", strM2, "~", strM);
            }
            if (i2 != 5) {
                return null;
            }
            return w.m(strM2, "~", strM);
        }
        if (str == null || str.length() == 0) {
            str = "";
        }
        if (strM2.length() <= 0) {
            strM2 = str;
        } else if (str.length() != 0) {
            strM2 = w.m(str, "~", strM2);
        }
        if (strM.length() <= 0) {
            strM = strM2;
        } else if (strM2.length() != 0) {
            strM = w.m(strM2, "~", strM);
        }
        return strM.length() == 0 ? "-" : strM;
    }

    public final AnalyticsData b(CardGrid cardGrid, GridEntity gridEntity) {
        String requestId;
        String requestId2;
        String requestId3;
        String requestId4;
        String requestId5;
        String requestId6;
        Map<String, String> metaData;
        String requestId7;
        Boolean boolValueOf;
        ListingMenuItem menuItem;
        Restaurant restaurant;
        String requestId8;
        String requestId9;
        GridWidgetItem widgetItem = cardGrid.getWidgetItem();
        Boolean boolValueOf2 = null;
        Boolean boolValueOf3 = null;
        String str = "null";
        if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) {
            in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem;
            String strF = f(new a(bVar.getWidgetType(), null, bVar.getTheme(), bVar.getCollectionId()));
            if (strF == null) {
                String theme = bVar.getTheme();
                String collectionId = bVar.getCollectionId();
                if (theme != null) {
                    boolValueOf2 = Boolean.valueOf(theme.length() > 0);
                }
                strF = l.o(collectionId, Intrinsics.e(boolValueOf2, Boolean.TRUE) ? w.k("~", theme) : "");
            }
            String str2 = strF;
            String id = cardGrid.getId();
            String strE = e(bVar.getWidgetType());
            RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
            if (contextMetadata != null && (requestId9 = contextMetadata.getRequestId()) != null) {
                str = requestId9;
            }
            String widgetId = gridEntity.getWidgetId();
            GridWidgetItem widgetItem2 = cardGrid.getWidgetItem();
            widgetItem2.getClass();
            GridWidgetItem widgetItem3 = cardGrid.getWidgetItem();
            widgetItem3.getClass();
            return new AnalyticsData(this.f58278a, str2, id, strE, "click-image-card-see-all", null, null, d(str, widgetId, (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem2, ((in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem3).a()), 96, null);
        }
        if (widgetItem instanceof GridDishFirstSection) {
            GridWidgetItem widgetItem4 = cardGrid.getWidgetItem();
            widgetItem4.getClass();
            GridDishFirstSection gridDishFirstSection = (GridDishFirstSection) widgetItem4;
            GridDishFirstSection gridDishFirstSection2 = (GridDishFirstSection) widgetItem;
            String theme2 = gridDishFirstSection2.getTheme();
            String collectionId2 = gridDishFirstSection2.getCollectionId();
            if (theme2 != null) {
                boolValueOf = Boolean.valueOf(theme2.length() > 0);
            } else {
                boolValueOf = null;
            }
            String strO = l.o(collectionId2, Intrinsics.e(boolValueOf, Boolean.TRUE) ? w.k("~", theme2) : "");
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            LinkedHashMap linkedHashMapI = p0.i(new Pair("wid", cardGrid.getId()), new Pair("is_capping_enabled", String.valueOf(cardGrid.isFrequencyCappingEnabled())));
            aVar.getClass();
            String strA = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI);
            RequestContextMetadata contextMetadata2 = gridEntity.getContextMetadata();
            if (contextMetadata2 != null && (requestId8 = contextMetadata2.getRequestId()) != null) {
                str = requestId8;
            }
            HashMap mapD = d(str, gridEntity.getWidgetId(), cardGrid.getWidgetItem(), gridDishFirstSection2.getCollectionId());
            if (gridDishFirstSection2.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE) {
                mapD.put("item_card_type", "large");
            } else if (gridDishFirstSection2.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST || gridDishFirstSection2.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING || gridDishFirstSection2.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2 || gridDishFirstSection2.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD || gridDishFirstSection2.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2) {
                mapD.put("item_card_type", "small");
            }
            GridWidgetItem widgetItem5 = cardGrid.getWidgetItem();
            widgetItem5.getClass();
            GridDishFirstSection gridDishFirstSection3 = (GridDishFirstSection) widgetItem5;
            String menuCategoryIdentifier = gridDishFirstSection3.getMenuCategoryIdentifier();
            if (menuCategoryIdentifier == null) {
                menuCategoryIdentifier = "";
            }
            mapD.put("section", menuCategoryIdentifier);
            in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) CollectionsKt.firstOrNull(gridDishFirstSection3.getItems());
            String str3 = (aVar2 == null || (menuItem = aVar2.getMenuItem()) == null || (restaurant = menuItem.getRestaurant()) == null) ? null : restaurant.mId;
            mapD.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str3 != null ? str3 : "");
            AnalyticsData analyticsData = new AnalyticsData(this.f58278a, strO, strA, "impression-favorite-dish", "click-favorite-dish-see-all", null, null, mapD, 96, null);
            if (gridDishFirstSection.getShouldSendWidgetImpression()) {
                return analyticsData;
            }
            return null;
        }
        if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.restaurants.a) {
            in.swiggy.android.tejas.feature.home.grid.model.restaurants.a aVar3 = (in.swiggy.android.tejas.feature.home.grid.model.restaurants.a) widgetItem;
            String theme3 = aVar3.getTheme();
            String collectionId3 = aVar3.getCollectionId();
            if (theme3 != null) {
                boolValueOf3 = Boolean.valueOf(theme3.length() > 0);
            }
            String strO2 = l.o(collectionId3, Intrinsics.e(boolValueOf3, Boolean.TRUE) ? w.k("~", theme3) : "");
            String id2 = cardGrid.getId();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata3 = gridEntity.getContextMetadata();
            if (contextMetadata3 != null && (requestId7 = contextMetadata3.getRequestId()) != null) {
                str = requestId7;
            }
            String widgetId2 = gridEntity.getWidgetId();
            aVar4.getClass();
            return new AnalyticsData(this.f58278a, strO2, id2, "impression-collection-carousel", "click-collection-restaurant-item-see-all", null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, widgetId2), 96, null);
        }
        if (widgetItem instanceof GridMealsSection) {
            in.swiggy.android.commons.utils.gson.c cVarR = m.r();
            RequestContextMetadata contextMetadata4 = gridEntity.getContextMetadata();
            String str4 = (contextMetadata4 == null || (metaData = contextMetadata4.getMetaData()) == null) ? null : metaData.get("collection_id");
            GridMealsSection gridMealsSection = (GridMealsSection) widgetItem;
            String strC = cVarR.c(p0.g(new Pair("collection_id", str4 != null ? str4 : ""), new Pair("category_name", gridMealsSection.getCollectionId())));
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata5 = gridEntity.getContextMetadata();
            if (contextMetadata5 == null || (requestId6 = contextMetadata5.getRequestId()) == null) {
                requestId6 = "null";
            }
            String widgetId3 = gridEntity.getWidgetId();
            AnalyticsData analytics = cardGrid.getAnalytics();
            Map<String, String> extraData = analytics != null ? analytics.getExtraData() : null;
            aVar5.getClass();
            LinkedHashMap linkedHashMapE = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(requestId6, widgetId3, extraData);
            linkedHashMapE.putIfAbsent("filter_state", "0");
            linkedHashMapE.putIfAbsent("filter_applied", "null");
            String strP = i.p(gridMealsSection.getType());
            if (strP != null) {
                linkedHashMapE.put("meal_card_type", strP);
            }
            return new AnalyticsData(this.f58278a, "", strC, "impression-meal-widget", null, null, null, linkedHashMapE, 112, null);
        }
        if (widgetItem instanceof GridSimilarRestaurantSection) {
            GridSimilarRestaurantSection gridSimilarRestaurantSection = (GridSimilarRestaurantSection) widgetItem;
            String strE2 = e(gridSimilarRestaurantSection.getWidgetType());
            String strF2 = f(new a(gridSimilarRestaurantSection.getWidgetType(), gridSimilarRestaurantSection.getAnchorRestId(), gridSimilarRestaurantSection.getTheme(), gridSimilarRestaurantSection.getCollectionId()));
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata6 = gridEntity.getContextMetadata();
            if (contextMetadata6 != null && (requestId5 = contextMetadata6.getRequestId()) != null) {
                str = requestId5;
            }
            String widgetId4 = gridEntity.getWidgetId();
            aVar6.getClass();
            return new AnalyticsData(this.f58278a, strF2, null, strE2, null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, widgetId4), 116, null);
        }
        if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) {
            String id3 = cardGrid.getId();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata7 = gridEntity.getContextMetadata();
            if (contextMetadata7 != null && (requestId4 = contextMetadata7.getRequestId()) != null) {
                str = requestId4;
            }
            String widgetId5 = gridEntity.getWidgetId();
            aVar7.getClass();
            return new AnalyticsData(this.f58278a, id3, "-", "impression-image-card", "click-image-card-see-all", null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, widgetId5), 96, null);
        }
        if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.c) {
            String id4 = cardGrid.getId();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata8 = gridEntity.getContextMetadata();
            if (contextMetadata8 != null && (requestId3 = contextMetadata8.getRequestId()) != null) {
                str = requestId3;
            }
            String widgetId6 = gridEntity.getWidgetId();
            aVar8.getClass();
            return new AnalyticsData(this.f58278a, id4, "-", "impression-nba-widget", "click-nba-widget", null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, widgetId6), 96, null);
        }
        if (widgetItem instanceof GridDiscoveryCartSection) {
            GridDiscoveryCartSection gridDiscoveryCartSection = (GridDiscoveryCartSection) widgetItem;
            return new AnalyticsData(this.f58278a, f(new a(gridDiscoveryCartSection.getWidgetType(), gridDiscoveryCartSection.getAnchorRestId(), gridDiscoveryCartSection.getTheme(), gridDiscoveryCartSection.getCollectionId())), null, e(gridDiscoveryCartSection.getWidgetType()), null, null, null, new HashMap(), 116, null);
        }
        if (!(widgetItem instanceof in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.b)) {
            String id5 = cardGrid.getId();
            String strValueOf = String.valueOf(cardGrid.getLayout().getRows());
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar9 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata9 = gridEntity.getContextMetadata();
            if (contextMetadata9 != null && (requestId = contextMetadata9.getRequestId()) != null) {
                str = requestId;
            }
            String widgetId7 = gridEntity.getWidgetId();
            aVar9.getClass();
            return new AnalyticsData(this.f58278a, id5, strValueOf, "impression-image-card", "click-image-card-see-all", null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, widgetId7), 96, null);
        }
        String id6 = cardGrid.getId();
        in.swiggy.android.commons.utils.gson.c cVarR2 = m.r();
        GridWidgetItem widgetItem6 = cardGrid.getWidgetItem();
        widgetItem6.getClass();
        String strC2 = cVarR2.c(o0.b(new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, ((in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.b) widgetItem6).f59537c)));
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar10 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata10 = gridEntity.getContextMetadata();
        if (contextMetadata10 != null && (requestId2 = contextMetadata10.getRequestId()) != null) {
            str = requestId2;
        }
        String widgetId8 = gridEntity.getWidgetId();
        aVar10.getClass();
        return new AnalyticsData(this.f58278a, id6, strC2, "impression-image-card", null, null, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, widgetId8), 112, null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AnalyticsData a(int i2, ListingCardEntity listingCardEntity) {
        String requestId;
        AnalyticsData analytics;
        listingCardEntity.getClass();
        boolean z = listingCardEntity instanceof GridEntity;
        String str = this.f58278a;
        if (z) {
            if (Intrinsics.e(str, "DoDigitalMenu")) {
                return ((GridEntity) listingCardEntity).getData().getAnalytics();
            }
            GridEntity gridEntity = (GridEntity) listingCardEntity;
            CardGrid data = gridEntity.getData();
            AnalyticsData analyticsDataB = ((data.getWidgetItem() instanceof GridMealsSection) || (analytics = data.getAnalytics()) == null) ? b(data, gridEntity) : analytics;
            if (analyticsDataB != null) {
                analyticsDataB.setPosition(Integer.valueOf(i2));
            }
            if (analyticsDataB != null) {
                analyticsDataB.addExtraParam(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i2 + 1)));
            }
            if (analyticsDataB != null) {
                analyticsDataB.addExtraParam(new Pair("vposw", String.valueOf(i2 + 1)));
            }
            if (analyticsDataB != null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                ArrayList arrayList = this.b;
                aVar.getClass();
                analyticsDataB.addExtraParam(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)));
            }
            return analyticsDataB;
        }
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.stackedwidget.e)) {
            if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) || !Intrinsics.e(str, "store-menu-pre-search-instamart")) {
                return null;
            }
            in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity;
            AnalyticsData analyticsDataB2 = bVar.a().b();
            if (analyticsDataB2 != null) {
                analyticsDataB2.setPosition(Integer.valueOf(i2));
            } else {
                analyticsDataB2 = new AnalyticsData(this.f58278a, null, null, "impression-menu-widget", "click-cta", Integer.valueOf(i2), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, null, bVar.a().d(), 1), 70, null);
            }
            analyticsDataB2.addExtraParam(new Pair("vposw", String.valueOf(i2 + 1)));
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            ArrayList arrayList2 = this.b;
            aVar2.getClass();
            analyticsDataB2.addExtraParam(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList2)));
            return analyticsDataB2;
        }
        in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar = (in.swiggy.android.tejas.feature.home.model.stackedwidget.e) listingCardEntity;
        AnalyticsData analyticsDataA = eVar.a().a();
        if (analyticsDataA == null) {
            Integer numValueOf = Integer.valueOf(i2);
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = eVar.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "null";
            }
            String strI = eVar.a().i();
            aVar3.getClass();
            analyticsDataA = new AnalyticsData(this.f58278a, null, null, "impression-stacked-widgets", null, numValueOf, null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strI), 86, null);
        }
        int i3 = i2 + 1;
        analyticsDataA.addExtraParam(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i3)));
        analyticsDataA.addExtraParam(new Pair("vposw", String.valueOf(i3)));
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        ArrayList arrayList3 = this.b;
        aVar4.getClass();
        analyticsDataA.addExtraParam(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList3)));
        return analyticsDataA;
    }
}
