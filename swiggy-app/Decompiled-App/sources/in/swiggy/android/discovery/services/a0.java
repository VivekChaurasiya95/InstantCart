package in.swiggy.android.discovery.services;

import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.appbar.AppBarLayout;
import in.swiggy.android.databinding.f0;
import in.swiggy.android.databinding.p0;
import in.swiggy.android.discovery.fragment.HomeDiscoveryFragment;
import in.swiggy.android.swiggylocation.utils.LocationPermissionState;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 implements in.swiggy.android.mndutils.interfaces.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HomeDiscoveryFragment f42377a;
    public in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f42378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.view.l f42379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.dls.componentkit.snackbar.helpers.e f42380e;

    public a0(HomeDiscoveryFragment homeDiscoveryFragment) {
        homeDiscoveryFragment.getClass();
        this.f42377a = homeDiscoveryFragment;
        this.f42378c = LazyKt.lazy(new in.swiggy.android.dataencryption.c(this, 6));
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void a(String str) {
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void b(in.swiggy.android.commonsui.model.b bVar, BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        if (r().C.m() && (((androidx.databinding.z) r().C.b) instanceof p0)) {
            androidx.databinding.z zVar = (androidx.databinding.z) r().C.b;
            zVar.getClass();
            p0 p0Var = (p0) zVar;
            boolean z = themeType == ThemeType.THEME_TYPE_DARK;
            AddressSelectorItem addressSelectorItem = p0Var.C.w;
            addressSelectorItem.getClass();
            BaseAddressSelectorItem.x(addressSelectorItem, z, bVar != null ? bVar.f32299a : null, 4);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void c() {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        HomeDiscoveryFragment homeDiscoveryFragment = this.f42377a;
        ref$IntRef.f87427a = in.swiggy.android.dodineoutwidgets.di.a.D(homeDiscoveryFragment);
        FragmentManager fragmentManagerJ = in.swiggy.android.dodineoutwidgets.di.a.J(homeDiscoveryFragment);
        if (fragmentManagerJ != null) {
            fragmentManagerJ.addFragmentOnAttachListener(new z(ref$IntRef, 0));
        }
        in.swiggy.android.discovery.pageviewmodels.c0 c0Var = (in.swiggy.android.discovery.pageviewmodels.c0) homeDiscoveryFragment.u1();
        i iVar = new i(2, this, ref$IntRef);
        c0Var.getClass();
        c0Var.f4().R3(iVar);
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void d(boolean z) {
        if (r().C.m() && (((androidx.databinding.z) r().C.b) instanceof p0)) {
            androidx.databinding.z zVar = (androidx.databinding.z) r().C.b;
            zVar.getClass();
            ((p0) zVar).D.w.q(z);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final View g() {
        return r().I.f10142e;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void h(View view) {
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar;
        if (view == null || (eVar = this.f42380e) == null) {
            return;
        }
        eVar.d(view);
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void i(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        b(null, bottomBarItemThemeConfig, themeType);
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void j(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar, View view) {
        gVar.getClass();
        if (this.f42377a.getView() != null && r().C.m() && (((androidx.databinding.z) r().C.b) instanceof p0)) {
            androidx.databinding.z zVar = (androidx.databinding.z) r().C.b;
            zVar.getClass();
            View view2 = ((p0) zVar).f10142e;
            view2.getClass();
            in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view2, gVar, view, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 24);
            this.f42380e = eVarE;
            eVarE.c();
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void k() {
        in.swiggy.dls.componentkit.snackbar.helpers.e eVar = this.f42380e;
        if (eVar != null) {
            eVar.b();
        }
        this.f42380e = null;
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
        String string;
        locationPermissionState.getClass();
        boolean zEquals = locationPermissionState.equals(LocationPermissionState.COARSE_LOCATION_GRANTED);
        in.swiggy.android.mvvm.services.k kVar = this.b;
        if (zEquals) {
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            string = kVar.getString(in.swiggy.android.foodcommons.i.precise_location_is_off);
        } else {
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            string = kVar.getString(in.swiggy.android.commonapp.m.gps_is_unavailable);
        }
        in.swiggy.android.view.l lVar = this.f42379d;
        View view = r().f10142e;
        view.getClass();
        this.f42379d = in.swiggy.android.notificationkit.processors.b.I(lVar, view, string, 0);
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final View o() {
        if (r().C.m()) {
            androidx.databinding.z zVar = (androidx.databinding.z) r().C.b;
            p0 p0Var = zVar instanceof p0 ? (p0) zVar : null;
            if (p0Var != null) {
                return p0Var.y;
            }
        }
        return null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void p(boolean z) {
        if (r().C.m() && (((androidx.databinding.z) r().C.b) instanceof p0)) {
            androidx.databinding.z zVar = (androidx.databinding.z) r().C.b;
            zVar.getClass();
            AppBarLayout appBarLayout = ((p0) zVar).z;
            appBarLayout.getClass();
            appBarLayout.e(z, false, true);
        }
    }

    public final f0 r() {
        return (f0) this.f42378c.getF87262a();
    }
}
