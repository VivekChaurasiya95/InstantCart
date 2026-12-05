package in.swiggy.android.feature.collection.compose;

import android.R;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commonapp.search.compose.result.l;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.foodcommons.i;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.mndutils.model.FtuePopupDataItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.outletselector.model.OutletSelectorBundle;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.g;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.h;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements x, in.swiggy.android.widget.rig.compose.factory.f, in.swiggy.android.widget.horizontal.menu.item.compose.factory.f, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f48017a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f48018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j9 f48019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f48020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f48021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.b f48022g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.dls.componentkit.snackbar.helpers.e f48023h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u1 f48024i;

    public c(AppCompatActivity appCompatActivity, k kVar, in.swiggy.android.cartkit.interfaces.a aVar, j9 j9Var, in.swiggy.android.differentialapps.b bVar, in.swiggy.koordinates.compass.core.b bVar2, dagger.b bVar3) {
        appCompatActivity.getClass();
        kVar.getClass();
        aVar.getClass();
        j9Var.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        this.f48017a = appCompatActivity;
        this.b = kVar;
        this.f48018c = aVar;
        this.f48019d = j9Var;
        this.f48020e = bVar;
        this.f48021f = bVar2;
        this.f48022g = bVar3;
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final boolean a() {
        AppCompatActivity appCompatActivity = this.f48017a;
        return (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed() || !appCompatActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) ? false : true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void b(List list) {
        if (a()) {
            this.f48018c.b(list);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void d(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        str.getClass();
        if (a()) {
            this.f48018c.d(menuComboItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void e(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        if (a()) {
            this.f48018c.e(menuItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void f(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        themeType.getClass();
        if (a()) {
            this.f48018c.f(menuItem, restaurant, themeType);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void g(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        restaurant.getClass();
        str.getClass();
        if (a()) {
            this.f48018c.g(menuComboItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void i(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        themeType.getClass();
        if (a()) {
            this.f48018c.i(menuItem, restaurant, themeType);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void j(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        if (a()) {
            this.f48018c.j(menuItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void k(int i2, String str) {
        str.getClass();
        if (a()) {
            AppCompatActivity appCompatActivity = this.f48017a;
            if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (supportFragmentManager.isStateSaved()) {
                    return;
                }
                FtuePopupDialog.f2.getClass();
                String str2 = FtuePopupDialog.h2;
                if (supportFragmentManager.findFragmentByTag(str2) != null) {
                    return;
                }
                FtuePopupDialog ftuePopupDialogT = in.swiggy.android.commonapp.navigator.a.t(str, i2, a0.j(new FtuePopupDataItem(appCompatActivity.getString(i.ftue_title_1), Integer.valueOf(in.swiggy.android.foodcommons.d.ic_cross_red)), new FtuePopupDataItem(appCompatActivity.getString(i.ftue_title_2), Integer.valueOf(in.swiggy.android.foodcommons.d.ic_stars_red)), new FtuePopupDataItem(appCompatActivity.getString(i.ftue_title_3), Integer.valueOf(in.swiggy.android.foodcommons.d.ic_profile_red))));
                this.f48022g.injectMembers(ftuePopupDialogT);
                in.swiggy.android.dodineoutwidgets.di.a.M(ftuePopupDialogT, supportFragmentManager, str2, false);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void l(String str, long j2, String str2, Function0 function0, Function0 function1) {
        str.getClass();
        if (a()) {
            u1 u1Var = this.f48024i;
            if (u1Var != null) {
                u1Var.e(null);
            }
            in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.f48023h;
            if (eVar != null) {
                eVar.b();
            }
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            AppCompatActivity appCompatActivity = this.f48017a;
            View viewFindViewById = appCompatActivity.findViewById(R.id.content);
            viewFindViewById.getClass();
            in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(viewFindViewById, new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) (str2 != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.a(str2, new b(0, this, ref$BooleanRef, function0)) : null), j2, false, (in.swiggy.android.dls.a) null, 82), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
            this.f48023h = eVarE;
            eVarE.c();
            this.f48024i = n.w(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new LandingCollectionHostActions$showSnackbar$1(j2, eVarE, ref$BooleanRef, function1, this, null), 3);
        }
    }

    @Override // in.swiggy.android.widget.rig.compose.factory.f
    public final void m(in.swiggy.android.widget.rig.compose.factory.g gVar) {
        ListingMenuItem listingMenuItem = gVar.f77496a;
        Restaurant restaurant = gVar.b;
        AnalyticsData analyticsData = gVar.f77497c;
        HashMap map = gVar.f77498d;
        RequestContextMetadata requestContextMetadata = gVar.f77499e;
        Function0 aVar = gVar.f77502h;
        if (aVar == null) {
            aVar = new a(1);
        }
        t(listingMenuItem, requestContextMetadata, analyticsData, gVar.f77500f, restaurant, map, aVar, gVar.f77501g);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void n(RestaurantEntity restaurantEntity, Map map, Map map2, in.swiggy.android.widget.restaurant.card.compose.factory.i iVar) {
        if (a()) {
            AppCompatActivity appCompatActivity = this.f48017a;
            if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (supportFragmentManager.isStateSaved() || supportFragmentManager.isDestroyed() || supportFragmentManager.findFragmentByTag("MenuOutletSelectorFragment") != null) {
                    return;
                }
                in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) this.f48021f).f85010f.getValue()).f84864a;
                in.swiggy.android.commonapp.navigator.e eVar2 = MenuOutletSelectorFragment.d2;
                OutletSelectorBundle outletSelectorBundle = new OutletSelectorBundle(Double.valueOf(eVar.f85061a), Double.valueOf(eVar.b), restaurantEntity.getData(), "explore", map);
                eVar2.getClass();
                MenuOutletSelectorFragment menuOutletSelectorFragmentL = in.swiggy.android.commonapp.navigator.e.l(outletSelectorBundle);
                menuOutletSelectorFragmentL.Z1 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(restaurantEntity, map2, iVar, false, 25);
                menuOutletSelectorFragmentL.y1 = this.f48019d;
                in.swiggy.android.dodineoutwidgets.di.a.M(menuOutletSelectorFragmentL, supportFragmentManager, "MenuOutletSelectorFragment", false);
            }
        }
    }

    @Override // in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.g
    public final void o(h hVar) {
        ListingMenuItem listingMenuItem = hVar.f73278a;
        Restaurant restaurant = hVar.b;
        AnalyticsData analyticsData = hVar.f73279c;
        HashMap map = hVar.f73280d;
        t(listingMenuItem, hVar.f73281e, analyticsData, hVar.f73282f, restaurant, map, new a(2), hVar.f73283g);
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void p(Serializable serializable, HashMap map, RequestContextMetadata requestContextMetadata, int i2) {
        serializable.getClass();
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void r(String str, String str2, HashMap map, ArrayList arrayList, HashMap map2) {
        str.getClass();
        if (a()) {
            if (str.equalsIgnoreCase("deeplink")) {
                Fragment fragmentFindFragmentByTag = this.f48017a.getSupportFragmentManager().findFragmentByTag("MenuItemDetailsBottomSheetV4Fragment");
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4Fragment = fragmentFindFragmentByTag instanceof MenuItemDetailsBottomSheetV4Fragment ? (MenuItemDetailsBottomSheetV4Fragment) fragmentFindFragmentByTag : null;
                if (menuItemDetailsBottomSheetV4Fragment != null) {
                    menuItemDetailsBottomSheetV4Fragment.dismissAllowingStateLoss();
                }
            }
            this.b.r(str, str2, map, arrayList, map2);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void s(MenuItem menuItem, Restaurant restaurant, String str, l lVar) {
        menuItem.getClass();
        str.getClass();
        if (a()) {
            this.f48018c.A(menuItem, restaurant, str, new in.swiggy.android.commonapp.search.compose.result.e(lVar, 1));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void t(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        if (a()) {
            AppCompatActivity appCompatActivity = this.f48017a;
            if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (supportFragmentManager.isStateSaved() || supportFragmentManager.isDestroyed() || supportFragmentManager.findFragmentByTag("MenuItemDetailsBottomSheetV4Fragment") != null) {
                    return;
                }
                int i2 = MenuItemDetailsBottomSheetV4Fragment.j2;
                MenuItem menuItem = listingMenuItem.getMenuItem();
                this.f48020e.getClass();
                in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, analyticsData, this.f48018c, true, map, requestContextMetadata, function0, null, null, null, analyticsData2, z, this.f48019d, this.b, 73088), supportFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void u(MenuItem menuItem, Restaurant restaurant, boolean z) {
        if (a()) {
            this.f48018c.v(Boolean.valueOf(z), menuItem, restaurant);
        }
    }

    @Override // in.swiggy.android.widget.horizontal.menu.item.compose.factory.f
    public final void w(in.swiggy.android.widget.horizontal.menu.item.compose.factory.g gVar) {
        ListingMenuItem listingMenuItem = gVar.f73146a;
        Restaurant restaurant = gVar.b;
        AnalyticsData analyticsData = gVar.f73147c;
        HashMap map = gVar.f73148d;
        t(listingMenuItem, gVar.f73149e, analyticsData, gVar.f73150f, restaurant, map, new a(3), gVar.f73151g);
    }
}
