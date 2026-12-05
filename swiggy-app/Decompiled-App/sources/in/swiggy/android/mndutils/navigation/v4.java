package in.swiggy.android.mndutils.navigation;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.offer.halfcard.OfferHalfCardFragment;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment;
import in.swiggy.android.searchresults.instamart.ui.IMFeedbackFragment;
import in.swiggy.android.searchresults.instamartoos.OutOfStockFragment;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import in.swiggy.android.tejas.im.feedback.data.IMFeedback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v4 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57408a;
    public final /* synthetic */ w4 b;

    public /* synthetic */ v4(w4 w4Var, int i2) {
        this.f57408a = i2;
        this.b = w4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        in.swiggy.android.discovery.helpers.a aVarU4;
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        in.swiggy.android.discovery.usecases.y yVarS4;
        in.swiggy.android.commonapp.navigator.c cVarE;
        FragmentManager parentFragmentManager;
        in.swiggy.android.feature.search.v vVar;
        FragmentManager supportFragmentManager;
        int i2 = this.f57408a;
        boolean z = true;
        w4 w4Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) obj;
                eVar.getClass();
                in.swiggy.android.mndutils.interfaces.s sVar = w4Var.f57418e;
                in.swiggy.android.discovery.services.o oVar = (in.swiggy.android.discovery.services.o) sVar;
                oVar.getClass();
                Fragment fragment = oVar.f42409a;
                HomeActivity homeActivityQ = in.swiggy.android.widget.list.expandable.cta.di.a.Q(fragment);
                if (homeActivityQ != null) {
                    homeActivityQ.H1(eVar);
                }
                CollectionActivity collectionActivityP = in.swiggy.android.widget.list.expandable.cta.di.a.P(fragment);
                if (collectionActivityP != null) {
                    LifecycleOwner lifecycleOwnerFindFragmentByTag = collectionActivityP.getSupportFragmentManager().findFragmentByTag("DiscoveryFragment");
                    if (lifecycleOwnerFindFragmentByTag instanceof in.swiggy.android.discovery.interfaces.c) {
                        DiscoveryFragment discoveryFragment = (DiscoveryFragment) ((in.swiggy.android.discovery.interfaces.c) lifecycleOwnerFindFragmentByTag);
                        discoveryFragment.getClass();
                        ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).s4().k4(eVar);
                    }
                    LifecycleOwner lifecycleOwnerFindFragmentByTag2 = collectionActivityP.getSupportFragmentManager().findFragmentByTag("DisoveryWrapperFragment");
                    if (lifecycleOwnerFindFragmentByTag2 instanceof in.swiggy.android.discovery.interfaces.j) {
                        DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerFindFragmentByTag2);
                        discoveryWrapperFragment.getClass();
                        Fragment fragmentC = discoveryWrapperFragment.H1().c();
                        DiscoveryFragment discoveryFragment2 = fragmentC instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC : null;
                        if (discoveryFragment2 != null && (kVar = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment2.u1()) != null && (yVarS4 = kVar.s4()) != null) {
                            yVarS4.k4(eVar);
                        }
                    }
                    dagger.a aVar = collectionActivityP.G;
                    if (aVar == null) {
                        Intrinsics.l("locationBasedFeaturesHandler");
                        throw null;
                    }
                    ((in.swiggy.android.feature.home.helpers.c) aVar.get()).a();
                }
                HomeActivity homeActivityQ2 = in.swiggy.android.widget.list.expandable.cta.di.a.Q(fragment);
                if (homeActivityQ2 != null && (wVarV1 = homeActivityQ2.v1()) != null && (aVarU4 = wVarV1.U4()) != null) {
                    aVarU4.f42001l = true;
                }
                ((in.swiggy.android.discovery.services.o) sVar).s();
                return Unit.f87273a;
            case 1:
                u4 u4Var = (u4) obj;
                u4Var.getClass();
                w4Var.a(u4Var);
                return Unit.f87273a;
            case 2:
                in.swiggy.android.discovery.services.a aVar2 = w4Var.b;
                in.swiggy.android.mndutils.interfaces.s sVar2 = w4Var.f57418e;
                u4 u4Var2 = (u4) obj;
                u4Var2.getClass();
                if (u4Var2 instanceof r0) {
                    r0 r0Var = (r0) u4Var2;
                    String str = r0Var.f57366a;
                    if (utils.a.c(str)) {
                        Pair pairD = utils.a.d(str);
                        String str2 = (String) pairD.f87263a;
                        String str3 = (String) pairD.b;
                        in.swiggy.android.discovery.services.o oVar2 = (in.swiggy.android.discovery.services.o) w4Var.f57415a.f57426a;
                        FragmentActivity activity = oVar2.f42409a.getActivity();
                        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                            dagger.a aVar3 = oVar2.D;
                            if (aVar3 == null) {
                                Intrinsics.l("voucherFragmentLauncher");
                                throw null;
                            }
                            ((in.swiggy.android.dovoucher.fragments.c) aVar3.get()).getClass();
                            VoucherDetailCardFragment voucherDetailCardFragment = new VoucherDetailCardFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("voucherId", str2);
                            bundle.putString("brandId", str3);
                            voucherDetailCardFragment.setArguments(bundle);
                            androidx.fragment.app.q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
                            q1VarBeginTransaction.g(0, voucherDetailCardFragment, "VoucherDetailDialog", 1);
                            q1VarBeginTransaction.f();
                        }
                    } else {
                        aVar2.c(str, r0Var.f57367c, r0Var.b);
                    }
                } else if (u4Var2 instanceof p0) {
                    aVar2.a(((p0) u4Var2).f57352a);
                } else if (u4Var2 instanceof s0) {
                    aVar2.d();
                } else if (u4Var2 instanceof w0) {
                    aVar2.c("swiggy://dislike", null, null);
                } else if (u4Var2 instanceof f1) {
                    f1 f1Var = (f1) u4Var2;
                    aVar2.h(f1Var.f57264a, f1Var.b, f1Var.f57265c, f1Var.f57266d);
                } else if (u4Var2 instanceof k1) {
                    aVar2.i();
                } else if (u4Var2 instanceof s1) {
                    aVar2.j();
                } else if (u4Var2 instanceof u1) {
                    aVar2.k(((u1) u4Var2).f57396a);
                } else if (u4Var2 instanceof q1) {
                    aVar2.n(((q1) u4Var2).f57359a);
                } else if (u4Var2 instanceof c1) {
                    c1 c1Var = (c1) u4Var2;
                    aVar2.e(c1Var.f57239a, c1Var.b);
                } else if (u4Var2 instanceof d3) {
                    aVar2.o(((d3) u4Var2).f57250a);
                } else if (u4Var2 instanceof o2) {
                    String str4 = ((o2) u4Var2).f57348a;
                    WeakReference weakReference = aVar2.f42376f;
                    Fragment fragment2 = (Fragment) weakReference.get();
                    Object activity2 = fragment2 != null ? fragment2.getActivity() : null;
                    if (activity2 instanceof in.swiggy.android.apputils.interfaces.e) {
                        ((in.swiggy.android.apputils.interfaces.e) activity2).B(str4);
                    } else if (weakReference.get() instanceof in.swiggy.android.apputils.interfaces.e) {
                        Object obj2 = weakReference.get();
                        obj2.getClass();
                        ((in.swiggy.android.apputils.interfaces.e) obj2).B(str4);
                    }
                } else if (u4Var2 instanceof o) {
                    String str5 = ((o) u4Var2).f57343a;
                    in.swiggy.android.discovery.services.o oVar3 = (in.swiggy.android.discovery.services.o) sVar2;
                    oVar3.getClass();
                    Fragment fragment3 = oVar3.f42409a;
                    SearchFragment searchFragment = fragment3 instanceof SearchFragment ? (SearchFragment) fragment3 : null;
                    if (searchFragment != null && (vVar = (in.swiggy.android.feature.search.v) searchFragment.u1()) != null && vVar.Q != null) {
                        vVar.c5().O2.m4(str5);
                    }
                } else if (u4Var2 instanceof x1) {
                    OfferHalfCardInfo offerHalfCardInfo = ((x1) u4Var2).f57420a;
                    aVar2.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelable("offer_data", offerHalfCardInfo);
                    OfferHalfCardFragment offerHalfCardFragment = new OfferHalfCardFragment();
                    offerHalfCardFragment.setArguments(bundle2);
                    Fragment fragment4 = (Fragment) aVar2.f42376f.get();
                    if (fragment4 != null && (parentFragmentManager = fragment4.getParentFragmentManager()) != null) {
                        in.swiggy.android.dodineoutwidgets.di.a.M(offerHalfCardFragment, parentFragmentManager, "OfferHalfCardFragment", false);
                    }
                } else if (u4Var2 instanceof g2) {
                    g2 g2Var = (g2) u4Var2;
                    ((in.swiggy.android.discovery.services.o) sVar2).i0(g2Var.f57282a, g2Var.b, g2Var.f57283c, g2Var.f57284d);
                } else if (u4Var2 instanceof f2) {
                    f2 f2Var = (f2) u4Var2;
                    ((in.swiggy.android.discovery.services.o) sVar2).h0(f2Var.f57267a, f2Var.f57268c, f2Var.b, f2Var.f57269d, f2Var.f57270e);
                } else if (u4Var2 instanceof e2) {
                    IMFeedback iMFeedback = ((e2) u4Var2).f57256a;
                    in.swiggy.android.discovery.services.o oVar4 = (in.swiggy.android.discovery.services.o) sVar2;
                    oVar4.getClass();
                    Fragment fragment5 = oVar4.f42409a;
                    if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment5)) {
                        FragmentManager childFragmentManager = fragment5.getChildFragmentManager();
                        IMFeedbackFragment.a2.getClass();
                        String str6 = IMFeedbackFragment.c2;
                        if (childFragmentManager.findFragmentByTag(str6) == null) {
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelable("im_feedback_data", iMFeedback);
                            IMFeedbackFragment iMFeedbackFragment = new IMFeedbackFragment();
                            iMFeedbackFragment.Z1.C(iMFeedbackFragment, IMFeedbackFragment.b2[0], bundle3);
                            in.swiggy.android.dodineoutwidgets.di.a.M(iMFeedbackFragment, fragment5.getChildFragmentManager(), str6, false);
                        }
                    }
                } else if (u4Var2 instanceof h2) {
                    h2 h2Var = (h2) u4Var2;
                    ((in.swiggy.android.discovery.services.o) sVar2).k0(h2Var.f57292a, h2Var.b, h2Var.f57293c);
                } else if (u4Var2 instanceof q3) {
                    ToolTipTargetData toolTipTargetData = ((q3) u4Var2).f57363a;
                    in.swiggy.android.discovery.services.o oVar5 = (in.swiggy.android.discovery.services.o) sVar2;
                    oVar5.getClass();
                    toolTipTargetData.getClass();
                    in.swiggy.android.commonapp.navigator.c cVarE2 = oVar5.E();
                    if (cVarE2 != null) {
                        Fragment fragment6 = oVar5.f42409a;
                        DiscoveryFragment discoveryFragment3 = fragment6 instanceof DiscoveryFragment ? (DiscoveryFragment) fragment6 : null;
                        if ((discoveryFragment3 != null ? discoveryFragment3.B1().c() : null) != BusinessLine.Instamart) {
                            dagger.a aVar4 = oVar5.p;
                            if (aVar4 == null) {
                                Intrinsics.l("appBuildDetails");
                                throw null;
                            }
                            if (!com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar4.get())).a())) {
                                z = false;
                            }
                        }
                        cVarE2.c(fragment6, z, toolTipTargetData);
                    }
                } else if (u4Var2 instanceof r) {
                    in.swiggy.android.discovery.services.o oVar6 = (in.swiggy.android.discovery.services.o) sVar2;
                    in.swiggy.android.commonapp.navigator.c cVarE3 = oVar6.E();
                    if (cVarE3 != null) {
                        cVarE3.a(oVar6.f42409a);
                    }
                } else if (u4Var2 instanceof x3) {
                    x3 x3Var = (x3) u4Var2;
                    String str7 = x3Var.f57422a;
                    List list = x3Var.b;
                    String str8 = x3Var.f57423c;
                    ArrayList arrayList = x3Var.f57424d;
                    HashMap map = x3Var.f57425e;
                    in.swiggy.android.discovery.services.o oVar7 = (in.swiggy.android.discovery.services.o) sVar2;
                    oVar7.getClass();
                    Fragment fragment7 = oVar7.f42409a;
                    if (in.swiggy.android.dodineoutwidgets.di.a.z(fragment7) && fragment7.getChildFragmentManager().findFragmentByTag("OutOfStockFragment") == null) {
                        OutOfStockFragment outOfStockFragment = new OutOfStockFragment();
                        Bundle bundle4 = new Bundle();
                        in.swiggy.android.instamart_widgets.di.a.F(bundle4, EntityTileTextContainer.TITLE, str7);
                        in.swiggy.android.instamart_widgets.di.a.F(bundle4, "itemType", str8);
                        if (map != null) {
                            in.swiggy.android.instamart_widgets.di.a.F(bundle4, "parentWidgetData", map);
                        }
                        if (arrayList != null) {
                            in.swiggy.android.instamart_widgets.di.a.F(bundle4, "parentData", arrayList);
                        }
                        outOfStockFragment.setArguments(bundle4);
                        outOfStockFragment.a2 = list;
                        MvvmBottomSheetDialogFragment.I1(outOfStockFragment);
                        in.swiggy.android.dodineoutwidgets.di.a.M(outOfStockFragment, fragment7.getChildFragmentManager(), "OutOfStockFragment", false);
                    }
                } else if (u4Var2 instanceof z3) {
                    z3 z3Var = (z3) u4Var2;
                    IMProductWithAnalytics iMProductWithAnalytics = z3Var.f57438a;
                    ArrayList arrayList2 = z3Var.b;
                    HashMap map2 = z3Var.f57439c;
                    List<in.swiggy.android.mndutils.model.j> list2 = z3Var.f57440d;
                    in.swiggy.android.discovery.services.o oVar8 = (in.swiggy.android.discovery.services.o) sVar2;
                    oVar8.getClass();
                    list2.getClass();
                    if (oVar8.E() != null) {
                        Fragment fragment8 = oVar8.f42409a;
                        fragment8.getClass();
                        for (in.swiggy.android.mndutils.model.j jVar : list2) {
                            View view = jVar.b;
                            String str9 = jVar.f57218a;
                            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
                            androidx.core.view.o0.n(view, str9);
                        }
                        int i3 = QuickOverlayActivity.L;
                        FragmentActivity fragmentActivityRequireActivity = fragment8.requireActivity();
                        fragmentActivityRequireActivity.getClass();
                        com.google.android.gms.measurement.internal.x.t(fragmentActivityRequireActivity, iMProductWithAnalytics, iMProductWithAnalytics.getItem().getProductId(), arrayList2, map2, list2);
                    }
                } else if (u4Var2 instanceof n3) {
                    n3 n3Var = (n3) u4Var2;
                    String str10 = n3Var.f57341a;
                    String str11 = n3Var.b;
                    in.swiggy.android.discovery.services.o oVar9 = (in.swiggy.android.discovery.services.o) sVar2;
                    Fragment fragment9 = oVar9.f42409a;
                    FragmentActivity activity3 = fragment9.getActivity();
                    if (activity3 != null && !activity3.isDestroyed() && !activity3.isFinishing() && fragment9.getView() != null && fragment9.isAdded() && (cVarE = oVar9.E()) != null && in.swiggy.android.dodineoutwidgets.di.a.z(fragment9)) {
                        if (cVarE.f31353e == null) {
                            Intrinsics.l("multiVariantImageHalfCardNavigator");
                            throw null;
                        }
                        FragmentManager parentFragmentManager2 = fragment9.getParentFragmentManager();
                        parentFragmentManager2.getClass();
                        in.swiggy.android.imOverlay.multivariant.a.a(parentFragmentManager2, str11, str10);
                    }
                } else if (u4Var2 instanceof k3) {
                    k3 k3Var = (k3) u4Var2;
                    IMProductWithAnalytics iMProductWithAnalytics2 = k3Var.f57314a;
                    ArrayList arrayList3 = k3Var.b;
                    HashMap map3 = k3Var.f57315c;
                    List list3 = k3Var.f57316d;
                    boolean z2 = k3Var.f57317e;
                    in.swiggy.android.discovery.services.o oVar10 = (in.swiggy.android.discovery.services.o) sVar2;
                    oVar10.getClass();
                    list3.getClass();
                    if (oVar10.E() != null) {
                        Fragment fragment10 = oVar10.f42409a;
                        fragment10.getClass();
                        FragmentActivity activity4 = fragment10.getActivity();
                        if (activity4 != null && !activity4.isDestroyed() && !activity4.isFinishing() && fragment10.getView() != null && fragment10.isAdded()) {
                            int i4 = IMPdpActivity.C;
                            FragmentActivity fragmentActivityRequireActivity2 = fragment10.requireActivity();
                            fragmentActivityRequireActivity2.getClass();
                            in.swiggy.android.commonapp.navigator.e.w(fragmentActivityRequireActivity2, iMProductWithAnalytics2, iMProductWithAnalytics2.getItem().getProductId(), arrayList3, map3, list3, z2, null, 0);
                        }
                    }
                } else if (u4Var2 instanceof m0) {
                    ((in.swiggy.android.discovery.services.o) sVar2).P(((m0) u4Var2).f57326a);
                } else if (u4Var2 instanceof f4) {
                    f4 f4Var = (f4) u4Var2;
                    ((in.swiggy.android.discovery.services.o) sVar2).V0(f4Var.f57272a, f4Var.b, f4Var.f57273c, f4Var.f57274d, f4Var.f57275e, f4Var.f57276f, f4Var.f57277g, f4Var.f57278h);
                } else if (u4Var2 instanceof v3) {
                    ((in.swiggy.android.discovery.services.o) sVar2).Q0(((v3) u4Var2).f57407a);
                } else if (u4Var2 instanceof j1) {
                    ((in.swiggy.android.discovery.services.o) sVar2).Z(((j1) u4Var2).f57305a);
                } else if (u4Var2 instanceof t4) {
                    ((in.swiggy.android.discovery.services.o) sVar2).l1(((t4) u4Var2).f57387a);
                } else if (u4Var2 instanceof c2) {
                    c2 c2Var = (c2) u4Var2;
                    ProductCardWidgetDataModel productCardWidgetDataModel = c2Var.f57240a;
                    List list4 = c2Var.b;
                    in.swiggy.android.discovery.services.o oVar11 = (in.swiggy.android.discovery.services.o) sVar2;
                    oVar11.getClass();
                    list4.getClass();
                    in.swiggy.android.commonapp.navigator.c cVarE4 = oVar11.E();
                    if (cVarE4 != null) {
                        cVarE4.b(oVar11.f42409a, productCardWidgetDataModel, list4);
                    }
                } else if (u4Var2 instanceof d2) {
                    ((in.swiggy.android.discovery.services.o) sVar2).f0(((d2) u4Var2).f57249a);
                }
                return Unit.f87273a;
            case 3:
                m0 m0Var = (m0) obj;
                m0Var.getClass();
                ((in.swiggy.android.discovery.services.o) w4Var.f57418e).P(m0Var.f57326a);
                return Unit.f87273a;
            case 4:
                u4 u4Var3 = (u4) obj;
                u4Var3.getClass();
                w4Var.a(u4Var3);
                return Unit.f87273a;
            case 5:
                u4 u4Var4 = (u4) obj;
                u4Var4.getClass();
                w4Var.a(u4Var4);
                return Unit.f87273a;
            default:
                u4 u4Var5 = (u4) obj;
                u4Var5.getClass();
                w4Var.a(u4Var5);
                return Unit.f87273a;
        }
    }
}
