package in.swiggy.android.discovery.services;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.a1;
import in.swiggy.android.commonapp.databinding.a5;
import in.swiggy.android.commonapp.databinding.b3;
import in.swiggy.android.commonapp.databinding.c3;
import in.swiggy.android.commonapp.databinding.d1;
import in.swiggy.android.commonapp.databinding.d5;
import in.swiggy.android.commonapp.databinding.p1;
import in.swiggy.android.commonapp.databinding.q0;
import in.swiggy.android.commonapp.databinding.r0;
import in.swiggy.android.commonapp.databinding.s0;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.commonapp.databinding.s3;
import in.swiggy.android.commonapp.databinding.u0;
import in.swiggy.android.commonapp.databinding.y0;
import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.commonapp.databinding.z2;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.swiggylocation.utils.LocationPermissionState;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.outletselector.model.OutletSelectorBundle;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.ImAddressSelectorItem;
import in.swiggy.dls.componentkit.searchbar.SearchBarItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.mndutils.interfaces.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryFragment f42391a;
    public final Optional b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f42392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commonsui.model.b f42393d;

    public e(DiscoveryFragment discoveryFragment, in.swiggy.android.differentialapps.b bVar, Optional optional, in.swiggy.android.commons.utils.a aVar) {
        discoveryFragment.getClass();
        bVar.getClass();
        optional.getClass();
        aVar.getClass();
        this.f42391a = discoveryFragment;
        this.b = optional;
        this.f42392c = LazyKt.lazy(new in.swiggy.android.dataencryption.c(this, 4));
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void a(String str) {
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void b(in.swiggy.android.commonsui.model.b bVar, BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        AddressSelectorItem addressSelectorItem;
        ImAddressSelectorItem imAddressSelectorItem;
        AddressSelectorItem addressSelectorItem2;
        ImAddressSelectorItem imAddressSelectorItem2;
        if (bVar != null) {
            this.f42393d = bVar;
        }
        androidx.compose.runtime.internal.b bVar2 = r().A;
        bVar2.getClass();
        boolean z = themeType == ThemeType.THEME_TYPE_DARK;
        DiscoveryFragment discoveryFragment = this.f42391a;
        LayoutInflater.Factory activity = discoveryFragment.getActivity();
        in.swiggy.android.discovery.interfaces.h hVar = activity instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity : null;
        if (hVar != null) {
            in.swiggy.android.discovery.usecases.q qVarB1 = discoveryFragment.B1();
            in.swiggy.android.commonsui.model.b bVar3 = this.f42393d;
            ((HomeActivity) hVar).R1(qVarB1, z, bVar3 != null ? bVar3.f32299a : null);
        }
        if (bVar2.m() && (((androidx.databinding.z) bVar2.b) instanceof a1)) {
            boolean zO = in.swiggy.android.dish.dishviewmodels.s.O(discoveryFragment.B1());
            androidx.databinding.z zVar = (androidx.databinding.z) bVar2.b;
            boolean z2 = zVar instanceof a1;
            a1 a1Var = z2 ? (a1) zVar : null;
            androidx.compose.runtime.internal.b bVar4 = a1Var != null ? a1Var.z : null;
            a1 a1Var2 = z2 ? (a1) zVar : null;
            androidx.compose.runtime.internal.b bVar5 = a1Var2 != null ? a1Var2.G : null;
            if (bVar4 != null && bVar4.m()) {
                androidx.databinding.z zVar2 = (androidx.databinding.z) bVar4.b;
                if (zVar2 instanceof q0) {
                    c3 c3Var = ((q0) zVar2).L;
                    if (zO) {
                        if (c3Var != null) {
                            c3Var.j();
                        }
                        if (c3Var != null && (imAddressSelectorItem2 = c3Var.x) != null) {
                            in.swiggy.android.commonsui.model.b bVar6 = this.f42393d;
                            imAddressSelectorItem2.z(bVar6 != null ? bVar6.f32299a : null, z);
                        }
                    } else if (c3Var != null && (addressSelectorItem2 = c3Var.w) != null) {
                        BaseAddressSelectorItem.x(addressSelectorItem2, z, null, 6);
                    }
                    AppCompatImageView appCompatImageView = c3Var != null ? c3Var.y : null;
                    int colorAttr = z ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE.getColorAttr() : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS.getColorAttr();
                    if (appCompatImageView != null) {
                        Resources.Theme theme = appCompatImageView.getContext().getTheme();
                        theme.getClass();
                        appCompatImageView.setColorFilter(appCompatImageView.getContext().getColor(kotlin.jvm.internal.m.O(theme, colorAttr)), PorterDuff.Mode.SRC_ATOP);
                    }
                }
            }
            if (bVar5 == null || !bVar5.m()) {
                return;
            }
            androidx.databinding.z zVar3 = (androidx.databinding.z) bVar5.b;
            if (zVar3 instanceof s0) {
                c3 c3Var2 = ((s0) zVar3).H;
                if (!zO) {
                    if (c3Var2 == null || (addressSelectorItem = c3Var2.w) == null) {
                        return;
                    }
                    BaseAddressSelectorItem.x(addressSelectorItem, z, null, 6);
                    return;
                }
                if (c3Var2 != null) {
                    c3Var2.j();
                }
                if (c3Var2 == null || (imAddressSelectorItem = c3Var2.x) == null) {
                    return;
                }
                in.swiggy.android.commonsui.model.b bVar7 = this.f42393d;
                imAddressSelectorItem.z(bVar7 != null ? bVar7.f32299a : null, z);
            }
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void c() {
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void d(boolean z) {
        SearchBarItem searchBarItem;
        androidx.compose.runtime.internal.b bVar = r().A;
        bVar.getClass();
        if (bVar.m() && (((androidx.databinding.z) bVar.b) instanceof a1)) {
            ArrayList arrayList = new ArrayList();
            androidx.databinding.z zVar = (androidx.databinding.z) bVar.b;
            zVar.getClass();
            a1 a1Var = (a1) zVar;
            androidx.compose.runtime.internal.b bVar2 = a1Var.H;
            androidx.compose.runtime.internal.b bVar3 = a1Var.G;
            androidx.compose.runtime.internal.b bVar4 = a1Var.A;
            androidx.compose.runtime.internal.b bVar5 = a1Var.z;
            if (bVar5.m()) {
                androidx.databinding.z zVar2 = (androidx.databinding.z) bVar5.b;
                if (zVar2 instanceof q0) {
                    zVar2.getClass();
                    q0 q0Var = (q0) zVar2;
                    arrayList.add(q0Var.O);
                    arrayList.add(q0Var.Q);
                }
            }
            if (bVar4.m()) {
                androidx.databinding.z zVar3 = (androidx.databinding.z) bVar4.b;
                if (zVar3 instanceof r0) {
                    zVar3.getClass();
                    arrayList.add(((r0) zVar3).H);
                }
            }
            if (bVar3.m()) {
                androidx.databinding.z zVar4 = (androidx.databinding.z) bVar3.b;
                if (zVar4 instanceof s0) {
                    zVar4.getClass();
                    arrayList.add(((s0) zVar4).L);
                }
            }
            if (bVar2.m()) {
                androidx.databinding.z zVar5 = (androidx.databinding.z) bVar2.b;
                if (zVar5 instanceof u0) {
                    zVar5.getClass();
                    arrayList.add(((u0) zVar5).K);
                }
            }
            boolean z2 = z && !in.swiggy.android.dish.dishviewmodels.s.H(this.f42391a.B1());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                androidx.databinding.z zVar6 = (androidx.databinding.z) ((d1) it.next()).w.b;
                d5 d5Var = zVar6 instanceof d5 ? (d5) zVar6 : null;
                if (d5Var != null && (searchBarItem = d5Var.w) != null) {
                    searchBarItem.q(z2);
                }
            }
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final View e() {
        androidx.databinding.z zVar;
        androidx.databinding.z zVar2;
        androidx.databinding.z zVar3;
        androidx.databinding.z zVar4;
        DiscoveryFragment discoveryFragment = this.f42391a;
        Object obj = discoveryFragment.E1().get();
        obj.getClass();
        Object obj2 = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).K4().get();
        obj2.getClass();
        if (in.swiggy.android.widget.rxcards.viewmodels.rig.o.Y((IFeatureFlags) obj, (in.swiggy.android.repositories.interfaces.a) obj2, in.swiggy.android.dish.dishviewmodels.s.O(discoveryFragment.B1()))) {
            androidx.compose.runtime.internal.b bVar = r().A;
            if (!bVar.m()) {
                bVar = null;
            }
            androidx.databinding.z zVar5 = bVar != null ? (androidx.databinding.z) bVar.b : null;
            a1 a1Var = zVar5 instanceof a1 ? (a1) zVar5 : null;
            if (a1Var != null) {
                androidx.compose.runtime.internal.b bVar2 = a1Var.G;
                if (!bVar2.m()) {
                    bVar2 = null;
                }
                if (bVar2 != null && (zVar4 = (androidx.databinding.z) bVar2.b) != null) {
                    s0 s0Var = zVar4 instanceof s0 ? (s0) zVar4 : null;
                    if (s0Var != null) {
                        return s0Var.M.w;
                    }
                }
                androidx.compose.runtime.internal.b bVar3 = a1Var.H;
                if (!bVar3.m()) {
                    bVar3 = null;
                }
                if (bVar3 != null && (zVar3 = (androidx.databinding.z) bVar3.b) != null) {
                    u0 u0Var = zVar3 instanceof u0 ? (u0) zVar3 : null;
                    if (u0Var != null) {
                        return u0Var.L.w;
                    }
                }
                androidx.compose.runtime.internal.b bVar4 = a1Var.z;
                if (!bVar4.m()) {
                    bVar4 = null;
                }
                if (bVar4 != null && (zVar2 = (androidx.databinding.z) bVar4.b) != null) {
                    q0 q0Var = zVar2 instanceof q0 ? (q0) zVar2 : null;
                    if (q0Var != null) {
                        return q0Var.R.w;
                    }
                }
                androidx.compose.runtime.internal.b bVar5 = a1Var.A;
                if (!bVar5.m()) {
                    bVar5 = null;
                }
                if (bVar5 != null && (zVar = (androidx.databinding.z) bVar5.b) != null) {
                    r0 r0Var = zVar instanceof r0 ? (r0) zVar : null;
                    if (r0Var != null) {
                        return r0Var.J.w;
                    }
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final View g() {
        androidx.compose.runtime.internal.b bVar = r().A;
        bVar.getClass();
        if (bVar.m()) {
            androidx.databinding.z zVar = (androidx.databinding.z) bVar.b;
            if (zVar instanceof a1) {
                a1 a1Var = zVar instanceof a1 ? (a1) zVar : null;
                if (a1Var != null) {
                    return a1Var.D;
                }
                return null;
            }
        }
        return (View) r().A.f6553c;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void h(View view) {
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void i(BottomBarItemThemeConfig bottomBarItemThemeConfig, ThemeType themeType) {
        AddressSelectorItem addressSelectorItem;
        ImAddressSelectorItem imAddressSelectorItem;
        AddressSelectorItem addressSelectorItem2;
        ImAddressSelectorItem imAddressSelectorItem2;
        BottomBarItemThemeConfig bottomBarItemThemeConfigM;
        b3 b3VarS1;
        AddressSelectorItem addressSelectorItem3;
        b3 b3VarS2;
        AddressSelectorItem addressSelectorItem4;
        ImAddressSelectorItem imAddressSelectorItem3;
        androidx.compose.runtime.internal.b bVar = r().A;
        bVar.getClass();
        boolean z = false;
        boolean z2 = themeType == ThemeType.THEME_TYPE_DARK;
        DiscoveryFragment discoveryFragment = this.f42391a;
        LayoutInflater.Factory activity = discoveryFragment.getActivity();
        in.swiggy.android.discovery.interfaces.h hVar = activity instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity : null;
        if (hVar != null) {
            in.swiggy.android.discovery.usecases.q qVarB1 = discoveryFragment.B1();
            HomeActivity homeActivity = (HomeActivity) hVar;
            androidx.databinding.z zVar = (androidx.databinding.z) homeActivity.w1().p0.b;
            a5 a5Var = zVar instanceof a5 ? (a5) zVar : null;
            boolean zD = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) homeActivity.A1().get())).D();
            if (zD) {
                bottomBarItemThemeConfigM = (BottomBarItemThemeConfig) ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).T4().S3().z.b;
                if (bottomBarItemThemeConfigM == null) {
                    bottomBarItemThemeConfigM = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) homeActivity.A1().get())).m();
                }
            } else {
                bottomBarItemThemeConfigM = null;
            }
            if (zD && bottomBarItemThemeConfigM != null && !in.swiggy.android.dish.dishviewmodels.s.O(qVarB1)) {
                z = true;
            }
            if (in.swiggy.android.dish.dishviewmodels.s.O(qVarB1)) {
                if (a5Var != null) {
                    a5Var.j();
                }
                if (a5Var != null) {
                    androidx.databinding.z zVar2 = (androidx.databinding.z) a5Var.C.b;
                    z2 z2Var = zVar2 instanceof z2 ? (z2) zVar2 : null;
                    if (z2Var != null && (imAddressSelectorItem3 = z2Var.w) != null) {
                        BaseAddressSelectorItem.x(imAddressSelectorItem3, z2, null, 6);
                    }
                }
            } else if (qVarB1.c() == BusinessLine.Food) {
                if (a5Var != null) {
                    a5Var.j();
                }
                if (z) {
                    if (a5Var != null && (b3VarS2 = HomeActivity.s1(a5Var)) != null && (addressSelectorItem4 = b3VarS2.w) != null) {
                        addressSelectorItem4.w(bottomBarItemThemeConfigM != null ? bottomBarItemThemeConfigM.getSelectedTextColor() : null, bottomBarItemThemeConfigM != null ? bottomBarItemThemeConfigM.getUnselectedTextColor() : null, z2);
                    }
                } else if (a5Var != null && (b3VarS1 = HomeActivity.s1(a5Var)) != null && (addressSelectorItem3 = b3VarS1.w) != null) {
                    BaseAddressSelectorItem.x(addressSelectorItem3, z2, null, 6);
                }
            } else if (in.swiggy.android.dish.dishviewmodels.s.H(qVarB1)) {
                homeActivity.T1(a5Var, z2, z, bottomBarItemThemeConfigM);
            } else if (in.swiggy.android.dish.dishviewmodels.s.J(qVarB1)) {
                HomeActivity.U1(a5Var, z2, z, bottomBarItemThemeConfigM);
            } else {
                String strI = qVarB1.i();
                if (Intrinsics.e(strI != null ? Boolean.valueOf(com.bumptech.glide.e.E(strI)) : null, Boolean.TRUE)) {
                    HomeActivity.V1(a5Var, z2, z, bottomBarItemThemeConfigM);
                }
            }
        }
        if (bVar.m() && (((androidx.databinding.z) bVar.b) instanceof a1)) {
            boolean zO = in.swiggy.android.dish.dishviewmodels.s.O(discoveryFragment.B1());
            androidx.databinding.z zVar3 = (androidx.databinding.z) bVar.b;
            boolean z3 = zVar3 instanceof a1;
            a1 a1Var = z3 ? (a1) zVar3 : null;
            androidx.compose.runtime.internal.b bVar2 = a1Var != null ? a1Var.z : null;
            a1 a1Var2 = z3 ? (a1) zVar3 : null;
            androidx.compose.runtime.internal.b bVar3 = a1Var2 != null ? a1Var2.G : null;
            if (bVar2 != null && bVar2.m()) {
                androidx.databinding.z zVar4 = (androidx.databinding.z) bVar2.b;
                if (zVar4 instanceof q0) {
                    c3 c3Var = ((q0) zVar4).L;
                    if (zO) {
                        if (c3Var != null) {
                            c3Var.j();
                        }
                        if (c3Var != null && (imAddressSelectorItem2 = c3Var.x) != null) {
                            BaseAddressSelectorItem.x(imAddressSelectorItem2, z2, null, 6);
                        }
                    } else if (c3Var != null && (addressSelectorItem2 = c3Var.w) != null) {
                        BaseAddressSelectorItem.x(addressSelectorItem2, z2, null, 6);
                    }
                    AppCompatImageView appCompatImageView = c3Var != null ? c3Var.y : null;
                    int colorAttr = z2 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE.getColorAttr() : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS.getColorAttr();
                    if (appCompatImageView != null) {
                        Resources.Theme theme = appCompatImageView.getContext().getTheme();
                        theme.getClass();
                        appCompatImageView.setColorFilter(appCompatImageView.getContext().getColor(kotlin.jvm.internal.m.O(theme, colorAttr)), PorterDuff.Mode.SRC_ATOP);
                    }
                }
            }
            if (bVar3 == null || !bVar3.m()) {
                return;
            }
            androidx.databinding.z zVar5 = (androidx.databinding.z) bVar3.b;
            if (zVar5 instanceof s0) {
                c3 c3Var2 = ((s0) zVar5).H;
                if (!zO) {
                    if (c3Var2 == null || (addressSelectorItem = c3Var2.w) == null) {
                        return;
                    }
                    BaseAddressSelectorItem.x(addressSelectorItem, z2, null, 6);
                    return;
                }
                if (c3Var2 != null) {
                    c3Var2.j();
                }
                if (c3Var2 == null || (imAddressSelectorItem = c3Var2.x) == null) {
                    return;
                }
                BaseAddressSelectorItem.x(imAddressSelectorItem, z2, null, 6);
            }
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void j(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar, View view) {
        androidx.compose.runtime.internal.b bVar;
        gVar.getClass();
        DiscoveryFragment discoveryFragment = this.f42391a;
        View view2 = discoveryFragment.getView();
        if (view2 != null) {
            int iN = ((in.swiggy.android.mvvm.services.k) discoveryFragment.H1().get()).n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
            if (!(discoveryFragment.getActivity() instanceof in.swiggy.android.discovery.interfaces.h)) {
                iN += ((in.swiggy.android.mvvm.services.k) discoveryFragment.H1().get()).e();
            }
            Fragment parentFragment = discoveryFragment.getParentFragment();
            DiscoveryWrapperFragment discoveryWrapperFragment = parentFragment instanceof DiscoveryWrapperFragment ? (DiscoveryWrapperFragment) parentFragment : null;
            boolean z = false;
            if (discoveryWrapperFragment != null ? discoveryWrapperFragment.H1().g() : false) {
                iN = ((in.swiggy.android.mvvm.services.k) discoveryFragment.H1().get()).n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                LifecycleOwner parentFragment2 = discoveryFragment.getParentFragment();
                in.swiggy.android.discovery.interfaces.j jVar = parentFragment2 instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment2 : null;
                if (jVar != null) {
                    bVar = ((s1) ((DiscoveryWrapperFragment) jVar).t1()).A;
                    bVar.getClass();
                } else {
                    bVar = null;
                }
                androidx.databinding.z zVar = bVar != null ? (androidx.databinding.z) bVar.b : null;
                p1 p1Var = zVar instanceof p1 ? (p1) zVar : null;
                view = p1Var != null ? p1Var.w : null;
            } else {
                z = true;
            }
            in.swiggy.dls.componentkit.snackbar.helpers.c.d(view2, gVar, view, iN, z).c();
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
        restaurantEntity.getClass();
        str.getClass();
        eVar.getClass();
        function1.getClass();
        Optional optional = this.b;
        if (!optional.isPresent()) {
            optional = null;
        }
        if (optional == null || ((in.swiggy.android.commonapp.navigator.h) optional.get()) == null) {
            return;
        }
        DiscoveryFragment discoveryFragment = this.f42391a;
        discoveryFragment.getClass();
        if (discoveryFragment.isRemoving()) {
            return;
        }
        Restaurant data = restaurantEntity.getData();
        FragmentManager childFragmentManager = discoveryFragment.getChildFragmentManager();
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("MenuOutletSelectorFragment");
        if ((fragmentFindFragmentByTag instanceof MenuOutletSelectorFragment ? (MenuOutletSelectorFragment) fragmentFindFragmentByTag : null) == null) {
            OutletSelectorBundle outletSelectorBundle = new OutletSelectorBundle(Double.valueOf(eVar.f85061a), Double.valueOf(eVar.b), data, str, map);
            MenuOutletSelectorFragment.d2.getClass();
            MenuOutletSelectorFragment menuOutletSelectorFragmentL = in.swiggy.android.commonapp.navigator.e.l(outletSelectorBundle);
            menuOutletSelectorFragmentL.Z1 = new io.ktor.client.plugins.api.c(restaurantEntity, map2, function1);
            menuOutletSelectorFragmentL.show(childFragmentManager, "MenuOutletSelectorFragment");
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final View o() {
        androidx.compose.runtime.internal.b bVar;
        androidx.compose.runtime.internal.b bVar2;
        androidx.compose.runtime.internal.b bVar3 = r().A;
        bVar3.getClass();
        if (bVar3.m()) {
            androidx.databinding.z zVar = (androidx.databinding.z) bVar3.b;
            if (zVar instanceof a1) {
                zVar.getClass();
                androidx.compose.runtime.internal.b bVar4 = ((a1) zVar).z;
                if (bVar4.m()) {
                    androidx.databinding.z zVar2 = (androidx.databinding.z) bVar4.b;
                    if (zVar2 instanceof q0) {
                        zVar2.getClass();
                        return ((q0) zVar2).w;
                    }
                }
            }
        }
        DiscoveryFragment discoveryFragment = this.f42391a;
        LayoutInflater.Factory activity = discoveryFragment.getActivity();
        in.swiggy.android.discovery.interfaces.h hVar = activity instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity : null;
        if (hVar != null) {
            in.swiggy.android.discovery.usecases.q qVarB1 = discoveryFragment.B1();
            androidx.compose.runtime.internal.b bVar5 = ((HomeActivity) hVar).w1().p0;
            if (bVar5.m()) {
                androidx.databinding.z zVar3 = (androidx.databinding.z) bVar5.b;
                a5 a5Var = zVar3 instanceof a5 ? (a5) zVar3 : null;
                if (in.swiggy.android.dish.dishviewmodels.s.H(qVarB1)) {
                    if (a5Var != null && (bVar2 = a5Var.y) != null) {
                        return (View) bVar2.f6553c;
                    }
                } else if (in.swiggy.android.dish.dishviewmodels.s.O(qVarB1) && a5Var != null && (bVar = a5Var.C) != null) {
                    return (View) bVar.f6553c;
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.r
    public final void p(boolean z) {
        androidx.compose.runtime.internal.b bVar;
        DiscoveryFragment discoveryFragment = this.f42391a;
        if (((z0) discoveryFragment.t1()).x.m() && (((androidx.databinding.z) ((z0) discoveryFragment.t1()).x.b) instanceof y0)) {
            androidx.databinding.z zVar = (androidx.databinding.z) ((z0) discoveryFragment.t1()).x.b;
            y0 y0Var = zVar instanceof y0 ? (y0) zVar : null;
            if (y0Var == null || (bVar = y0Var.w) == null || !bVar.m()) {
                return;
            }
            androidx.databinding.z zVar2 = (androidx.databinding.z) bVar.b;
            s3 s3Var = zVar2 instanceof s3 ? (s3) zVar2 : null;
            if (s3Var != null) {
                s3Var.z.e(z, false, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    @Override // in.swiggy.android.mndutils.interfaces.r
    public final View q() {
        LayoutInflater.Factory activity;
        in.swiggy.android.discovery.interfaces.h hVar;
        in.swiggy.android.discovery.usecases.q qVarB1;
        androidx.compose.runtime.internal.b bVar;
        androidx.databinding.z zVar;
        a5 a5Var;
        androidx.databinding.z zVar2;
        b3 b3Var;
        androidx.compose.runtime.internal.b bVar2 = r().A;
        bVar2.getClass();
        DiscoveryFragment discoveryFragment = this.f42391a;
        boolean zL = in.swiggy.android.dish.dishviewmodels.s.L(discoveryFragment.B1());
        if (bVar2.m()) {
            androidx.databinding.z zVar3 = (androidx.databinding.z) bVar2.b;
            if (zVar3 instanceof a1) {
                androidx.compose.runtime.internal.b bVar3 = ((a1) zVar3).z;
                bVar3.getClass();
                if (bVar3.m()) {
                    androidx.databinding.z zVar4 = (androidx.databinding.z) bVar3.b;
                    if (zVar4 instanceof q0) {
                        q0 q0Var = (q0) zVar4;
                        if (zL) {
                            return q0Var.w;
                        }
                    } else {
                        activity = discoveryFragment.getActivity();
                        if (activity instanceof in.swiggy.android.discovery.interfaces.h) {
                            hVar = (in.swiggy.android.discovery.interfaces.h) activity;
                        } else {
                            hVar = null;
                        }
                        if (hVar != null) {
                            qVarB1 = discoveryFragment.B1();
                            bVar = ((HomeActivity) hVar).w1().p0;
                            if (bVar.m()) {
                                zVar = (androidx.databinding.z) bVar.b;
                                if (zVar instanceof a5) {
                                    a5Var = (a5) zVar;
                                } else {
                                    a5Var = null;
                                }
                                if (in.swiggy.android.dish.dishviewmodels.s.L(qVarB1) && a5Var != null) {
                                    zVar2 = (androidx.databinding.z) a5Var.A.b;
                                    if (zVar2 instanceof b3) {
                                        b3Var = (b3) zVar2;
                                    } else {
                                        b3Var = null;
                                    }
                                    if (b3Var != null) {
                                        return b3Var.f10142e;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    activity = discoveryFragment.getActivity();
                    if (activity instanceof in.swiggy.android.discovery.interfaces.h) {
                        hVar = (in.swiggy.android.discovery.interfaces.h) activity;
                    } else {
                        hVar = null;
                    }
                    if (hVar != null) {
                        qVarB1 = discoveryFragment.B1();
                        bVar = ((HomeActivity) hVar).w1().p0;
                        if (bVar.m()) {
                            zVar = (androidx.databinding.z) bVar.b;
                            if (zVar instanceof a5) {
                                a5Var = (a5) zVar;
                            } else {
                                a5Var = null;
                            }
                            if (in.swiggy.android.dish.dishviewmodels.s.L(qVarB1)) {
                                zVar2 = (androidx.databinding.z) a5Var.A.b;
                                if (zVar2 instanceof b3) {
                                    b3Var = (b3) zVar2;
                                } else {
                                    b3Var = null;
                                }
                                if (b3Var != null) {
                                    return b3Var.f10142e;
                                }
                            }
                        }
                    }
                }
            } else {
                activity = discoveryFragment.getActivity();
                if (activity instanceof in.swiggy.android.discovery.interfaces.h) {
                    hVar = (in.swiggy.android.discovery.interfaces.h) activity;
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    qVarB1 = discoveryFragment.B1();
                    bVar = ((HomeActivity) hVar).w1().p0;
                    if (bVar.m()) {
                        zVar = (androidx.databinding.z) bVar.b;
                        if (zVar instanceof a5) {
                            a5Var = (a5) zVar;
                        } else {
                            a5Var = null;
                        }
                        if (in.swiggy.android.dish.dishviewmodels.s.L(qVarB1)) {
                            zVar2 = (androidx.databinding.z) a5Var.A.b;
                            if (zVar2 instanceof b3) {
                                b3Var = (b3) zVar2;
                            } else {
                                b3Var = null;
                            }
                            if (b3Var != null) {
                                return b3Var.f10142e;
                            }
                        }
                    }
                }
            }
        } else {
            activity = discoveryFragment.getActivity();
            if (activity instanceof in.swiggy.android.discovery.interfaces.h) {
                hVar = (in.swiggy.android.discovery.interfaces.h) activity;
            } else {
                hVar = null;
            }
            if (hVar != null) {
                qVarB1 = discoveryFragment.B1();
                bVar = ((HomeActivity) hVar).w1().p0;
                if (bVar.m()) {
                    zVar = (androidx.databinding.z) bVar.b;
                    if (zVar instanceof a5) {
                        a5Var = (a5) zVar;
                    } else {
                        a5Var = null;
                    }
                    if (in.swiggy.android.dish.dishviewmodels.s.L(qVarB1)) {
                        zVar2 = (androidx.databinding.z) a5Var.A.b;
                        if (zVar2 instanceof b3) {
                            b3Var = (b3) zVar2;
                        } else {
                            b3Var = null;
                        }
                        if (b3Var != null) {
                            return b3Var.f10142e;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final z0 r() {
        return (z0) this.f42392c.getF87262a();
    }
}
