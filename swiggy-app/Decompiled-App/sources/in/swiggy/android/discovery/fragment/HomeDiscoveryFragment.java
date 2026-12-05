package in.swiggy.android.discovery.fragment;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.activity.i0;
import androidx.camera.camera2.internal.f2;
import androidx.compose.material.k0;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.z1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.appbar.AppBarLayout;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.databinding.f0;
import in.swiggy.android.databinding.p0;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.pageviewmodels.c0;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.feature.appUpdate.AppUpdatePopupState;
import in.swiggy.android.mndutils.enums.LocationHalfCardAction;
import in.swiggy.android.mndutils.navigation.w1;
import in.swiggy.android.mndutils.navigation.w4;
import in.swiggy.android.mndutils.navigation.x4;
import in.swiggy.android.splashcommon.models.InitialSplashPage;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u00102\u00020\u00112\u00020\u0012B\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/discovery/fragment/HomeDiscoveryFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/discovery/pageviewmodels/c0;", "Lin/swiggy/android/databinding/f0;", "Lin/swiggy/android/mndutils/interfaces/u;", "Lin/swiggy/android/mndutils/interfaces/v;", "Lin/swiggy/android/bottombar/interfaces/d;", "Lin/swiggy/android/bottombar/interfaces/b;", "Lin/swiggy/android/feature/address/dormantNudges/f;", "Lin/swiggy/android/swiggylynx/interfaces/a;", "Lin/swiggy/android/feature/address/smartNudges/a;", "Lin/swiggy/android/commonsui/view/q;", "Lin/swiggy/android/discovery/utils/locationdefaulting/a;", "Lin/swiggy/android/clusterwidget/masthead/e;", "Lin/swiggy/android/apputils/interfaces/b;", "Lin/swiggy/android/apputils/interfaces/g;", "Lin/swiggy/android/discovery/permissions/pushnotification/e;", "Lin/swiggy/android/discovery/interfaces/e;", "Lin/swiggy/android/bottombar/interfaces/e;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HomeDiscoveryFragment extends BaseFragment implements in.swiggy.android.mndutils.interfaces.u, in.swiggy.android.mndutils.interfaces.v, in.swiggy.android.bottombar.interfaces.d, in.swiggy.android.bottombar.interfaces.b, in.swiggy.android.feature.address.dormantNudges.f, in.swiggy.android.swiggylynx.interfaces.a, in.swiggy.android.feature.address.smartNudges.a, in.swiggy.android.commonsui.view.q, in.swiggy.android.discovery.utils.locationdefaulting.a, in.swiggy.android.clusterwidget.masthead.e, in.swiggy.android.apputils.interfaces.b, in.swiggy.android.apputils.interfaces.g, in.swiggy.android.discovery.permissions.pushnotification.e, in.swiggy.android.discovery.interfaces.e, in.swiggy.android.bottombar.interfaces.e {
    public static final /* synthetic */ int W1 = 0;
    public in.swiggy.android.deeplink.c A0;
    public final ViewModelLazy A1;
    public in.swiggy.android.commoninterfaces.a C0;
    public final in.swiggy.android.permission.e C1;
    public final in.swiggy.android.permission.gps.d T1;
    public final l U1;
    public final in.swiggy.android.permission.e V1;
    public x4 c0;
    public in.swiggy.android.fragmentservices.impl.e c1;
    public io.reactivex.disposables.a e1;
    public in.swiggy.android.discovery.contextualtrigger.triggers.l g1;
    public in.swiggy.android.discovery.services.a p0;
    public in.swiggy.android.searchresults.f p1;
    public final ViewModelLazy x1;
    public in.swiggy.android.mndutils.interfaces.t y1;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.HomeDiscoveryFragment$onViewCreated$7, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.HomeDiscoveryFragment$onViewCreated$7", f = "HomeDiscoveryFragment.kt", l = {268}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass7 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41907a;

        /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.HomeDiscoveryFragment$onViewCreated$7$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.HomeDiscoveryFragment$onViewCreated$7$1", f = "HomeDiscoveryFragment.kt", l = {270}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41908a;
            public final /* synthetic */ HomeDiscoveryFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(HomeDiscoveryFragment homeDiscoveryFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = homeDiscoveryFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass1(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f41908a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
                    HomeDiscoveryFragment homeDiscoveryFragment = this.b;
                    if (!in.swiggy.android.apputils.network.f.d(((c0) homeDiscoveryFragment.u1()).h4())) {
                        return Unit.f87273a;
                    }
                    q0 q0Var = in.swiggy.android.apputils.network.f.f30376d;
                    k0 k0Var = new k0(homeDiscoveryFragment, 20);
                    this.f41908a = 1;
                    if (q0Var.collect(k0Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                androidx.work.impl.model.p.e();
                return null;
            }
        }

        public AnonymousClass7(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return HomeDiscoveryFragment.this.new AnonymousClass7(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass7) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f41907a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                Lifecycle.State state = Lifecycle.State.RESUMED;
                HomeDiscoveryFragment homeDiscoveryFragment = HomeDiscoveryFragment.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(homeDiscoveryFragment, null);
                this.f41907a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(homeDiscoveryFragment, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    public HomeDiscoveryFragment() {
        super(in.swiggy.android.t.fragment_home_discovery, kotlin.jvm.internal.q.a(c0.class));
        this.x1 = z1.a(this, kotlin.jvm.internal.q.a(in.swiggy.android.mvvm.home.viewmodel.w.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.discovery.fragment.HomeDiscoveryFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.discovery.fragment.HomeDiscoveryFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.discovery.fragment.HomeDiscoveryFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.A1 = z1.a(this, kotlin.jvm.internal.q.a(in.swiggy.android.feature.menuv2.viewmodel.i.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.discovery.fragment.HomeDiscoveryFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.discovery.fragment.HomeDiscoveryFragment$special$$inlined$activityViewModels$default$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.discovery.fragment.HomeDiscoveryFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.C1 = new in.swiggy.android.permission.e(this, a0.j("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"));
        this.T1 = new in.swiggy.android.permission.gps.d(this, new w(this, 5));
        this.U1 = new l(this, 1);
        this.V1 = new in.swiggy.android.permission.e(this, z.c("android.permission.POST_NOTIFICATIONS"));
    }

    public final void A1() {
        in.swiggy.android.discovery.usecases.z1 z1VarB4 = ((c0) u1()).B4();
        in.swiggy.android.discovery.contextualtrigger.triggers.l lVar = this.g1;
        if (lVar == null) {
            Intrinsics.l("hasFoodOrder");
            throw null;
        }
        MatchHourFloatyView matchHourFloatyViewC1 = C1();
        Set setG4 = ((c0) u1()).g4();
        b bVar = new b(this, 3);
        z1VarB4.getClass();
        in.swiggy.android.discovery.usecases.z1.a(lVar, matchHourFloatyViewC1, setG4, bVar);
    }

    public final x4 B1() {
        x4 x4Var = this.c0;
        if (x4Var != null) {
            return x4Var;
        }
        Intrinsics.l("discoveryNavigatorService");
        throw null;
    }

    public final MatchHourFloatyView C1() {
        androidx.databinding.z zVar = (androidx.databinding.z) ((f0) t1()).H.b;
        in.swiggy.android.foodcommons.databinding.h hVar = zVar instanceof in.swiggy.android.foodcommons.databinding.h ? (in.swiggy.android.foodcommons.databinding.h) zVar : null;
        View view = hVar != null ? hVar.f10142e : null;
        if (view instanceof MatchHourFloatyView) {
            return (MatchHourFloatyView) view;
        }
        return null;
    }

    public final void D1() {
        ((in.swiggy.android.discovery.services.o) B1().b()).z0();
        ((in.swiggy.android.discovery.services.o) B1().b()).A0(((c0) u1()).g5());
    }

    @Override // in.swiggy.android.feature.address.smartNudges.a
    public final void F0() {
        ((c0) u1()).W4();
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void G() {
        ((c0) u1()).m5();
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void I(LocationHalfCardAction locationHalfCardAction) {
        locationHalfCardAction.getClass();
        ((c0) u1()).T3(locationHalfCardAction);
    }

    @Override // in.swiggy.android.discovery.permissions.pushnotification.e
    public final String J() {
        return ((c0) u1()).y4();
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final void J0(boolean z) {
        ((c0) u1()).e5(z);
        ((c0) u1()).r4().r(null, z);
    }

    @Override // in.swiggy.android.clusterwidget.masthead.e
    public final void K(String str) {
        str.getClass();
        ((c0) u1()).r4().a(str);
    }

    @Override // in.swiggy.android.discovery.permissions.pushnotification.e
    public final void K0(String str, String str2, boolean z) {
        str2.getClass();
        ((c0) u1()).G4(str, str2, z);
    }

    @Override // in.swiggy.android.bottombar.interfaces.e
    public final void K1(boolean z) {
        ((c0) u1()).K1(z);
    }

    @Override // in.swiggy.android.feature.address.dormantNudges.f
    public final void T() {
        ((c0) u1()).R4();
    }

    @Override // in.swiggy.android.swiggylynx.interfaces.a
    public final void X0() {
        ((c0) u1()).a5(ApiSource.Others);
    }

    @Override // in.swiggy.android.apputils.interfaces.b
    public final String a1() {
        return ((c0) u1()).j();
    }

    @Override // in.swiggy.android.discovery.utils.locationdefaulting.a
    public final void d1() {
        ((c0) u1()).U3();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "HomeDiscoveryFragment";
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final BusinessLine m0() {
        return BusinessLine.Food;
    }

    @Override // in.swiggy.android.mndutils.interfaces.v
    public final void n0(String str) {
        ((c0) u1()).J4();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        i0 onBackPressedDispatcher;
        super.onCreate(bundle);
        in.swiggy.android.fragmentservices.impl.e eVar = this.c1;
        if (eVar == null) {
            Intrinsics.l("locationComponentService");
            throw null;
        }
        eVar.b(this.C1, this.T1, BusinessLine.Food);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.b(new androidx.activity.compose.internal.b(this, 6), this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        MutableLiveData mutableLiveDataD;
        MutableLiveData mutableLiveDataD2 = this.C1.d();
        if (mutableLiveDataD2 != null) {
            mutableLiveDataD2.removeObservers(this);
        }
        if (Build.VERSION.SDK_INT >= 33 && (mutableLiveDataD = this.V1.d()) != null) {
            mutableLiveDataD.removeObservers(this);
        }
        super.onDestroy();
        in.swiggy.android.utils.h.a().f68028e.remove(this.U1);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        io.reactivex.disposables.a aVar = this.e1;
        if (aVar == null) {
            Intrinsics.l("disposable");
            throw null;
        }
        if (!aVar.b) {
            io.reactivex.disposables.a aVar2 = this.e1;
            if (aVar2 == null) {
                Intrinsics.l("disposable");
                throw null;
            }
            aVar2.dispose();
        }
        MatchHourFloatyView matchHourFloatyViewC1 = C1();
        if (matchHourFloatyViewC1 != null) {
            matchHourFloatyViewC1.o();
        }
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        MatchHourFloatyView matchHourFloatyViewC1 = C1();
        if (matchHourFloatyViewC1 != null) {
            matchHourFloatyViewC1.q();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        in.swiggy.android.food.databinding.p pVar;
        AddressSelectorItem addressSelectorItem;
        if (this.c0 != null) {
            B1();
            ((in.swiggy.android.discovery.services.o) B1().b()).s0(((c0) u1()).Z3().c());
        }
        A1();
        super.onResume();
        D1();
        in.swiggy.matchhours.viewmodel.b bVarS4 = ((c0) u1()).s4();
        MatchHourFloatyView matchHourFloatyViewC1 = C1();
        bVarS4.p(matchHourFloatyViewC1 != null && matchHourFloatyViewC1.getVisibility() == 0);
        MatchHourFloatyView matchHourFloatyViewC2 = C1();
        if (matchHourFloatyViewC2 != null) {
            matchHourFloatyViewC2.r();
        }
        if (((c0) u1()).w4().f42294h) {
            Context f30397e = getF30397e();
            if (f30397e != null && (Build.VERSION.SDK_INT < 33 || androidx.compose.ui.graphics.b.a(f30397e, "android.permission.POST_NOTIFICATIONS") == 0)) {
                ((c0) u1()).a5(ApiSource.Others);
            }
            ((c0) u1()).w4().f42294h = false;
        }
        androidx.databinding.z zVar = (androidx.databinding.z) ((f0) t1()).C.b;
        DlsIcon iconIvBinding = null;
        p0 p0Var = zVar instanceof p0 ? (p0) zVar : null;
        if (p0Var != null && (pVar = p0Var.C) != null && (addressSelectorItem = pVar.w) != null) {
            iconIvBinding = addressSelectorItem.getIconIvBinding();
        }
        if (iconIvBinding != null) {
            iconIvBinding.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DynamicBottomBar dynamicBottomBarE;
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        MutableLiveData mutableLiveData;
        view.getClass();
        androidx.compose.runtime.internal.b bVar = ((f0) t1()).C;
        boolean z = false;
        z = false;
        z = false;
        final int i2 = z ? 1 : 0;
        bVar.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.discovery.fragment.v
            public final /* synthetic */ HomeDiscoveryFragment b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                int i3 = i2;
                HomeDiscoveryFragment homeDiscoveryFragment = this.b;
                switch (i3) {
                    case 0:
                        int i4 = HomeDiscoveryFragment.W1;
                        androidx.databinding.z zVar = (androidx.databinding.z) ((f0) homeDiscoveryFragment.t1()).C.b;
                        zVar.getClass();
                        p0 p0Var = (p0) zVar;
                        p0Var.N(225, homeDiscoveryFragment.u1());
                        p0Var.J(homeDiscoveryFragment);
                        p0Var.j();
                        ((c0) homeDiscoveryFragment.u1()).U4(false);
                        AppBarLayout appBarLayout = p0Var.z;
                        in.swiggy.android.food.databinding.p pVar = p0Var.C;
                        appBarLayout.getClass();
                        if (!appBarLayout.isLaidOut() || appBarLayout.isLayoutRequested()) {
                            appBarLayout.addOnLayoutChangeListener(new x(homeDiscoveryFragment, p0Var));
                        } else {
                            int[] iArr = new int[2];
                            if (((c0) homeDiscoveryFragment.u1()).f42200m.f64514f) {
                                pVar.w.getIconIvBinding().setVisibility(4);
                                pVar.w.getIconIvBinding().getLocationOnScreen(iArr);
                                FragmentActivity activity = homeDiscoveryFragment.getActivity();
                                HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
                                if (homeActivity != null) {
                                    homeActivity.G1(iArr, InitialSplashPage.Home);
                                }
                            }
                        }
                        appBarLayout.getClass();
                        if (!appBarLayout.isLaidOut() || appBarLayout.isLayoutRequested()) {
                            appBarLayout.addOnLayoutChangeListener(new x(p0Var, homeDiscoveryFragment));
                        } else {
                            ((c0) homeDiscoveryFragment.u1()).f5(pVar.w.getHeight());
                        }
                        ContextualTriggerView contextualTriggerView = ((f0) homeDiscoveryFragment.t1()).w;
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView = p0Var.A.y;
                        swiggyCommonRecyclerView.getClass();
                        contextualTriggerView.setupWithRecyclerView(swiggyCommonRecyclerView);
                        break;
                    default:
                        int i5 = HomeDiscoveryFragment.W1;
                        MatchHourFloatyView matchHourFloatyViewC1 = homeDiscoveryFragment.C1();
                        if (matchHourFloatyViewC1 != null) {
                            matchHourFloatyViewC1.setInteractionListener(((c0) homeDiscoveryFragment.u1()).s4());
                        }
                        view2.getClass();
                        if (view2.getVisibility() == 0) {
                            c0 c0Var = (c0) homeDiscoveryFragment.u1();
                            in.swiggy.matchhours_kit.state.f fVarE = c0Var.s4().e();
                            if (fVarE != null) {
                                c0Var.w.setValue(new in.swiggy.android.commons.utils.l(new w1(fVarE)));
                            }
                        }
                        break;
                }
            }
        });
        super.onViewCreated(view, bundle);
        D1();
        x4 x4VarB1 = B1();
        in.swiggy.android.discovery.services.a aVar = this.p0;
        if (aVar == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        w4 w4Var = new w4(x4VarB1, aVar, viewLifecycleOwner);
        w4Var.b(((c0) u1()).o4());
        w4Var.e(((c0) u1()).c4());
        w4Var.c(((c0) u1()).n4());
        w4Var.d(((in.swiggy.android.discovery.navigation.b) ((in.swiggy.android.mvvm.home.viewmodel.w) this.x1.getF87262a()).D2.getF87262a()).b);
        in.swiggy.android.deeplink.c cVar = this.A0;
        if (cVar == null) {
            Intrinsics.l("deeplinkHandler");
            throw null;
        }
        if (this.C0 == null) {
            Intrinsics.l("kClassProvider");
            throw null;
        }
        ContextualTriggerView contextualTriggerView = ((f0) t1()).w;
        contextualTriggerView.getClass();
        new f2(this, this, cVar, new in.swiggy.android.discovery.services.c(contextualTriggerView), null, null, 96).Y(((c0) u1()).a4().g());
        final int i3 = 1;
        ((c0) u1()).i4().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(8, new w(this, i3)));
        FragmentActivity activity = getActivity();
        HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
        int i4 = 7;
        if (homeActivity != null && (wVarV1 = homeActivity.v1()) != null && (mutableLiveData = wVarV1.e1) != null) {
            AppUpdatePopupState appUpdatePopupState = (AppUpdatePopupState) mutableLiveData.getValue();
            if (appUpdatePopupState != null) {
                ((c0) u1()).C4(appUpdatePopupState);
            }
            mutableLiveData.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(7, new w(this, i4)));
        }
        ((in.swiggy.android.discovery.services.o) B1().b()).b0();
        in.swiggy.android.mndutils.interfaces.t tVar = this.y1;
        if (tVar != null) {
            in.swiggy.android.mvvm.home.services.j jVar = ((in.swiggy.android.mvvm.home.services.o) tVar).b;
            if (jVar.f().A.m() && (dynamicBottomBarE = jVar.e()) != null && dynamicBottomBarE.getVisibility() == 0) {
                z = true;
            }
            ((c0) u1()).K1(z);
        }
        ((c0) u1()).m4().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(7, new w(this, 2)));
        ((c0) u1()).z4().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(7, new w(this, 3)));
        in.swiggy.android.utils.h.a().f68028e.add(this.U1);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass7(null), 3);
        in.swiggy.android.discovery.contextualtrigger.triggers.l lVar = this.g1;
        if (lVar == null) {
            Intrinsics.l("hasFoodOrder");
            throw null;
        }
        lVar.b().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(8, new w(this, 4)));
        ((in.swiggy.android.feature.menuv2.viewmodel.i) this.A1.getF87262a()).J3().observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new w(this, 6)));
        ((f0) t1()).H.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.discovery.fragment.v
            public final /* synthetic */ HomeDiscoveryFragment b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view2) {
                int i5 = i3;
                HomeDiscoveryFragment homeDiscoveryFragment = this.b;
                switch (i5) {
                    case 0:
                        int i6 = HomeDiscoveryFragment.W1;
                        androidx.databinding.z zVar = (androidx.databinding.z) ((f0) homeDiscoveryFragment.t1()).C.b;
                        zVar.getClass();
                        p0 p0Var = (p0) zVar;
                        p0Var.N(225, homeDiscoveryFragment.u1());
                        p0Var.J(homeDiscoveryFragment);
                        p0Var.j();
                        ((c0) homeDiscoveryFragment.u1()).U4(false);
                        AppBarLayout appBarLayout = p0Var.z;
                        in.swiggy.android.food.databinding.p pVar = p0Var.C;
                        appBarLayout.getClass();
                        if (!appBarLayout.isLaidOut() || appBarLayout.isLayoutRequested()) {
                            appBarLayout.addOnLayoutChangeListener(new x(homeDiscoveryFragment, p0Var));
                        } else {
                            int[] iArr = new int[2];
                            if (((c0) homeDiscoveryFragment.u1()).f42200m.f64514f) {
                                pVar.w.getIconIvBinding().setVisibility(4);
                                pVar.w.getIconIvBinding().getLocationOnScreen(iArr);
                                FragmentActivity activity2 = homeDiscoveryFragment.getActivity();
                                HomeActivity homeActivity2 = activity2 instanceof HomeActivity ? (HomeActivity) activity2 : null;
                                if (homeActivity2 != null) {
                                    homeActivity2.G1(iArr, InitialSplashPage.Home);
                                }
                            }
                        }
                        appBarLayout.getClass();
                        if (!appBarLayout.isLaidOut() || appBarLayout.isLayoutRequested()) {
                            appBarLayout.addOnLayoutChangeListener(new x(p0Var, homeDiscoveryFragment));
                        } else {
                            ((c0) homeDiscoveryFragment.u1()).f5(pVar.w.getHeight());
                        }
                        ContextualTriggerView contextualTriggerView2 = ((f0) homeDiscoveryFragment.t1()).w;
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView = p0Var.A.y;
                        swiggyCommonRecyclerView.getClass();
                        contextualTriggerView2.setupWithRecyclerView(swiggyCommonRecyclerView);
                        break;
                    default:
                        int i7 = HomeDiscoveryFragment.W1;
                        MatchHourFloatyView matchHourFloatyViewC1 = homeDiscoveryFragment.C1();
                        if (matchHourFloatyViewC1 != null) {
                            matchHourFloatyViewC1.setInteractionListener(((c0) homeDiscoveryFragment.u1()).s4());
                        }
                        view2.getClass();
                        if (view2.getVisibility() == 0) {
                            c0 c0Var = (c0) homeDiscoveryFragment.u1();
                            in.swiggy.matchhours_kit.state.f fVarE = c0Var.s4().e();
                            if (fVarE != null) {
                                c0Var.w.setValue(new in.swiggy.android.commons.utils.l(new w1(fVarE)));
                            }
                        }
                        break;
                }
            }
        });
    }

    @Override // in.swiggy.android.discovery.permissions.pushnotification.e
    /* JADX INFO: renamed from: r0, reason: from getter */
    public final in.swiggy.android.permission.e getH2() {
        return this.V1;
    }

    @Override // in.swiggy.android.commonsui.view.q
    public final void r1() {
        ((c0) u1()).Y4();
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void w() {
        ((in.swiggy.android.discovery.services.o) B1().b()).n(true, BusinessLine.Food);
    }

    @Override // in.swiggy.android.apputils.interfaces.g
    public final void z() {
        in.swiggy.android.food.databinding.p pVar;
        AddressSelectorItem addressSelectorItem;
        androidx.databinding.z zVar = (androidx.databinding.z) ((f0) t1()).C.b;
        DlsIcon iconIvBinding = null;
        p0 p0Var = zVar instanceof p0 ? (p0) zVar : null;
        if (p0Var != null && (pVar = p0Var.C) != null && (addressSelectorItem = pVar.w) != null) {
            iconIvBinding = addressSelectorItem.getIconIvBinding();
        }
        if (iconIvBinding != null) {
            iconIvBinding.setVisibility(0);
        }
        ((c0) u1()).X4();
    }
}
