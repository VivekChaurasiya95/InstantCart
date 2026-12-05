package in.swiggy.android.listingkit.interfaces;

import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public interface x extends k {
    boolean a();

    void b(List list);

    @Override // in.swiggy.android.listingkit.interfaces.k
    default void c(HashMap map, String str, String str2) {
        str.getClass();
        r(str, str2, map, null, null);
    }

    void d(MenuComboItem menuComboItem, Restaurant restaurant, String str);

    void e(MenuItem menuItem, Restaurant restaurant, String str);

    void f(MenuItem menuItem, Restaurant restaurant, ThemeType themeType);

    void g(MenuComboItem menuComboItem, Restaurant restaurant, String str);

    @Override // in.swiggy.android.listingkit.interfaces.k
    default void h(String str, String str2, ArrayList arrayList, HashMap map) {
        str.getClass();
        r(str, str2, map, arrayList, null);
    }

    void i(MenuItem menuItem, Restaurant restaurant, ThemeType themeType);

    void j(MenuItem menuItem, Restaurant restaurant, String str);

    void k(int i2, String str);

    void l(String str, long j2, String str2, Function0 function0, Function0 function1);

    void n(RestaurantEntity restaurantEntity, Map map, Map map2, in.swiggy.android.widget.restaurant.card.compose.factory.i iVar);

    void p(Serializable serializable, HashMap map, RequestContextMetadata requestContextMetadata, int i2);

    void s(MenuItem menuItem, Restaurant restaurant, String str, in.swiggy.android.commonapp.search.compose.result.l lVar);

    void t(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z);

    void u(MenuItem menuItem, Restaurant restaurant, boolean z);
}
