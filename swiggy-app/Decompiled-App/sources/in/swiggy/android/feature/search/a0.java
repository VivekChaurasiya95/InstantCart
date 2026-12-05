package in.swiggy.android.feature.search;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModePopupInfo;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50160a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a0(Object obj, int i2) {
        this.f50160a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BusinessLine businessLine;
        BusinessLineType businessLineTypeL;
        int i2 = this.f50160a;
        in.swiggy.android.vegmode.f fVar = in.swiggy.android.vegmode.f.f68137a;
        in.swiggy.android.vegmode.d dVar = in.swiggy.android.vegmode.d.f68132a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                e0 e0Var = (e0) obj2;
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                ((in.swiggy.android.smart_filters.j) e0Var.X().get()).f64476m.f64463l.invoke(num);
                f fVarO = e0Var.o();
                fVarO.p = iIntValue;
                if (fVarO.f50255j.b) {
                    ((SearchItemsActionManager$guidedSearchUiCoordinator$2$6) fVarO.f50252g).invoke(num);
                }
                return Unit.f87273a;
            case 1:
                e0 e0Var2 = (e0) obj2;
                BusinessLineType businessLineType = (BusinessLineType) obj;
                e0Var2.y1 = businessLineType;
                e0Var2.A1 = businessLineType;
                if (businessLineType != null) {
                    in.swiggy.android.searchlanding.y yVar = e0Var2.O2;
                    int i3 = in.swiggy.android.utils.o.f68082a[businessLineType.ordinal()];
                    if (i3 == 1) {
                        businessLine = BusinessLine.Food;
                    } else if (i3 == 2) {
                        businessLine = BusinessLine.Instamart;
                    } else if (i3 == 3) {
                        businessLine = BusinessLine.Dineout;
                    } else if (i3 == 4) {
                        businessLine = BusinessLine.Events;
                    } else {
                        if (i3 != 5) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        businessLine = BusinessLine.Gifting;
                    }
                    yVar.n4(businessLine);
                    e0Var2.L().u();
                } else {
                    if (((Stack) e0Var2.q2.f4070d).size() > 1) {
                        e0Var2.c(false);
                    }
                    e0Var2.D0(in.swiggy.android.searchkit.j.f63590c);
                    ((SearchFragmentViewModel$init$4) e0Var2.b).invoke(new in.swiggy.android.searchcommons.o(EmptyList.f87280a, 0, 0, null, false, false, false, 126));
                }
                return Unit.f87273a;
            case 2:
                e0 e0Var3 = (e0) obj2;
                BusinessLine businessLine2 = (BusinessLine) obj;
                if (businessLine2 == null || (businessLineTypeL = in.swiggy.android.utils.m.l(businessLine2)) == null) {
                    return Unit.f87273a;
                }
                e0Var3.y1 = businessLineTypeL;
                return Unit.f87273a;
            case 3:
                e0 e0Var4 = (e0) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                dagger.a aVar = e0Var4.e1;
                if (!zBooleanValue) {
                    if (aVar == null) {
                        Intrinsics.l("storeIdRepository");
                        throw null;
                    }
                    in.swiggy.android.instamart.repository.k kVar = (in.swiggy.android.instamart.repository.k) aVar.get();
                    StoreType storeType = StoreType.SECONDARY;
                    String strF = kVar.f(storeType);
                    return strF == null ? e0Var4.Z(storeType) : strF;
                }
                if (aVar == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                Object obj3 = aVar.get();
                obj3.getClass();
                StoreType storeType2 = StoreType.PRIMARY;
                String strF2 = ((in.swiggy.android.instamart.repository.k) obj3).f(storeType2);
                return strF2 == null ? e0Var4.Z(storeType2) : strF2;
            case 4:
                e0 e0Var5 = (e0) obj2;
                in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.h) obj;
                hVar.getClass();
                in.swiggy.android.searchpagecommons.interfaces.a aVar2 = e0Var5.f50234a;
                VegModePopupInfo vegModePopupInfoB = hVar.b();
                a0 a0Var = new a0(e0Var5, 7);
                in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) aVar2;
                lVar.getClass();
                vegModePopupInfoB.getClass();
                if (lVar.J() != null) {
                    in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f12629a;
                    mVar.getClass();
                    Activity activity = mVar.getActivity();
                    AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                    if (appCompatActivity != null && in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
                        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("VegPopupSelectionFragment");
                        VegPopupSelectionFragment vegPopupSelectionFragment = fragmentFindFragmentByTag instanceof VegPopupSelectionFragment ? (VegPopupSelectionFragment) fragmentFindFragmentByTag : null;
                        if (vegPopupSelectionFragment == null) {
                            vegPopupSelectionFragment = new VegPopupSelectionFragment();
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("popup_data", vegModePopupInfoB);
                            bundle.putBoolean("is_gourmet_dark", false);
                            bundle.putString("veg_selection_result_key", "veg_selection_result");
                            vegPopupSelectionFragment.setArguments(bundle);
                        }
                        if (!vegPopupSelectionFragment.isAdded()) {
                            in.swiggy.android.dodineoutwidgets.di.a.M(vegPopupSelectionFragment, supportFragmentManager, "VegPopupSelectionFragment", true);
                        }
                        in.swiggy.android.widget.multisizemxn.item.n.H(vegPopupSelectionFragment, "veg_selection_result", new androidx.compose.animation.core.g0(a0Var, 28));
                    }
                }
                return Unit.f87273a;
            case 5:
                e0 e0Var6 = (e0) obj2;
                in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar2 = (in.swiggy.android.tejas.feature.home.model.primaryfilter.h) obj;
                hVar2.getClass();
                ((in.swiggy.android.clusterwidget.usecase.a) e0Var6.n2.getF87262a()).d(hVar2.c());
                e0Var6.o0();
                q0 q0Var = in.swiggy.android.vegmode.e.f68133a;
                in.swiggy.android.vegmode.e.d(dVar);
                in.swiggy.android.vegmode.e.d(fVar);
                return Unit.f87273a;
            case 6:
                e0 e0Var7 = (e0) obj2;
                Integer num2 = (Integer) obj;
                num2.getClass();
                Integer num3 = e0Var7.o().f50255j.b ? num2 : null;
                e0Var7.I2.f(num3 != null ? num3.intValue() : 0);
                return Unit.f87273a;
            case 7:
                e0 e0Var8 = (e0) obj2;
                String str = (String) obj;
                str.getClass();
                Lazy lazy = e0Var8.n2;
                ((in.swiggy.android.clusterwidget.usecase.a) lazy.getF87262a()).d(str);
                if (Intrinsics.e(((in.swiggy.android.clusterwidget.usecase.a) lazy.getF87262a()).f31294e, "pureveg")) {
                    e0Var8.a0().f(VegModeToggleState.PURE_VEG);
                } else {
                    e0Var8.a0().f(VegModeToggleState.VEG);
                }
                e0Var8.o0();
                q0 q0Var2 = in.swiggy.android.vegmode.e.f68133a;
                in.swiggy.android.vegmode.e.d(dVar);
                in.swiggy.android.vegmode.e.d(fVar);
                return Unit.f87273a;
            case 8:
                e0 e0Var9 = (e0) obj2;
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                if (in.swiggy.android.discovery.perf.a.f42284a.compareAndSet(true, false)) {
                    dagger.a aVar3 = e0Var9.C0;
                    if (aVar3 == null) {
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    }
                    ((in.swiggy.android.analytics.newrelic.b) aVar3.get()).c("im_home_search_bar_to_presearch_rendered", p0.i(new Pair("status", "success"), new Pair("im_cache_used", bool)));
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.searchkit.l lVar2 = (in.swiggy.android.searchkit.l) obj;
                lVar2.getClass();
                ((x) obj2).b(lVar2);
                return Unit.f87273a;
        }
    }
}
