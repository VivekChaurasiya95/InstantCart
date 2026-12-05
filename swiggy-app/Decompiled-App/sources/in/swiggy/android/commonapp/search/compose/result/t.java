package in.swiggy.android.commonapp.search.compose.result;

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
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements in.swiggy.android.listingkit.interfaces.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f31692a = new ArrayList();
    public final io.reactivex.processors.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IdentityHashMap f31693c;

    public t() {
        Boolean bool = Boolean.FALSE;
        io.reactivex.processors.a aVar = new io.reactivex.processors.a();
        aVar.f86895e.lazySet(bool);
        this.b = aVar;
        this.f31693c = new IdentityHashMap();
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final boolean a() {
        return m() != null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void b(List list) {
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.b(list);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void d(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        str.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.d(menuComboItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void e(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.e(menuItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void f(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        themeType.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.f(menuItem, restaurant, themeType);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void g(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        restaurant.getClass();
        str.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.g(menuComboItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void i(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        themeType.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.i(menuItem, restaurant, themeType);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void j(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.j(menuItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void k(int i2, String str) {
        str.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.k(i2, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void l(String str, long j2, String str2, Function0 function0, Function0 function1) {
        str.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.l(str, j2, str2, function0, function1);
        }
    }

    public final in.swiggy.android.listingkit.interfaces.x m() {
        in.swiggy.android.listingkit.interfaces.x xVar;
        synchronized (this.f31692a) {
            Iterator it = kotlin.collections.g0.H(this.f31692a).iterator();
            do {
                xVar = null;
                if (!((ListIterator) ((androidx.compose.runtime.snapshots.h0) it).b).hasPrevious()) {
                    break;
                }
                in.swiggy.android.listingkit.interfaces.x xVar2 = ((s) ((ListIterator) ((androidx.compose.runtime.snapshots.h0) it).b).previous()).f31691a;
                if (xVar2 != null && xVar2.a()) {
                    xVar = xVar2;
                }
            } while (xVar == null);
        }
        return xVar;
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void n(RestaurantEntity restaurantEntity, Map map, Map map2, in.swiggy.android.widget.restaurant.card.compose.factory.i iVar) {
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.n(restaurantEntity, map, map2, iVar);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void p(Serializable serializable, HashMap map, RequestContextMetadata requestContextMetadata, int i2) {
        serializable.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.p(serializable, map, requestContextMetadata, i2);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void r(String str, String str2, HashMap map, ArrayList arrayList, HashMap map2) {
        str.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.r(str, str2, map, arrayList, map2);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void s(MenuItem menuItem, Restaurant restaurant, String str, l lVar) {
        menuItem.getClass();
        str.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.s(menuItem, restaurant, str, lVar);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void t(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.t(listingMenuItem, requestContextMetadata, analyticsData, analyticsData2, restaurant, map, function0, z);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void u(MenuItem menuItem, Restaurant restaurant, boolean z) {
        in.swiggy.android.listingkit.interfaces.x xVarM = m();
        if (xVarM != null) {
            xVarM.u(menuItem, restaurant, z);
        }
    }
}
