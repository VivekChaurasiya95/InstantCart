package in.swiggy.android.mndutils.interfaces;

import android.view.View;
import in.swiggy.android.swiggylocation.utils.LocationPermissionState;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public interface r {
    void a(String str);

    default void b(in.swiggy.android.commonsui.model.b bVar, BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        i(bottomBarItemThemeConfig, themeType);
    }

    void c();

    void d(boolean z);

    default View e() {
        return null;
    }

    default void f() {
    }

    View g();

    void h(View view);

    void i(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType);

    void j(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar, View view);

    void k();

    void l(List list, View view, HashMap map, AnalyticsData analyticsData, Function2 function2);

    void m(LocationPermissionState locationPermissionState);

    default void n(RestaurantEntity restaurantEntity, Map map, String str, in.swiggy.koordinates.core.e eVar, Map map2, Function1 function1) {
        restaurantEntity.getClass();
        str.getClass();
        eVar.getClass();
        function1.getClass();
    }

    View o();

    void p(boolean z);

    default View q() {
        return null;
    }
}
