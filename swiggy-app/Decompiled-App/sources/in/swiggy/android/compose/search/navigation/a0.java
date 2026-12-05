package in.swiggy.android.compose.search.navigation;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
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

/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements in.swiggy.android.listingkit.interfaces.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.listingkit.interfaces.x f36331a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LifecycleOwner f36332c;

    public a0(c0 c0Var, LifecycleOwner lifecycleOwner) {
        this.b = c0Var;
        this.f36332c = lifecycleOwner;
        this.f36331a = c0Var.r;
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final boolean a() {
        return this.b.r.a() && this.f36332c.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void b(List list) {
        this.f36331a.b(list);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x, in.swiggy.android.listingkit.interfaces.k
    public final void c(HashMap map, String str, String str2) {
        str.getClass();
        this.f36331a.c(map, str, str2);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void d(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        str.getClass();
        this.f36331a.d(menuComboItem, restaurant, str);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void e(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        this.f36331a.e(menuItem, restaurant, str);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void f(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        themeType.getClass();
        this.f36331a.f(menuItem, restaurant, themeType);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void g(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        restaurant.getClass();
        str.getClass();
        this.f36331a.g(menuComboItem, restaurant, str);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x, in.swiggy.android.listingkit.interfaces.k
    public final void h(String str, String str2, ArrayList arrayList, HashMap map) {
        str.getClass();
        this.f36331a.h(str, str2, arrayList, map);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void i(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        themeType.getClass();
        this.f36331a.i(menuItem, restaurant, themeType);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void j(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        this.f36331a.j(menuItem, restaurant, str);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void k(int i2, String str) {
        str.getClass();
        this.f36331a.k(i2, str);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void l(String str, long j2, String str2, Function0 function0, Function0 function1) {
        str.getClass();
        this.f36331a.l(str, j2, str2, function0, function1);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void n(RestaurantEntity restaurantEntity, Map map, Map map2, in.swiggy.android.widget.restaurant.card.compose.factory.i iVar) {
        this.f36331a.n(restaurantEntity, map, map2, iVar);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void p(Serializable serializable, HashMap map, RequestContextMetadata requestContextMetadata, int i2) {
        serializable.getClass();
        this.f36331a.p(serializable, map, requestContextMetadata, i2);
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void r(String str, String str2, HashMap map, ArrayList arrayList, HashMap map2) {
        str.getClass();
        this.f36331a.r(str, str2, map, arrayList, map2);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void s(MenuItem menuItem, Restaurant restaurant, String str, in.swiggy.android.commonapp.search.compose.result.l lVar) {
        menuItem.getClass();
        str.getClass();
        this.f36331a.s(menuItem, restaurant, str, lVar);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void t(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        this.f36331a.t(listingMenuItem, requestContextMetadata, analyticsData, analyticsData2, restaurant, map, function0, z);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void u(MenuItem menuItem, Restaurant restaurant, boolean z) {
        this.f36331a.u(menuItem, restaurant, z);
    }
}
