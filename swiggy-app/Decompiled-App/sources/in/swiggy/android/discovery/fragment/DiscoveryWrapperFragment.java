package in.swiggy.android.discovery.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.d1;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.c0;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.deeplinks.processor.DiscoveryScreenLinkProcessor;
import in.swiggy.android.discovery.usecases.b1;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.mndutils.enums.L1BottomBarState;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u0010:\u0001\u0013B\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/discovery/fragment/DiscoveryWrapperFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/discovery/pageviewmodels/m;", "Lin/swiggy/android/commonapp/databinding/s1;", "Lin/swiggy/android/bottombar/interfaces/d;", "Lin/swiggy/android/mndutils/interfaces/x;", "Lin/swiggy/android/commonsui/ui/arch/f;", "Lin/swiggy/android/commonsui/view/q;", "Lin/swiggy/android/apputils/interfaces/b;", "Lin/swiggy/android/reels/interfaces/b;", "Lin/swiggy/android/reels/interfaces/c;", "Lin/swiggy/android/apputils/interfaces/g;", "Lin/swiggy/android/apputils/interfaces/e;", "Lin/swiggy/android/discovery/interfaces/j;", "Lin/swiggy/android/mndutils/interfaces/v;", "Lin/swiggy/android/bottombar/interfaces/e;", "Lin/swiggy/android/swiggylynx/ui/fragment/interfaces/a;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscoveryWrapperFragment extends BaseFragment implements in.swiggy.android.bottombar.interfaces.d, in.swiggy.android.mndutils.interfaces.x, in.swiggy.android.commonsui.ui.arch.f, in.swiggy.android.commonsui.view.q, in.swiggy.android.apputils.interfaces.b, in.swiggy.android.reels.interfaces.b, in.swiggy.android.reels.interfaces.c, in.swiggy.android.apputils.interfaces.g, in.swiggy.android.apputils.interfaces.e, in.swiggy.android.discovery.interfaces.j, in.swiggy.android.mndutils.interfaces.v, in.swiggy.android.bottombar.interfaces.e, in.swiggy.android.swiggylynx.ui.fragment.interfaces.a {
    public static final /* synthetic */ int g2 = 0;
    public dagger.a A0;
    public dagger.a A1;
    public in.swiggy.android.mndutils.interfaces.t C0;
    public ImmutableSet C1;
    public dagger.a T1;
    public final Lazy U1;
    public dagger.a V1;
    public dagger.a W1;
    public dagger.a X1;
    public dagger.a Y1;
    public dagger.a Z1;
    public in.swiggy.android.utils.s a2;
    public dagger.a b2;
    public dagger.a c0;
    public final Lazy c1;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b c2;
    public dagger.a d2;
    public final Lazy e1;
    public u1 e2;
    public final Lazy f2;
    public in.swiggy.android.discovery.services.a g1;
    public d0 p0;
    public in.swiggy.android.analytics.interfaces.a p1;
    public in.swiggy.android.deeplink.interfaces.b x1;
    public in.swiggy.android.discovery.services.y y1;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$onViewCreated$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$onViewCreated$3", f = "DiscoveryWrapperFragment.kt", l = {310}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41897a;
        public final /* synthetic */ h1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ DiscoveryWrapperFragment f41898c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(h1 h1Var, DiscoveryWrapperFragment discoveryWrapperFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = h1Var;
            this.f41898c = discoveryWrapperFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass3(this.b, this.f41898c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f41897a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                q0 q0Var = this.b.f42838j.f39111e;
                s sVar = new s(this.f41898c, 2);
                this.f41897a = 1;
                if (q0Var.collect(sVar, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$onViewCreated$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment$onViewCreated$5", f = "DiscoveryWrapperFragment.kt", l = {347}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass5 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41899a;

        public AnonymousClass5(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return DiscoveryWrapperFragment.this.new AnonymousClass5(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f41899a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                DiscoveryWrapperFragment discoveryWrapperFragment = DiscoveryWrapperFragment.this;
                j0 j0Var = ((b1) ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).f42254d.b).f42777h;
                s sVar = new s(discoveryWrapperFragment, 3);
                this.f41899a = 1;
                j0Var.getClass();
                if (j0.l(j0Var, sVar, this) == coroutineSingletons) {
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

    static {
        new in.swiggy.android.commonapp.navigator.d(5);
    }

    public DiscoveryWrapperFragment() {
        super(in.swiggy.android.commonapp.i.fragment_discovery_wrapper, kotlin.jvm.internal.q.a(in.swiggy.android.discovery.pageviewmodels.m.class));
        this.c1 = LazyKt.lazy(new p(this, 0));
        this.e1 = LazyKt.lazy(new p(this, 2));
        this.U1 = LazyKt.lazy(new p(this, 3));
        this.f2 = LazyKt.lazy(new p(this, 4));
    }

    public static final void A1(DiscoveryWrapperFragment discoveryWrapperFragment) {
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        in.swiggy.android.discovery.usecases.y yVarS4;
        Fragment fragmentC = discoveryWrapperFragment.H1().c();
        DiscoveryFragment discoveryFragment = fragmentC instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC : null;
        if (discoveryFragment == null || (kVar = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()) == null || (yVarS4 = kVar.s4()) == null) {
            return;
        }
        yVarS4.l4();
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final in.swiggy.android.bottombar.e A0(BusinessLine businessLine) {
        businessLine.getClass();
        DynamicBottomBar dynamicBottomBarB = ((in.swiggy.android.discovery.dynamicbottombar.a) this.e1.getF87262a()).b();
        if (dynamicBottomBarB != null) {
            return dynamicBottomBarB.getDataModel();
        }
        return null;
    }

    @Override // in.swiggy.android.apputils.interfaces.e
    public final void B(String str) {
        LifecycleOwner lifecycleOwnerC = H1().c();
        in.swiggy.android.apputils.interfaces.e eVar = lifecycleOwnerC instanceof in.swiggy.android.apputils.interfaces.e ? (in.swiggy.android.apputils.interfaces.e) lifecycleOwnerC : null;
        if (eVar != null) {
            eVar.B(str);
        }
    }

    public final in.swiggy.android.discovery.services.y B1() {
        in.swiggy.android.discovery.services.y yVarH1 = H1();
        if (this.y1 != null) {
            return yVarH1;
        }
        return null;
    }

    public final in.swiggy.android.feature.bottombar.l1bottombar.b C1() {
        if (this.C1 == null || this.A1 == null || this.T1 == null) {
            return null;
        }
        return (in.swiggy.android.feature.bottombar.l1bottombar.b) this.U1.getF87262a();
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final L1BottomBarState D(BusinessLine businessLine) {
        businessLine.getClass();
        L1BottomBarState l1BottomBarState = (L1BottomBarState) ((in.swiggy.android.discovery.pageviewmodels.m) u1()).T3().f47763e.b;
        return l1BottomBarState == null ? L1BottomBarState.Deactivated : l1BottomBarState;
    }

    public final dagger.a D1() {
        dagger.a aVar = this.T1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.feature.bottombar.l1bottombar.a E1() {
        return (in.swiggy.android.feature.bottombar.l1bottombar.a) this.f2.getF87262a();
    }

    public final dagger.a F1() {
        dagger.a aVar = this.W1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }

    public final in.swiggy.android.discovery.services.y H1() {
        in.swiggy.android.discovery.services.y yVar = this.y1;
        if (yVar != null) {
            return yVar;
        }
        Intrinsics.l("wrapperBindingService");
        throw null;
    }

    public final void I1(boolean z) {
        if (((in.swiggy.android.discovery.pageviewmodels.m) u1()).g4()) {
            Fragment fragmentC = H1().c();
            DiscoveryFragment discoveryFragment = fragmentC instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC : null;
            if (discoveryFragment == null) {
                return;
            }
            if (!z) {
                ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).e4().a().invoke(0);
                return;
            }
            in.swiggy.android.dinersone.ui.scenes.a aVarA = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).e4().a();
            dagger.a aVar = this.Z1;
            if (aVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            aVarA.invoke(Integer.valueOf((int) in.swiggy.android.utils.k.d(50.0f, (in.swiggy.android.commons.utils.contextservice.c) obj)));
        }
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final void J0(boolean z) {
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        ObservableBoolean observableBoolean;
        in.swiggy.android.mndutils.interfaces.t tVar;
        if (!z) {
            H1().s();
            ((in.swiggy.android.discovery.pageviewmodels.m) u1()).T3().f47760a.f(false);
            if (L1() && (tVar = this.C0) != null) {
                ((in.swiggy.android.mvvm.home.services.o) tVar).G();
            }
        }
        if (z && ((in.swiggy.android.discovery.pageviewmodels.m) u1()).T3().f47763e.b == L1BottomBarState.Activated) {
            in.swiggy.android.mndutils.interfaces.t tVar2 = this.C0;
            if (tVar2 != null) {
                ((in.swiggy.android.mvvm.home.services.o) tVar2).C();
            }
        } else {
            in.swiggy.android.mndutils.interfaces.t tVar3 = this.C0;
            if (tVar3 != null) {
                AppCompatActivity appCompatActivity = ((in.swiggy.android.mvvm.home.services.o) tVar3).f57674a;
                HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
                if (homeActivity != null && (wVarV1 = homeActivity.v1()) != null && (observableBoolean = wVarV1.U3) != null) {
                    observableBoolean.f(false);
                }
            }
        }
        ((in.swiggy.android.discovery.pageviewmodels.m) u1()).i4(z);
        H1().z(z);
    }

    public final boolean J1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("activity_controlled_bottom_bar");
        }
        return false;
    }

    @Override // in.swiggy.android.bottombar.interfaces.e
    public final void K1(boolean z) {
        in.swiggy.android.discovery.services.y yVarB1 = B1();
        if (yVarB1 != null) {
            yVarB1.q(z);
        }
    }

    public final boolean L1() {
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        in.swiggy.android.discovery.usecases.q qVarQ4;
        Fragment fragmentC = H1().c();
        DiscoveryFragment discoveryFragment = fragmentC instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC : null;
        if (discoveryFragment == null || (kVar = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()) == null || (qVarQ4 = kVar.q4()) == null) {
            return false;
        }
        return in.swiggy.android.dish.dishviewmodels.s.O(qVarQ4);
    }

    public final boolean M1() {
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        in.swiggy.android.discovery.usecases.q qVarQ4;
        Fragment fragmentC = H1().c();
        DiscoveryFragment discoveryFragment = fragmentC instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC : null;
        return ((in.swiggy.android.discovery.pageviewmodels.m) u1()).g4() && !((discoveryFragment == null || (kVar = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()) == null || (qVarQ4 = kVar.q4()) == null) ? false : in.swiggy.android.dish.dishviewmodels.s.P(qVarQ4));
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final void O0(int i2, BusinessLine businessLine, boolean z) {
        businessLine.getClass();
        ((in.swiggy.android.discovery.dynamicbottombar.a) this.e1.getF87262a()).f(i2, z);
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final void R(String str, boolean z) {
        str.getClass();
        long j2 = ((s1) t1()).w.getHeight() > 250 ? 500L : 300L;
        if (!z) {
            ((s1) t1()).x.getHeight();
        }
        Fragment fragmentC = H1().c();
        DiscoveryFragment discoveryFragment = fragmentC instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC : null;
        in.swiggy.android.discovery.pageviewmodels.k kVar = discoveryFragment != null ? (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1() : null;
        ((s1) t1()).w.animate().setUpdateListener(null).cancel();
        ((s1) t1()).w.animate().translationY(z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : ((s1) t1()).x.getHeight()).setUpdateListener(new d1(1, this, kVar)).setDuration(j2).setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f)).start();
        ((in.swiggy.android.discovery.pageviewmodels.m) u1()).getClass();
        I1(z);
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final void Y(L1BottomBarState l1BottomBarState, BusinessLine businessLine) {
        in.swiggy.android.mndutils.interfaces.t tVar;
        in.swiggy.android.mvvm.home.services.j jVar;
        l1BottomBarState.getClass();
        businessLine.getClass();
        ((in.swiggy.android.discovery.pageviewmodels.m) u1()).T3().f47763e.f(l1BottomBarState);
        ((in.swiggy.android.discovery.pageviewmodels.m) u1()).T3().f47760a.f(true);
        boolean z = l1BottomBarState == L1BottomBarState.Activated;
        boolean zD4 = ((in.swiggy.android.discovery.pageviewmodels.m) u1()).d4();
        if (!((in.swiggy.android.discovery.pageviewmodels.m) u1()).T3().f47760a.b || !z || !zD4) {
            ((in.swiggy.android.discovery.pageviewmodels.m) u1()).T3().f47760a.f(false);
            return;
        }
        in.swiggy.android.mndutils.interfaces.t tVar2 = this.C0;
        if (tVar2 != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar2).C();
        }
        if (J1() || (tVar = this.C0) == null || (jVar = ((in.swiggy.android.mvvm.home.services.o) tVar).b) == null) {
            return;
        }
        if (jVar.f57658a.v1().U4().d(((in.swiggy.android.discovery.pageviewmodels.m) u1()).b4(), true)) {
            ((in.swiggy.android.discovery.pageviewmodels.m) u1()).T3().f47762d.f(true);
        }
    }

    @Override // in.swiggy.android.reels.interfaces.c
    public final void Z0() {
        H1().x("default", true);
    }

    @Override // in.swiggy.android.apputils.interfaces.b
    public final String a1() {
        LifecycleOwner lifecycleOwnerC = H1().c();
        return lifecycleOwnerC instanceof in.swiggy.android.apputils.interfaces.b ? ((in.swiggy.android.apputils.interfaces.b) lifecycleOwnerC).a1() : "-";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.f
    public final boolean m() {
        in.swiggy.android.utils.s sVar = this.a2;
        if (sVar == null) {
            Intrinsics.l("launcherIconsUtility");
            throw null;
        }
        if (sVar.d() && H1().i()) {
            return true;
        }
        return !H1().B(((in.swiggy.android.discovery.pageviewmodels.m) u1()).b4());
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final BusinessLine m0() {
        return ((in.swiggy.android.discovery.pageviewmodels.m) u1()).V3();
    }

    @Override // in.swiggy.android.mndutils.interfaces.v
    public final void n0(String str) {
        LifecycleOwner lifecycleOwnerC = H1().c();
        in.swiggy.android.mndutils.interfaces.v vVar = lifecycleOwnerC instanceof in.swiggy.android.mndutils.interfaces.v ? (in.swiggy.android.mndutils.interfaces.v) lifecycleOwnerC : null;
        if (vVar != null) {
            vVar.n0(str);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        in.swiggy.android.discovery.pageviewmodels.m mVar = (in.swiggy.android.discovery.pageviewmodels.m) u1();
        dagger.a aVar = this.c0;
        if (aVar == null) {
            Intrinsics.l("hostInstamartWrapperUseCase");
            throw null;
        }
        dagger.a aVar2 = this.A0;
        if (aVar2 != null) {
            mVar.S3(aVar, aVar2);
        } else {
            Intrinsics.l("hostGiftingWrapperUseCase");
            throw null;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        int i2;
        layoutInflater.getClass();
        String str = in.swiggy.android.discovery.f.f41848a;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("deeplink")) == null) {
            string = "";
        }
        String strConcat = "discovery-fragment-".concat(in.swiggy.android.discovery.f.b(string));
        in.swiggy.android.discovery.utils.o.c(strConcat, "MapperToWrapper");
        in.swiggy.android.discovery.utils.o.d(strConcat, "WrapperToFragment");
        ((in.swiggy.android.discovery.pageviewmodels.m) u1()).f57508a = getArguments();
        if (m0() == BusinessLine.Dineout) {
            d0 d0Var = this.p0;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            i2 = d0Var.b();
        } else {
            i2 = in.swiggy.android.apputils.c.i(12, ((in.swiggy.android.dependencyconfig.d) v1()).a(), m0());
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.C0 = null;
        u1 u1Var = this.e2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.e2 = null;
        String strB4 = ((in.swiggy.android.discovery.pageviewmodels.m) u1()).b4();
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1 = C1();
        if (bVarC1 != null) {
            bVarC1.g(strB4);
        }
        super.onDestroy();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        H1().r();
        ((s1) t1()).w.animate().setUpdateListener(null).cancel();
        if (H1().g()) {
            H1().w();
        }
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (M1()) {
            dagger.a aVar = this.d2;
            if (aVar != null) {
                ((in.swiggy.android.widget.instamart.item.kit.helpers.k) aVar.get()).a(false);
            } else {
                Intrinsics.l("instamartFavoriteService");
                throw null;
            }
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        H1().h();
        if (M1()) {
            dagger.a aVar = this.d2;
            if (aVar != null) {
                ((in.swiggy.android.widget.instamart.item.kit.helpers.k) aVar.get()).a(true);
            } else {
                Intrinsics.l("instamartFavoriteService");
                throw null;
            }
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        Object obj = F1().get();
        obj.getClass();
        Object obj2 = D1().get();
        obj2.getClass();
        boolean z = in.swiggy.android.instamart_tooltip_kit.u.z((SharedPreferences) obj, (IFeatureFlags) obj2, null, null);
        if (((in.swiggy.android.discovery.pageviewmodels.m) u1()).g4()) {
            Context context = getF30397e();
            Object obj3 = F1().get();
            obj3.getClass();
            Object obj4 = D1().get();
            obj4.getClass();
            in.swiggy.android.instamart_tooltip_kit.u.u(context, (SharedPreferences) obj3, (IFeatureFlags) obj4);
        }
        if (z && ((in.swiggy.android.discovery.pageviewmodels.m) u1()).g4()) {
            in.swiggy.android.instamart_tooltip_kit.u.d();
            ConstraintLayout constraintLayout = ((s1) t1()).w;
            constraintLayout.getClass();
            LinearLayout linearLayout = ((s1) t1()).x;
            linearLayout.getClass();
            in.swiggy.android.instamart_tooltip_kit.u.y(a0.j(constraintLayout, linearLayout));
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        dagger.a aVarY3;
        in.swiggy.android.discovery.gifting.f fVar;
        Intent intent;
        Intent intent2;
        h1 h1Var;
        h1 h1Var2;
        in.swiggy.android.mvvm.home.services.j jVar;
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("parentData") : null;
        ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
        in.swiggy.android.discovery.services.y yVarH1 = H1();
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("deeplink")) == null) {
            string = "";
        }
        yVarH1.u(string, arrayList);
        int i2 = 2;
        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) v1()).a())) {
            ((in.swiggy.android.discovery.dynamicbottombar.a) this.e1.getF87262a()).d(((in.swiggy.android.discovery.pageviewmodels.m) u1()).T3());
            in.swiggy.android.mndutils.interfaces.t tVar = this.C0;
            if (tVar != null && (jVar = ((in.swiggy.android.mvvm.home.services.o) tVar).b) != null) {
                BusinessLine businessLineV3 = ((in.swiggy.android.discovery.pageviewmodels.m) u1()).V3();
                businessLineV3.getClass();
                HomeActivity homeActivity = jVar.f57658a;
                homeActivity.getClass();
                int i3 = c0.f29834a[businessLineV3.ordinal()];
                if (i3 == 1) {
                    homeActivity.i1().d(((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).q4());
                } else if (i3 == 2) {
                    ((in.swiggy.android.discovery.dynamicbottombar.a) homeActivity.l2.getF87262a()).d(((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).p4());
                }
            }
        }
        ((in.swiggy.android.discovery.pageviewmodels.m) u1()).c4().observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new q(this, i2)));
        boolean booleanExtra = false;
        booleanExtra = false;
        int i4 = 6;
        if (!((in.swiggy.android.discovery.pageviewmodels.m) u1()).g4()) {
            if (!((in.swiggy.android.discovery.pageviewmodels.m) u1()).f4() || (aVarY3 = ((in.swiggy.android.discovery.pageviewmodels.m) u1()).Y3()) == null || (fVar = (in.swiggy.android.discovery.gifting.f) aVarY3.get()) == null) {
                return;
            }
            fVar.b().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(6, new q(this, i4)));
            H1().l();
            FragmentActivity activity = getActivity();
            if (activity != null && (intent2 = activity.getIntent()) != null) {
                booleanExtra = intent2.getBooleanExtra(DiscoveryScreenLinkProcessor.QUERY_PARAM_OPEN_GIFTING_CART, false);
            }
            if (booleanExtra) {
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (intent = activity2.getIntent()) != null) {
                    intent.removeExtra(DiscoveryScreenLinkProcessor.QUERY_PARAM_OPEN_GIFTING_CART);
                }
                Object obj = F1().get();
                obj.getClass();
                Object obj2 = D1().get();
                obj2.getClass();
                String strB = com.facebook.appevents.ml.g.B((SharedPreferences) obj, (IFeatureFlags) obj2, ((in.swiggy.android.dependencyconfig.d) v1()).f());
                in.swiggy.android.discovery.services.a aVar = this.g1;
                if (aVar != null) {
                    aVar.c(strB, null, null);
                    return;
                } else {
                    Intrinsics.l("clickNavigatorService");
                    throw null;
                }
            }
            return;
        }
        dagger.a aVarA4 = ((in.swiggy.android.discovery.pageviewmodels.m) u1()).a4();
        if (aVarA4 == null || (h1Var = (h1) aVarA4.get()) == null) {
            return;
        }
        dagger.a aVarA5 = ((in.swiggy.android.discovery.pageviewmodels.m) u1()).a4();
        if (aVarA5 != null && (h1Var2 = (h1) aVarA5.get()) != null) {
            h1Var2.c().observe(getViewLifecycleOwner(), new in.swiggy.android.activities.l(8, new q(this, booleanExtra ? 1 : 0)));
        }
        h1Var.b().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(6, new q(this, 3)));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AnonymousClass3(h1Var, this, null), 3);
        Object obj3 = F1().get();
        obj3.getClass();
        Object obj4 = D1().get();
        obj4.getClass();
        if (!in.swiggy.android.discovery.utils.g.b((SharedPreferences) obj3, (IFeatureFlags) obj4)) {
            in.swiggy.android.utils.s sVar = this.a2;
            if (sVar == null) {
                Intrinsics.l("launcherIconsUtility");
                throw null;
            }
            if (sVar.d()) {
                ((in.swiggy.android.discovery.pageviewmodels.m) u1()).j4();
                ((b1) ((in.swiggy.android.discovery.pageviewmodels.m) u1()).Z3().get()).b().a().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(6, new q(this, 4)));
                LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new AnonymousClass5(null), 3);
            } else {
                LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
                viewLifecycleOwner3.getClass();
                kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new DiscoveryWrapperFragment$listenerCartFailure$1(this, null), 3);
                ((b1) ((in.swiggy.android.discovery.pageviewmodels.m) u1()).Z3().get()).a();
            }
        }
        H1().o();
        u1 u1Var = this.e2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        viewLifecycleOwner4.getClass();
        this.e2 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner4), null, null, new DiscoveryWrapperFragment$initImRatingListeners$1(this, null), 3);
        if (Intrinsics.e(((IFeatureFlags) D1().get()).getValue("im_pdp_preheat_enabled"), "true")) {
            String value = ((IFeatureFlags) D1().get()).getValue("pdp_page_preheat");
            if (Intrinsics.e(value, "enabled") || Intrinsics.e(value, "preheat_once")) {
                H1().n();
            }
        }
        ((in.swiggy.android.discovery.pageviewmodels.m) u1()).W3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(6, new q(this, 5)));
    }

    @Override // in.swiggy.android.commonsui.view.q
    public final void r1() {
        LifecycleOwner lifecycleOwnerC = H1().c();
        if (lifecycleOwnerC instanceof in.swiggy.android.commonsui.view.q) {
            ((in.swiggy.android.commonsui.view.q) lifecycleOwnerC).r1();
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.x
    public final void s0(in.swiggy.android.bottombar.e eVar, BusinessLine businessLine, in.swiggy.android.compose.search.result.filters.v vVar) {
        businessLine.getClass();
        ((in.swiggy.android.discovery.dynamicbottombar.a) this.e1.getF87262a()).e(eVar, ((in.swiggy.android.discovery.pageviewmodels.m) u1()).T3(), vVar);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment
    public final BusinessLine y1() {
        return m0();
    }

    @Override // in.swiggy.android.apputils.interfaces.g
    public final void z() {
        LifecycleOwner lifecycleOwnerC = H1().c();
        in.swiggy.android.apputils.interfaces.g gVar = lifecycleOwnerC instanceof in.swiggy.android.apputils.interfaces.g ? (in.swiggy.android.apputils.interfaces.g) lifecycleOwnerC : null;
        if (gVar != null) {
            gVar.z();
        }
    }
}
