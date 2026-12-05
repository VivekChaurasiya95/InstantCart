package in.swiggy.android.menupage.factories.providers;

import com.newrelic.agent.android.analytics.AnalyticsEvent;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.nestedCategory.model.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56283a;

    public a(String str) {
        str.getClass();
        this.f56283a = str;
    }

    public static String a(String str, String str2, ListingMenuItem listingMenuItem) {
        String strB0;
        Restaurant restaurant;
        String str3 = null;
        Pair pair = new Pair("Tab", null);
        Pair pair2 = new Pair("section", str);
        Pair pair3 = new Pair("Subcollection", str2);
        MenuItem menuItem = listingMenuItem != null ? listingMenuItem.getMenuItem() : null;
        if (menuItem != null) {
            ArrayList arrayList = new ArrayList();
            List<ItemLevelOfferTags> list = menuItem.itemLevelOfferTag;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String id = ((ItemLevelOfferTags) it.next()).getId();
                    if (id != null) {
                        arrayList.add(id);
                    }
                }
            }
            List<MenuSpecialItemCategoryTags> list2 = menuItem.specialCategoryTags;
            if (list2 != null) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    String id2 = ((MenuSpecialItemCategoryTags) it2.next()).getId();
                    if (id2 != null) {
                        arrayList.add(id2);
                    }
                }
            }
            strB0 = CollectionsKt.b0(arrayList, null, null, null, new r1(20), 31);
        } else {
            strB0 = null;
        }
        Pair pair4 = new Pair("Badge_id", strB0);
        if (listingMenuItem != null && (restaurant = listingMenuItem.getRestaurant()) != null) {
            str3 = restaurant.mId;
        }
        String strC = m.t().c(p0.g(pair, pair2, pair3, pair4, new Pair("Restaurant_id", str3)));
        strC.getClass();
        return strC;
    }

    public final ListingCardEntity b(ListingCardEntity listingCardEntity, String str, String str2, int i2) {
        String screenName;
        String screenName2;
        String strA;
        String strA2;
        String screenName3;
        listingCardEntity.getClass();
        boolean z = listingCardEntity instanceof MenuItemV2Entity;
        String str3 = this.f56283a;
        if (z) {
            MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
            AnalyticsData analyticsData = menuItemV2Entity.getAnalyticsData();
            String str4 = (analyticsData == null || (screenName3 = analyticsData.getScreenName()) == null) ? str3 : screenName3;
            AnalyticsData analyticsData2 = menuItemV2Entity.getAnalyticsData();
            String value = analyticsData2 != null ? analyticsData2.getValue() : null;
            AnalyticsData analyticsData3 = menuItemV2Entity.getAnalyticsData();
            if (analyticsData3 == null || (strA2 = analyticsData3.getContext()) == null) {
                strA2 = a(str, str2, menuItemV2Entity.getData());
            }
            String str5 = strA2;
            int i3 = i2 + 1;
            AnalyticsData analyticsData4 = menuItemV2Entity.getAnalyticsData();
            String clickObjectName = analyticsData4 != null ? analyticsData4.getClickObjectName() : null;
            AnalyticsData analyticsData5 = menuItemV2Entity.getAnalyticsData();
            menuItemV2Entity.setAnalyticsData(new AnalyticsData(str4, value, str5, analyticsData5 != null ? analyticsData5.getImpressionObjectName() : null, clickObjectName, Integer.valueOf(i3), null, null, 192, null));
            return listingCardEntity;
        }
        if (listingCardEntity instanceof e) {
            e eVar = (e) listingCardEntity;
            AnalyticsData analyticsData6 = eVar.getAnalyticsData();
            if (analyticsData6 == null || (screenName2 = analyticsData6.getScreenName()) == null) {
                screenName2 = str3;
            }
            AnalyticsData analyticsData7 = eVar.getAnalyticsData();
            if (analyticsData7 == null || (strA = analyticsData7.getContext()) == null) {
                strA = a(str, str2, null);
            }
            eVar.setAnalyticsData(new AnalyticsData(screenName2, null, strA, null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT, null));
            return listingCardEntity;
        }
        if (!(listingCardEntity instanceof GridEntity)) {
            return null;
        }
        GridEntity gridEntity = (GridEntity) listingCardEntity;
        AnalyticsData analyticsData8 = gridEntity.getAnalyticsData();
        String str6 = (analyticsData8 == null || (screenName = analyticsData8.getScreenName()) == null) ? str3 : screenName;
        AnalyticsData analyticsData9 = gridEntity.getAnalyticsData();
        String context = analyticsData9 != null ? analyticsData9.getContext() : null;
        int i4 = i2 + 1;
        AnalyticsData analyticsData10 = gridEntity.getAnalyticsData();
        String clickObjectName2 = analyticsData10 != null ? analyticsData10.getClickObjectName() : null;
        AnalyticsData analyticsData11 = gridEntity.getAnalyticsData();
        gridEntity.setAnalyticsData(new AnalyticsData(str6, null, context, analyticsData11 != null ? analyticsData11.getImpressionObjectName() : null, clickObjectName2, Integer.valueOf(i4), null, null, 194, null));
        return listingCardEntity;
    }
}
