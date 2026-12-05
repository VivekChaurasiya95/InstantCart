package in.swiggy.android.commonapp.search.compose.result;

import android.R;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.explicitSignals.views.FtuePopupDialog;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.mndutils.model.FtuePopupDataItem;
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.outletselector.model.OutletSelectorBundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements in.swiggy.android.listingkit.interfaces.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f31495a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f31496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j9 f31497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f31498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f31499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.b f31500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.actions.e f31501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.dls.componentkit.snackbar.helpers.e f31502i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u1 f31503j;

    public f(AppCompatActivity appCompatActivity, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.cartkit.interfaces.a aVar, j9 j9Var, in.swiggy.android.differentialapps.b bVar, in.swiggy.koordinates.compass.core.b bVar2, dagger.b bVar3, in.swiggy.android.commonapp.search.compose.result.actions.e eVar) {
        appCompatActivity.getClass();
        kVar.getClass();
        aVar.getClass();
        j9Var.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        eVar.getClass();
        this.f31495a = appCompatActivity;
        this.b = kVar;
        this.f31496c = aVar;
        this.f31497d = j9Var;
        this.f31498e = bVar;
        this.f31499f = bVar2;
        this.f31500g = bVar3;
        this.f31501h = eVar;
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final boolean a() {
        AppCompatActivity appCompatActivity = this.f31495a;
        return (appCompatActivity.isFinishing() || appCompatActivity.isDestroyed() || !appCompatActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) ? false : true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void b(List list) {
        if (a()) {
            this.f31496c.b(list);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void d(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        str.getClass();
        if (a()) {
            this.f31496c.d(menuComboItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void e(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        if (a()) {
            this.f31496c.e(menuItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void f(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        themeType.getClass();
        if (a()) {
            this.f31496c.f(menuItem, restaurant, themeType);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void g(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        restaurant.getClass();
        str.getClass();
        if (a()) {
            this.f31496c.g(menuComboItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void i(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        themeType.getClass();
        if (a()) {
            this.f31496c.i(menuItem, restaurant, themeType);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void j(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        if (a()) {
            this.f31496c.j(menuItem, restaurant, str);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void k(int i2, String str) {
        str.getClass();
        if (a()) {
            AppCompatActivity appCompatActivity = this.f31495a;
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
                FtuePopupDialog ftuePopupDialogT = in.swiggy.android.commonapp.navigator.a.t(str, i2, kotlin.collections.a0.j(new FtuePopupDataItem(appCompatActivity.getString(in.swiggy.android.foodcommons.i.ftue_title_1), Integer.valueOf(in.swiggy.android.foodcommons.d.ic_cross_red)), new FtuePopupDataItem(appCompatActivity.getString(in.swiggy.android.foodcommons.i.ftue_title_2), Integer.valueOf(in.swiggy.android.foodcommons.d.ic_stars_red)), new FtuePopupDataItem(appCompatActivity.getString(in.swiggy.android.foodcommons.i.ftue_title_3), Integer.valueOf(in.swiggy.android.foodcommons.d.ic_profile_red))));
                this.f31500g.injectMembers(ftuePopupDialogT);
                in.swiggy.android.dodineoutwidgets.di.a.M(ftuePopupDialogT, supportFragmentManager, str2, false);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void l(String str, long j2, String str2, Function0 function0, Function0 function1) {
        str.getClass();
        if (a()) {
            u1 u1Var = this.f31503j;
            if (u1Var != null) {
                u1Var.e(null);
            }
            in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.f31502i;
            if (eVar != null) {
                eVar.b();
            }
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            AppCompatActivity appCompatActivity = this.f31495a;
            View viewFindViewById = appCompatActivity.findViewById(R.id.content);
            viewFindViewById.getClass();
            in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(viewFindViewById, new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) (str2 != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.a(str2, new in.swiggy.android.accounts.components.ui.header.m(8, this, ref$BooleanRef, function0)) : null), j2, false, (in.swiggy.android.dls.a) null, 82), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
            this.f31502i = eVarE;
            eVarE.c();
            this.f31503j = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new CurrentSearchResultHostActions$showSnackbar$1(j2, eVarE, ref$BooleanRef, function1, this, null), 3);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void n(RestaurantEntity restaurantEntity, Map map, Map map2, in.swiggy.android.widget.restaurant.card.compose.factory.i iVar) {
        if (a()) {
            AppCompatActivity appCompatActivity = this.f31495a;
            if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (supportFragmentManager.isStateSaved() || supportFragmentManager.isDestroyed() || supportFragmentManager.findFragmentByTag("MenuOutletSelectorFragment") != null) {
                    return;
                }
                in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f31499f).f85010f.getValue()).f84864a;
                in.swiggy.android.commonapp.navigator.e eVar2 = MenuOutletSelectorFragment.d2;
                OutletSelectorBundle outletSelectorBundle = new OutletSelectorBundle(Double.valueOf(eVar.f85061a), Double.valueOf(eVar.b), restaurantEntity.getData(), "explore", map);
                eVar2.getClass();
                MenuOutletSelectorFragment menuOutletSelectorFragmentL = in.swiggy.android.commonapp.navigator.e.l(outletSelectorBundle);
                menuOutletSelectorFragmentL.Z1 = new org.jose4j.jwa.e(17, restaurantEntity, map2, iVar);
                menuOutletSelectorFragmentL.y1 = this.f31497d;
                in.swiggy.android.dodineoutwidgets.di.a.M(menuOutletSelectorFragmentL, supportFragmentManager, "MenuOutletSelectorFragment", false);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void p(Serializable serializable, HashMap map, RequestContextMetadata requestContextMetadata, int i2) {
        serializable.getClass();
        in.swiggy.android.commonapp.search.compose.result.actions.e eVar = this.f31501h;
        AppCompatActivity appCompatActivity = eVar.f31461a;
        if (!a() || appCompatActivity.isFinishing() || appCompatActivity.isDestroyed() || !appCompatActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            return;
        }
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (supportFragmentManager.isStateSaved() || supportFragmentManager.isDestroyed() || appCompatActivity.findViewById(in.swiggy.android.commonapp.h.search_frame) == null) {
            return;
        }
        RestaurantListingFragment restaurantListingFragmentA = eVar.b.a(eVar.f31461a, serializable, map, requestContextMetadata, i2, in.swiggy.android.commonapp.h.search_frame);
        if (restaurantListingFragmentA != null) {
            restaurantListingFragmentA.requireArguments().putString("compose_search_restaurant_listing_entry", eVar.f31462c);
        } else {
            restaurantListingFragmentA = eVar.f31463d;
        }
        eVar.f31463d = restaurantListingFragmentA;
    }

    @Override // in.swiggy.android.listingkit.interfaces.k
    public final void r(String str, String str2, HashMap map, ArrayList arrayList, HashMap map2) {
        str.getClass();
        if (a()) {
            if (str.equalsIgnoreCase("deeplink")) {
                Fragment fragmentFindFragmentByTag = this.f31495a.getSupportFragmentManager().findFragmentByTag("MenuItemDetailsBottomSheetV4Fragment");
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
            this.f31496c.A(menuItem, restaurant, str, new e(lVar, 0));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void t(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        if (a()) {
            AppCompatActivity appCompatActivity = this.f31495a;
            if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (supportFragmentManager.isStateSaved() || supportFragmentManager.isDestroyed() || supportFragmentManager.findFragmentByTag("MenuItemDetailsBottomSheetV4Fragment") != null) {
                    return;
                }
                int i2 = MenuItemDetailsBottomSheetV4Fragment.j2;
                MenuItem menuItem = listingMenuItem.getMenuItem();
                this.f31498e.getClass();
                MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4FragmentM = in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, analyticsData, this.f31496c, true, map, requestContextMetadata, function0, null, null, null, analyticsData2, z, null, this.b, 105856);
                menuItemDetailsBottomSheetV4FragmentM.y1 = this.f31497d;
                in.swiggy.android.dodineoutwidgets.di.a.M(menuItemDetailsBottomSheetV4FragmentM, supportFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.x
    public final void u(MenuItem menuItem, Restaurant restaurant, boolean z) {
        if (a()) {
            this.f31496c.v(Boolean.valueOf(z), menuItem, restaurant);
        }
    }
}
