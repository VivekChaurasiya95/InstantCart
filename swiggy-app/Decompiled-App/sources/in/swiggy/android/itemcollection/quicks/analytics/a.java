package in.swiggy.android.itemcollection.quicks.analytics;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.analytics.attribution.b;
import in.swiggy.android.analytics.gtm.c;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.instamart_widgets.pdp.infocard.d;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.MenuItemsWithSectionTitle;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantFooterInfoDto;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55332a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f55333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f55334d;

    public a(String str, dagger.a aVar, String str2) {
        str.getClass();
        aVar.getClass();
        str2.getClass();
        this.f55332a = str;
        this.b = aVar;
        this.f55333c = str2;
        this.f55334d = LazyKt.lazy(new d(this, 10));
    }

    public final in.swiggy.android.analytics.interfaces.a a() {
        return (in.swiggy.android.analytics.interfaces.a) this.f55334d.getF87262a();
    }

    public final void b(Restaurant restaurant, int i2, String str, String str2) {
        restaurant.getClass();
        a().k(new b(this.f55332a, "restaurant", restaurant.mId, "quicks", new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf(i2 + 1), null, restaurant.isPromoted ? "ad" : "organic", "quicks", null, null, null, str == null ? "" : str, str2 == null ? "" : str2, null, null, null, 14595), (String) null));
    }

    public final void c(int i2, int i3, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str5.getClass();
        c cVarV = a().v(i3 + 1, this.f55332a, "click-item-info", w.m(str, "~", str2), p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str3), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str4), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, this.f55333c), new Pair("restaurant_position", String.valueOf(i2 + 1)), new Pair("query", str5)));
        if (cVarV != null) {
            a().d(cVarV);
        }
    }

    public final void d(int i2, int i3, int i4, MenuItem menuItem, Restaurant restaurant, String str, String str2, String str3) {
        menuItem.getClass();
        restaurant.getClass();
        str3.getClass();
        c cVarI = a().i(this.f55332a, "click-item-decrement", w.m(restaurant.mId, "~", menuItem.mId), String.valueOf(i3 + 1), "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, String.valueOf(str2)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, String.valueOf(str)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, this.f55333c), new Pair("quantity", String.valueOf(i2 - 1)), new Pair("restaurant_position", String.valueOf(i4 + 1)), new Pair("query", str3)));
        if (cVarI != null) {
            a().d(cVarI);
        }
    }

    public final void e(int i2, int i3, int i4, MenuItem menuItem, Restaurant restaurant, String str, String str2, String str3) {
        menuItem.getClass();
        restaurant.getClass();
        str3.getClass();
        in.swiggy.android.analytics.interfaces.a aVarA = a();
        String str4 = restaurant.isPromoted ? "click-item-increment-ad" : "click-item-increment";
        String strM = w.m(restaurant.mId, "~", menuItem.mId);
        String strValueOf = String.valueOf(i4 + 1);
        c cVarI = aVarA.i(this.f55332a, str4, strM, strValueOf, restaurant.isPromoted ? JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("adTrackingId", restaurant.adTrackingID))) : "-", p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, String.valueOf(str2)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, String.valueOf(str)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, this.f55333c), new Pair("quantity", String.valueOf(i3 + 1)), new Pair("restaurant_position", String.valueOf(i2 + 1)), new Pair("query", str3)));
        if (cVarI != null) {
            a().d(cVarI);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d3  */
    public final void f(int i2, ItemCollectionModel itemCollectionModel, String str, String str2, String str3, String str4, boolean z) {
        String string;
        List<MenuItem> menuItems;
        str2.getClass();
        itemCollectionModel.getClass();
        str4.getClass();
        Restaurant restaurant = itemCollectionModel.getRestaurant();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        coil3.svg.internal.a.g(restaurant, linkedHashMap);
        Pair pair = new Pair("serviceable", String.valueOf(restaurant.q()));
        Pair pair2 = new Pair("Favorite", String.valueOf(z));
        Pair pair3 = new Pair("comms", String.valueOf(str));
        Pair pair4 = new Pair("social_proofing_comms", str2);
        Pair pair5 = new Pair("sla", String.valueOf(restaurant.o()));
        Pair pair6 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, String.valueOf(itemCollectionModel.getWidgetId()));
        Pair pair7 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, String.valueOf(str3));
        List<MenuItem> menuItems2 = itemCollectionModel.getMenuItems();
        ArrayList arrayList = new ArrayList(b0.q(menuItems2, 10));
        Iterator<T> it = menuItems2.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItem) it.next()).mId);
        }
        Pair pair8 = new Pair("available_item_id", arrayList.toString());
        MenuItemsWithSectionTitle menuItemsWithSectionTitle = itemCollectionModel.getMenuItemsWithSectionTitle();
        if (menuItemsWithSectionTitle == null || (menuItems = menuItemsWithSectionTitle.getMenuItems()) == null) {
            EmptyList.f87280a.getClass();
            string = APIConstants.AUTHENTICATION_INFO_VALUE;
        } else {
            List<MenuItem> list = menuItems;
            ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((MenuItem) it2.next()).mId);
            }
            string = arrayList2.toString();
            if (string == null) {
                EmptyList.f87280a.getClass();
                string = APIConstants.AUTHENTICATION_INFO_VALUE;
            }
        }
        linkedHashMap.putAll(p0.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("unavailable_item_id", string), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, this.f55333c), new Pair("category", x0.l("PH", String.valueOf(h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a())), new Pair("query", str4)));
        RestaurantFooterInfoDto restaurantFooterInfoDto = restaurant.restaurantFooterInfoDto;
        String footerText = restaurantFooterInfoDto != null ? restaurantFooterInfoDto.getFooterText() : null;
        if (footerText != null && footerText.length() != 0) {
            RestaurantFooterInfoDto restaurantFooterInfoDto2 = restaurant.restaurantFooterInfoDto;
            String footerText2 = restaurantFooterInfoDto2 != null ? restaurantFooterInfoDto2.getFooterText() : null;
            if (footerText2 == null) {
                footerText2 = "";
            }
            linkedHashMap.put("personalized_badge", footerText2);
        }
        c cVarI = a().i(this.f55332a, restaurant.isPromoted ? "impression-delivering-now-ad" : "impression-delivering-now", restaurant.mId, String.valueOf(i2 + 1), restaurant.isPromoted ? JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("adTrackingId", restaurant.adTrackingID))) : "-", linkedHashMap);
        if (cVarI != null) {
            a().a(cVarI);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d3  */
    public final void g(int i2, ItemCollectionModel itemCollectionModel, String str, String str2, String str3, String str4, boolean z) {
        String string;
        List<MenuItem> menuItems;
        str2.getClass();
        itemCollectionModel.getClass();
        str4.getClass();
        Restaurant restaurant = itemCollectionModel.getRestaurant();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        coil3.svg.internal.a.g(restaurant, linkedHashMap);
        Pair pair = new Pair("serviceable", String.valueOf(restaurant.q()));
        Pair pair2 = new Pair("Favorite", String.valueOf(z));
        Pair pair3 = new Pair("comms", String.valueOf(str));
        Pair pair4 = new Pair("social_proofing_comms", str2);
        Pair pair5 = new Pair("sla", String.valueOf(restaurant.o()));
        Pair pair6 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, String.valueOf(itemCollectionModel.getWidgetId()));
        Pair pair7 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, String.valueOf(str3));
        List<MenuItem> menuItems2 = itemCollectionModel.getMenuItems();
        ArrayList arrayList = new ArrayList(b0.q(menuItems2, 10));
        Iterator<T> it = menuItems2.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItem) it.next()).mId);
        }
        Pair pair8 = new Pair("available_item_id", arrayList.toString());
        MenuItemsWithSectionTitle menuItemsWithSectionTitle = itemCollectionModel.getMenuItemsWithSectionTitle();
        if (menuItemsWithSectionTitle == null || (menuItems = menuItemsWithSectionTitle.getMenuItems()) == null) {
            EmptyList.f87280a.getClass();
            string = APIConstants.AUTHENTICATION_INFO_VALUE;
        } else {
            List<MenuItem> list = menuItems;
            ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((MenuItem) it2.next()).mId);
            }
            string = arrayList2.toString();
            if (string == null) {
                EmptyList.f87280a.getClass();
                string = APIConstants.AUTHENTICATION_INFO_VALUE;
            }
        }
        linkedHashMap.putAll(p0.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("unavailable_item_id", string), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, this.f55333c), new Pair("category", x0.l("PH", String.valueOf(h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a())), new Pair("query", str4)));
        c cVarI = a().i(this.f55332a, restaurant.isPromoted ? "click-delivering-now-ad" : "click-delivering-now", restaurant.mId, String.valueOf(i2 + 1), restaurant.isPromoted ? JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("adTrackingId", restaurant.adTrackingID))) : "-", linkedHashMap);
        if (cVarI != null) {
            a().d(cVarI);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0092  */
    public final void h(int i2, Restaurant restaurant, ItemCollectionModel itemCollectionModel, String str, String str2) {
        String string;
        List<MenuItem> menuItems;
        restaurant.getClass();
        itemCollectionModel.getClass();
        str2.getClass();
        in.swiggy.android.analytics.interfaces.a aVarA = a();
        String str3 = restaurant.mId;
        String strValueOf = String.valueOf(i2);
        Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, String.valueOf(itemCollectionModel.getWidgetId()));
        Pair pair2 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, String.valueOf(str));
        List<MenuItem> menuItems2 = itemCollectionModel.getMenuItems();
        ArrayList arrayList = new ArrayList(b0.q(menuItems2, 10));
        Iterator<T> it = menuItems2.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItem) it.next()).mId);
        }
        Pair pair3 = new Pair("available_item_id", arrayList.toString());
        MenuItemsWithSectionTitle menuItemsWithSectionTitle = itemCollectionModel.getMenuItemsWithSectionTitle();
        if (menuItemsWithSectionTitle == null || (menuItems = menuItemsWithSectionTitle.getMenuItems()) == null) {
            EmptyList.f87280a.getClass();
            string = APIConstants.AUTHENTICATION_INFO_VALUE;
        } else {
            List<MenuItem> list = menuItems;
            ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((MenuItem) it2.next()).mId);
            }
            string = arrayList2.toString();
            if (string == null) {
                EmptyList.f87280a.getClass();
                string = APIConstants.AUTHENTICATION_INFO_VALUE;
            }
        }
        c cVarI = aVarA.i(this.f55332a, "click-n-more", str3, strValueOf, "-", p0.g(pair, pair2, pair3, new Pair("unavailable_item_id", string), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.CURRENT_PAGE_TAB, this.f55333c), new Pair("query", str2)));
        if (cVarI != null) {
            a().d(cVarI);
        }
    }
}
