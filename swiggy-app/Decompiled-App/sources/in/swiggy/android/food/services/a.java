package in.swiggy.android.food.services;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.google.android.exoplayer2.upstream.p;
import dagger.b;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.a5;
import in.swiggy.android.commonapp.databinding.b3;
import in.swiggy.android.commonapp.databinding.f;
import in.swiggy.android.discovery.datamanager.c;
import in.swiggy.android.discovery.interfaces.h;
import in.swiggy.android.discovery.services.z;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.foodcommons.d;
import in.swiggy.android.foodcommons.i;
import in.swiggy.android.mndutils.interfaces.r;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.supertooltips.ToolTip$AnimationType;
import in.swiggy.android.supertooltips.ToolTipRelativeLayout;
import in.swiggy.android.swiggylocation.utils.LocationPermissionState;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.view.l;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import in.swiggy.dls.componentkit.snackbar.datamodels.g;
import in.swiggy.dls.componentkit.snackbar.helpers.e;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FoodDiscoveryFragment f51070a;
    public k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Optional f51071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f51072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.food.databinding.k f51073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f51074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f51075g;

    public a(FoodDiscoveryFragment foodDiscoveryFragment) {
        foodDiscoveryFragment.getClass();
        this.f51070a = foodDiscoveryFragment;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void a(String str) {
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void c() {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        FoodDiscoveryFragment foodDiscoveryFragment = this.f51070a;
        ref$IntRef.f87427a = in.swiggy.android.dodineoutwidgets.di.a.D(foodDiscoveryFragment);
        FragmentManager fragmentManagerJ = in.swiggy.android.dodineoutwidgets.di.a.J(foodDiscoveryFragment);
        if (fragmentManagerJ != null) {
            fragmentManagerJ.addFragmentOnAttachListener(new z(ref$IntRef, 1));
        }
        y yVar = (y) foodDiscoveryFragment.u1();
        in.swiggy.android.feature.home.b bVar = new in.swiggy.android.feature.home.b(16, this, ref$IntRef);
        yVar.getClass();
        yVar.z4().R3(bVar);
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void d(boolean z) {
        in.swiggy.android.food.databinding.k kVarR = r();
        if (kVarR == null) {
            return;
        }
        androidx.compose.runtime.internal.b bVar = kVarR.H;
        androidx.compose.runtime.internal.b bVar2 = kVarR.G;
        if (bVar2.m()) {
            androidx.databinding.z zVar = (androidx.databinding.z) bVar2.b;
            if (zVar instanceof in.swiggy.android.food.databinding.a) {
                zVar.getClass();
                ((in.swiggy.android.food.databinding.a) zVar).C.w.x.q(z);
                return;
            }
        }
        if (bVar.m()) {
            androidx.databinding.z zVar2 = (androidx.databinding.z) bVar.b;
            if (zVar2 instanceof in.swiggy.android.food.databinding.b) {
                zVar2.getClass();
                ((in.swiggy.android.food.databinding.b) zVar2).A.w.x.q(z);
            }
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void f() {
        this.f51073e = null;
        l lVar = this.f51074f;
        if (lVar != null) {
            lVar.b(3);
        }
        this.f51074f = null;
        e eVar = this.f51075g;
        if (eVar != null) {
            eVar.b();
        }
        this.f51075g = null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final View g() {
        androidx.compose.runtime.internal.b bVar;
        in.swiggy.android.food.databinding.k kVarR = r();
        if (kVarR == null || (bVar = kVarR.M) == null) {
            return null;
        }
        return (View) bVar.f6553c;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void h(View view) {
        e eVar;
        if (view == null || (eVar = this.f51075g) == null) {
            return;
        }
        eVar.d(view);
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void i(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        b3 b3VarS1;
        AddressSelectorItem addressSelectorItem;
        b3 b3VarS2;
        AddressSelectorItem addressSelectorItem2;
        in.swiggy.android.food.databinding.k kVarR = r();
        if (kVarR != null) {
            androidx.compose.runtime.internal.b bVar = kVarR.H;
            if (bVar.m()) {
                androidx.databinding.z zVar = (androidx.databinding.z) bVar.b;
                if (zVar instanceof in.swiggy.android.food.databinding.b) {
                    in.swiggy.android.food.databinding.b bVar2 = (in.swiggy.android.food.databinding.b) zVar;
                    boolean z = themeType == ThemeType.THEME_TYPE_DARK;
                    AddressSelectorItem addressSelectorItem3 = bVar2.z.w;
                    addressSelectorItem3.getClass();
                    BaseAddressSelectorItem.x(addressSelectorItem3, z, null, 6);
                }
            }
        }
        LayoutInflater.Factory activity = this.f51070a.getActivity();
        h hVar = activity instanceof h ? (h) activity : null;
        if (hVar != null) {
            HomeActivity homeActivity = (HomeActivity) hVar;
            boolean zD = ((c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) homeActivity.A1().get())).D();
            androidx.compose.runtime.internal.b bVar3 = homeActivity.w1().p0;
            if (bVar3.m()) {
                androidx.databinding.z zVar2 = (androidx.databinding.z) bVar3.b;
                a5 a5Var = zVar2 instanceof a5 ? (a5) zVar2 : null;
                boolean z2 = themeType == ThemeType.THEME_TYPE_DARK;
                if (a5Var != null) {
                    a5Var.j();
                }
                if (bottomBarItemThemeConfig == null || !zD) {
                    if (a5Var == null || (b3VarS1 = HomeActivity.s1(a5Var)) == null || (addressSelectorItem = b3VarS1.w) == null) {
                        return;
                    }
                    BaseAddressSelectorItem.x(addressSelectorItem, z2, null, 6);
                    return;
                }
                if (a5Var == null || (b3VarS2 = HomeActivity.s1(a5Var)) == null || (addressSelectorItem2 = b3VarS2.w) == null) {
                    return;
                }
                addressSelectorItem2.w(bottomBarItemThemeConfig.getSelectedTextColor(), bottomBarItemThemeConfig.getUnselectedTextColor(), z2);
            }
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void j(g gVar, View view) {
        gVar.getClass();
        in.swiggy.android.food.databinding.k kVarR = r();
        if (kVarR == null) {
            return;
        }
        androidx.compose.runtime.internal.b bVar = kVarR.H;
        androidx.compose.runtime.internal.b bVar2 = kVarR.G;
        if (this.f51070a.getView() != null) {
            if (bVar2.m()) {
                androidx.databinding.z zVar = (androidx.databinding.z) bVar2.b;
                if (zVar instanceof in.swiggy.android.food.databinding.a) {
                    FrameLayout frameLayout = ((in.swiggy.android.food.databinding.a) zVar).x;
                    frameLayout.getClass();
                    e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(frameLayout, gVar, view, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 24);
                    this.f51075g = eVarE;
                    eVarE.c();
                    return;
                }
            }
            if (bVar.m()) {
                androidx.databinding.z zVar2 = (androidx.databinding.z) bVar.b;
                if (zVar2 instanceof in.swiggy.android.food.databinding.b) {
                    ConstraintLayout constraintLayout = ((in.swiggy.android.food.databinding.b) zVar2).x;
                    constraintLayout.getClass();
                    e eVarE2 = in.swiggy.dls.componentkit.snackbar.helpers.c.e(constraintLayout, gVar, view, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 24);
                    this.f51075g = eVarE2;
                    eVarE2.c();
                }
            }
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void k() {
        e eVar = this.f51075g;
        if (eVar != null) {
            eVar.b();
        }
        this.f51075g = null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void l(List list, View view, HashMap map, AnalyticsData analyticsData, Function2 function2) {
        list.getClass();
        view.getClass();
        map.getClass();
        function2.getClass();
        in.swiggy.android.food.databinding.k kVarR = r();
        if (kVarR == null) {
            return;
        }
        in.swiggy.android.searchpagecommons.filterpopup.e eVar = new in.swiggy.android.searchpagecommons.filterpopup.e(list, null, map, analyticsData, new in.swiggy.address.v5.ui.common.b(6, this, function2, map), 2);
        b bVar = this.f51072d;
        if (bVar == null) {
            Intrinsics.l("searchFilterPopupViewModelMembersInjector");
            throw null;
        }
        bVar.injectMembers(eVar);
        FoodDiscoveryFragment foodDiscoveryFragment = this.f51070a;
        androidx.databinding.z zVarD = androidx.databinding.h.d(LayoutInflater.from(foodDiscoveryFragment.requireContext()), in.swiggy.android.searchpagecommons.e.search_filter_popup, null, false, null);
        zVarD.getClass();
        in.swiggy.android.searchpagecommons.databinding.e eVar2 = (in.swiggy.android.searchpagecommons.databinding.e) zVarD;
        eVar2.Z(eVar);
        eVar2.x.getClass();
        eVar.init();
        p pVar = new p();
        pVar.f19640c = eVar2.f10142e;
        pVar.f19639a = true;
        pVar.b = foodDiscoveryFragment.requireContext().getColor(in.swiggy.android.swiggylynx.c.red);
        foodDiscoveryFragment.requireContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_9dp);
        pVar.f19642e = Integer.valueOf(d.sort_tooltip_bg);
        pVar.f19641d = ToolTip$AnimationType.NONE;
        ToolTipRelativeLayout toolTipRelativeLayout = kVarR.J;
        toolTipRelativeLayout.setVisibility(0);
        in.swiggy.android.supertooltips.b bVarA = toolTipRelativeLayout.a(pVar, view);
        toolTipRelativeLayout.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(9, bVarA, this));
        bVarA.setOnToolTipViewClickedListener(new in.swiggy.android.feature.collection.service.a(bVarA, 1));
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void m(LocationPermissionState locationPermissionState) {
        String string;
        locationPermissionState.getClass();
        in.swiggy.android.food.databinding.k kVarR = r();
        if (kVarR == null) {
            return;
        }
        boolean zEquals = locationPermissionState.equals(LocationPermissionState.COARSE_LOCATION_GRANTED);
        k kVar = this.b;
        if (zEquals) {
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            string = kVar.getString(i.precise_location_is_off);
        } else {
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            string = kVar.getString(i.gps_is_unavailable);
        }
        l lVar = this.f51074f;
        View view = kVarR.f10142e;
        view.getClass();
        this.f51074f = in.swiggy.android.notificationkit.processors.b.I(lVar, view, string, 0);
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void n(RestaurantEntity restaurantEntity, Map map, String str, in.swiggy.koordinates.core.e eVar, Map map2, Function1 function1) {
        in.swiggy.android.menupage.navigator.b bVar;
        restaurantEntity.getClass();
        str.getClass();
        eVar.getClass();
        function1.getClass();
        Optional optional = this.f51071c;
        if (optional == null) {
            Intrinsics.l("menuNavigator");
            throw null;
        }
        if (!optional.isPresent()) {
            optional = null;
        }
        if (optional == null || (bVar = (in.swiggy.android.menupage.navigator.b) optional.get()) == null) {
            return;
        }
        bVar.b(this.f51070a, restaurantEntity, map, str, eVar, map2, function1);
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final View o() {
        HomeActivity homeActivity;
        f fVarW1;
        androidx.compose.runtime.internal.b bVar;
        androidx.compose.runtime.internal.b bVar2;
        in.swiggy.android.food.databinding.k kVarR = r();
        if (kVarR == null) {
            return null;
        }
        androidx.compose.runtime.internal.b bVar3 = kVarR.H;
        androidx.compose.runtime.internal.b bVar4 = kVarR.G;
        if (!bVar4.m() || !(((androidx.databinding.z) bVar4.b) instanceof in.swiggy.android.food.databinding.a)) {
            if (bVar3.m()) {
                androidx.databinding.z zVar = (androidx.databinding.z) bVar3.b;
                if (zVar instanceof in.swiggy.android.food.databinding.b) {
                    zVar.getClass();
                    return ((in.swiggy.android.food.databinding.b) zVar).w;
                }
            }
            return null;
        }
        LayoutInflater.Factory activity = this.f51070a.getActivity();
        h hVar = activity instanceof h ? (h) activity : null;
        if (hVar != null && (fVarW1 = (homeActivity = (HomeActivity) hVar).w1()) != null && (bVar = fVarW1.p0) != null && bVar.m()) {
            androidx.compose.runtime.internal.b bVar5 = homeActivity.w1().p0;
            androidx.databinding.z zVar2 = bVar5 != null ? (androidx.databinding.z) bVar5.b : null;
            a5 a5Var = zVar2 instanceof a5 ? (a5) zVar2 : null;
            if (a5Var != null && (bVar2 = a5Var.z) != null) {
                return (View) bVar2.f6553c;
            }
        }
        return null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void p(boolean z) {
    }

    public final in.swiggy.android.food.databinding.k r() {
        in.swiggy.android.food.databinding.k kVar = this.f51073e;
        if (kVar != null) {
            return kVar;
        }
        FoodDiscoveryFragment foodDiscoveryFragment = this.f51070a;
        if (foodDiscoveryFragment.getView() == null) {
            return null;
        }
        in.swiggy.android.food.databinding.k kVar2 = (in.swiggy.android.food.databinding.k) foodDiscoveryFragment.t1();
        this.f51073e = kVar2;
        return kVar2;
    }

    public final void s() {
        in.swiggy.android.food.databinding.k kVarR = r();
        if (kVarR == null) {
            return;
        }
        ToolTipRelativeLayout toolTipRelativeLayout = kVarR.J;
        toolTipRelativeLayout.setVisibility(8);
        toolTipRelativeLayout.setOnClickListener(null);
    }
}
