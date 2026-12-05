package in.swiggy.android.discovery.services;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.swiggylocation.utils.LocationPermissionState;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 implements in.swiggy.android.mndutils.interfaces.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f42387a;
    public in.swiggy.dls.componentkit.snackbar.helpers.e b;

    public c0(Fragment fragment) {
        fragment.getClass();
        this.f42387a = fragment;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void a(String str) {
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void c() {
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void d(boolean z) {
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final /* bridge */ /* synthetic */ View g() {
        return null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void h(View view) {
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void j(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar, View view) {
        gVar.getClass();
        Fragment fragment = this.f42387a;
        SearchFragment searchFragment = fragment instanceof SearchFragment ? (SearchFragment) fragment : null;
        if (searchFragment == null) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            View view2 = searchFragment.getView();
            if (view2 != null) {
                in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.b;
                if (eVar != null) {
                    eVar.b();
                }
                dagger.a aVar = searchFragment.U1;
                if (aVar == null) {
                    Intrinsics.l("resourceService");
                    throw null;
                }
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) aVar.get();
                in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view2, gVar, view, kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) + kVar2.e(), false, 16);
                this.b = eVarE;
                eVarE.c();
            }
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            new Result.Failure(th);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void k() {
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void l(List list, View view, HashMap map, AnalyticsData analyticsData, Function2 function2) {
        list.getClass();
        view.getClass();
        map.getClass();
        function2.getClass();
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void m(LocationPermissionState locationPermissionState) {
        locationPermissionState.getClass();
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void n(RestaurantEntity restaurantEntity, Map map, String str, in.swiggy.koordinates.core.e eVar, Map map2, Function1 function1) {
        in.swiggy.android.menupage.navigator.b bVar;
        restaurantEntity.getClass();
        str.getClass();
        eVar.getClass();
        function1.getClass();
        Context f30397e = this.f42387a.getF30397e();
        Context applicationContext = f30397e != null ? f30397e.getApplicationContext() : null;
        CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
        if (commonAppApplication == null) {
            return;
        }
        Optional optional = ((in.swiggy.android.commonapp.navigator.b) commonAppApplication.l().get()).f31345c;
        if (optional == null) {
            Intrinsics.l("menuNavigator");
            throw null;
        }
        Optional optional2 = optional.isPresent() ? optional : null;
        if (optional2 == null || (bVar = (in.swiggy.android.menupage.navigator.b) optional2.get()) == null) {
            return;
        }
        bVar.b(this.f42387a, restaurantEntity, map, str, eVar, map2, function1);
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final /* bridge */ /* synthetic */ View o() {
        return null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void p(boolean z) {
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void i(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
    }
}
