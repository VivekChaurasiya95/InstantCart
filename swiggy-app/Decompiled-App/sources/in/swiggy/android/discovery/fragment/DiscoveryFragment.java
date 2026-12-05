package in.swiggy.android.discovery.fragment;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.camera.camera2.internal.f2;
import androidx.compose.ui.node.c1;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.z1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.common.collect.ImmutableMap;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.IMRatingManager$IMRatingAction;
import in.swiggy.android.commonapp.databinding.a1;
import in.swiggy.android.commonapp.databinding.c3;
import in.swiggy.android.commonapp.databinding.f1;
import in.swiggy.android.commonapp.databinding.f7;
import in.swiggy.android.commonapp.databinding.l5;
import in.swiggy.android.commonapp.databinding.o0;
import in.swiggy.android.commonapp.databinding.r0;
import in.swiggy.android.commonapp.databinding.s0;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.commonapp.databinding.u0;
import in.swiggy.android.commonapp.databinding.w0;
import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.instamart.utils.VideoPopupState;
import in.swiggy.android.mndutils.enums.LocationHalfCardAction;
import in.swiggy.android.mndutils.navigation.w1;
import in.swiggy.android.mndutils.navigation.w4;
import in.swiggy.android.mndutils.navigation.x4;
import in.swiggy.android.utils.g0;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.android.view.appbar.CustomAppBarLayout;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u00102\u00020\u00112\u00020\u00122\u00020\u00132\u00020\u00142\u00020\u0015B\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/discovery/fragment/DiscoveryFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/discovery/pageviewmodels/k;", "Lin/swiggy/android/commonapp/databinding/z0;", "Lin/swiggy/android/bottombar/interfaces/d;", "Lin/swiggy/android/mndutils/interfaces/v;", "Lin/swiggy/android/bottombar/interfaces/c;", "Lin/swiggy/android/discovery/utils/locationdefaulting/a;", "Lin/swiggy/android/mndutils/interfaces/u;", "Lin/swiggy/android/clusterwidget/masthead/e;", "Lin/swiggy/android/apputils/interfaces/b;", "Lin/swiggy/android/feature/address/dormantNudges/f;", "Lin/swiggy/android/feature/address/smartNudges/a;", "", "Lin/swiggy/android/discovery/fragment/y;", "Lin/swiggy/android/apputils/interfaces/g;", "Lin/swiggy/android/apputils/interfaces/e;", "Lin/swiggy/android/bottombar/interfaces/e;", "Lin/swiggy/android/discovery/interfaces/c;", "Lin/swiggy/android/discovery/fragment/a;", "Lin/swiggy/android/perfkit/utils/a;", "Lin/swiggy/android/perfkit/jankstats/g;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscoveryFragment extends BaseFragment implements in.swiggy.android.bottombar.interfaces.d, in.swiggy.android.mndutils.interfaces.v, in.swiggy.android.bottombar.interfaces.c, in.swiggy.android.discovery.utils.locationdefaulting.a, in.swiggy.android.mndutils.interfaces.u, in.swiggy.android.clusterwidget.masthead.e, in.swiggy.android.apputils.interfaces.b, in.swiggy.android.feature.address.dormantNudges.f, in.swiggy.android.feature.address.smartNudges.a, y, in.swiggy.android.apputils.interfaces.g, in.swiggy.android.apputils.interfaces.e, in.swiggy.android.bottombar.interfaces.e, in.swiggy.android.discovery.interfaces.c, a, in.swiggy.android.perfkit.utils.a, in.swiggy.android.perfkit.jankstats.g {
    public static final /* synthetic */ int v2 = 0;
    public u1 A0;
    public c1 A1;
    public dagger.a C0;
    public dagger.a C1;
    public in.swiggy.android.commoninterfaces.a T1;
    public dagger.a U1;
    public in.swiggy.android.discovery.usecases.q V1;
    public ImmutableMap W1;
    public dagger.a X1;
    public dagger.a Y1;
    public dagger.a Z1;
    public dagger.a a2;
    public dagger.a b2;
    public final /* synthetic */ com.google.android.gms.dynamic.d c0;
    public in.swiggy.android.commonapp.worker.a c1;
    public dagger.a c2;
    public dagger.a d2;
    public dagger.a e1;
    public dagger.a e2;
    public dagger.a f2;
    public dagger.a g1;
    public u1 g2;
    public u1 h2;
    public dagger.a i2;
    public final Lazy j2;
    public View k2;
    public final ViewModelLazy l2;
    public final org.jose4j.jwa.e m2;
    public final in.swiggy.android.permission.e n2;
    public final in.swiggy.android.permission.e o2;
    public View p0;
    public in.swiggy.android.commonapp.navigator.e p1;
    public final in.swiggy.android.permission.gps.d p2;
    public final l q2;
    public final Lazy r2;
    public DLSLottieAnimationView s2;
    public final d t2;
    public final d u2;
    public dagger.a x1;
    public dagger.a y1;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$10, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$10", f = "DiscoveryFragment.kt", l = {713}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass10 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41872a;

        /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$10$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$10$1", f = "DiscoveryFragment.kt", l = {714}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41873a;
            public final /* synthetic */ DiscoveryFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DiscoveryFragment discoveryFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = discoveryFragment;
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
                int i2 = this.f41873a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    DiscoveryFragment discoveryFragment = this.b;
                    kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).q2.getF87262a();
                    FragmentManager childFragmentManager = discoveryFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f41873a = 1;
                    if (discoveryFragment.c0.w(gVar, childFragmentManager, this) == coroutineSingletons) {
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

        public AnonymousClass10(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return DiscoveryFragment.this.new AnonymousClass10(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass10) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f41872a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                Lifecycle.State state = Lifecycle.State.RESUMED;
                DiscoveryFragment discoveryFragment = DiscoveryFragment.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(discoveryFragment, null);
                this.f41872a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(discoveryFragment, state, anonymousClass1, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$11, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$11", f = "DiscoveryFragment.kt", l = {722}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass11 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41874a;

        /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$11$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$11$1", f = "DiscoveryFragment.kt", l = {723}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41875a;
            public final /* synthetic */ DiscoveryFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DiscoveryFragment discoveryFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = discoveryFragment;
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
                int i2 = this.f41875a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    DiscoveryFragment discoveryFragment = this.b;
                    kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).r2.getF87262a();
                    FragmentManager childFragmentManager = discoveryFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f41875a = 1;
                    if (discoveryFragment.c0.y(gVar, childFragmentManager, this) == coroutineSingletons) {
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

        public AnonymousClass11(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return DiscoveryFragment.this.new AnonymousClass11(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass11) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f41874a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                DiscoveryFragment discoveryFragment = DiscoveryFragment.this;
                LifecycleOwner viewLifecycleOwner = discoveryFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(discoveryFragment, null);
                this.f41874a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$12, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$12", f = "DiscoveryFragment.kt", l = {731}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass12 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41876a;

        /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$12$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$12$1", f = "DiscoveryFragment.kt", l = {732}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41877a;
            public final /* synthetic */ DiscoveryFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DiscoveryFragment discoveryFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = discoveryFragment;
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
                int i2 = this.f41877a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    DiscoveryFragment discoveryFragment = this.b;
                    kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).s2.getF87262a();
                    FragmentManager childFragmentManager = discoveryFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f41877a = 1;
                    if (discoveryFragment.c0.x(gVar, childFragmentManager, this) == coroutineSingletons) {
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

        public AnonymousClass12(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return DiscoveryFragment.this.new AnonymousClass12(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass12) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f41876a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                DiscoveryFragment discoveryFragment = DiscoveryFragment.this;
                LifecycleOwner viewLifecycleOwner = discoveryFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(discoveryFragment, null);
                this.f41876a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$6, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$6", f = "DiscoveryFragment.kt", l = {667}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass6 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41878a;

        /* JADX INFO: renamed from: in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$6$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.fragment.DiscoveryFragment$onViewCreated$6$1", f = "DiscoveryFragment.kt", l = {669}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f41879a;
            public final /* synthetic */ DiscoveryFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DiscoveryFragment discoveryFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = discoveryFragment;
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
                int i2 = this.f41879a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
                    DiscoveryFragment discoveryFragment = this.b;
                    Object obj2 = discoveryFragment.E1().get();
                    obj2.getClass();
                    if (!in.swiggy.android.apputils.network.f.d((IFeatureFlags) obj2)) {
                        return Unit.f87273a;
                    }
                    q0 q0Var = in.swiggy.android.apputils.network.f.f30376d;
                    n nVar = new n(discoveryFragment, 3);
                    this.f41879a = 1;
                    if (q0Var.collect(nVar, this) == coroutineSingletons) {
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

        public AnonymousClass6(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return DiscoveryFragment.this.new AnonymousClass6(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f41878a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                Lifecycle.State state = Lifecycle.State.RESUMED;
                DiscoveryFragment discoveryFragment = DiscoveryFragment.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(discoveryFragment, null);
                this.f41878a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(discoveryFragment, state, anonymousClass1, this) == coroutineSingletons) {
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

    public DiscoveryFragment() {
        super(in.swiggy.android.commonapp.i.discovery_fragment_parent, kotlin.jvm.internal.q.a(in.swiggy.android.discovery.pageviewmodels.k.class));
        int i2 = 0;
        this.c0 = new com.google.android.gms.dynamic.d(i2);
        this.j2 = LazyKt.lazy(new c(i2));
        this.l2 = z1.a(this, kotlin.jvm.internal.q.a(in.swiggy.android.feature.menuv2.viewmodel.i.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.discovery.fragment.DiscoveryFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.discovery.fragment.DiscoveryFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.discovery.fragment.DiscoveryFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.m2 = new org.jose4j.jwa.e(this, 29);
        this.n2 = new in.swiggy.android.permission.e(this, a0.j("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"));
        this.o2 = new in.swiggy.android.permission.e(this, z.c("android.permission.POST_NOTIFICATIONS"));
        this.p2 = new in.swiggy.android.permission.gps.d(this, new d(this, 1));
        this.q2 = new l(this, i2);
        this.r2 = LazyKt.lazy(new p(this, 5));
        this.t2 = new d(this, i2);
        this.u2 = new d(this, 2);
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void A() {
        LifecycleOwner parentFragment = getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
        if (jVar != null && ((DiscoveryWrapperFragment) jVar).J1()) {
            in.swiggy.android.discovery.services.o oVar = (in.swiggy.android.discovery.services.o) ((x4) D1().get()).b();
            oVar.s0(this.t2);
            oVar.t0(this.u2);
        }
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).o5();
        MatchHourFloatyView matchHourFloatyViewF1 = F1();
        if (matchHourFloatyViewF1 != null) {
            matchHourFloatyViewF1.r();
        }
        in.swiggy.matchhours.viewmodel.b bVarM4 = ((in.swiggy.android.discovery.pageviewmodels.k) u1()).M4();
        MatchHourFloatyView matchHourFloatyViewF2 = F1();
        boolean z = false;
        if (matchHourFloatyViewF2 != null && matchHourFloatyViewF2.getVisibility() == 0) {
            z = true;
        }
        bVarM4.p(z);
        VideoPopupState videoPopupState = VideoPopupState.SHOW;
        videoPopupState.getClass();
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).J5(videoPopupState);
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).y5();
        BusinessLine businessLineM0 = m0();
        BusinessLine businessLine = BusinessLine.Dineout;
        if (businessLineM0 == businessLine && ((in.swiggy.android.discovery.pageviewmodels.k) u1()).c5() && !((in.swiggy.android.discovery.pageviewmodels.k) u1()).h5()) {
            ((in.swiggy.android.discovery.services.o) ((x4) D1().get()).b()).A0(!in.swiggy.android.menu.header.s.w(((in.swiggy.android.discovery.pageviewmodels.k) u1()).X4().e(businessLine, null, B1().s())));
        }
    }

    public final void A1() {
        if (in.swiggy.android.dish.dishviewmodels.s.O(B1())) {
            in.swiggy.android.discovery.usecases.z1 z1VarK4 = ((in.swiggy.android.discovery.pageviewmodels.k) u1()).t4().K4();
            MutableLiveData mutableLiveData = in.swiggy.android.discovery.contextualtrigger.triggers.m.f41758a;
            MatchHourFloatyView matchHourFloatyViewF1 = F1();
            Set setJ4 = ((in.swiggy.android.discovery.pageviewmodels.k) u1()).t4().j4();
            b bVar = new b(this, 1);
            z1VarK4.getClass();
            in.swiggy.android.discovery.usecases.z1.b(matchHourFloatyViewF1, setJ4, bVar);
        }
    }

    @Override // in.swiggy.android.apputils.interfaces.e
    public final void B(String str) {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).x5(str);
    }

    public final in.swiggy.android.discovery.usecases.q B1() {
        in.swiggy.android.discovery.usecases.q qVar = this.V1;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.l("discoveryData");
        throw null;
    }

    public final in.swiggy.android.commonapp.navigator.e C1() {
        in.swiggy.android.commonapp.navigator.e eVar = this.p1;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("discoveryLoader");
        throw null;
    }

    public final dagger.a D1() {
        dagger.a aVar = this.C0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("discoveryNavigatorService");
        throw null;
    }

    @Override // in.swiggy.android.perfkit.jankstats.g
    public final String E0() {
        String strF = B1().f();
        if (strF == null) {
            strF = B1().e();
        }
        if (StringsKt.T(strF)) {
            return null;
        }
        String lowerCase = B1().s().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strV0 = StringsKt.v0(new Regex("[^a-z0-9_-]").replace(lowerCase, "_"), '_');
        if (StringsKt.T(strV0)) {
            strV0 = null;
        }
        if (strV0 != null) {
            return defpackage.w.m(strV0, ":", strF);
        }
        return null;
    }

    public final dagger.a E1() {
        dagger.a aVar = this.Z1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    @Override // in.swiggy.android.feature.address.smartNudges.a
    public final void F0() {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).getClass();
    }

    public final MatchHourFloatyView F1() {
        androidx.databinding.z zVar = (androidx.databinding.z) ((z0) t1()).z.b;
        in.swiggy.android.foodcommons.databinding.h hVar = zVar instanceof in.swiggy.android.foodcommons.databinding.h ? (in.swiggy.android.foodcommons.databinding.h) zVar : null;
        View view = hVar != null ? hVar.f10142e : null;
        if (view instanceof MatchHourFloatyView) {
            return (MatchHourFloatyView) view;
        }
        return null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void G() {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).L5();
    }

    @Override // in.swiggy.android.discovery.fragment.a
    public final void H(Bundle bundle) {
        String string;
        if (bundle == null || (string = bundle.getString("deeplink")) == null) {
            return;
        }
        Uri uri = Uri.parse(string);
        boolean zO = com.facebook.appevents.j.O(uri.getQueryParameter("disableLiteMode"), false);
        boolean zO2 = com.facebook.appevents.j.O(uri.getQueryParameter("reload_home"), false);
        if (zO) {
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).I5();
        } else if (zO2) {
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).b4();
        }
    }

    @Override // in.swiggy.android.perfkit.utils.a
    /* JADX INFO: renamed from: H0, reason: from getter */
    public final org.jose4j.jwa.e getF2() {
        return this.m2;
    }

    public final dagger.a H1() {
        dagger.a aVar = this.d2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void I(LocationHalfCardAction locationHalfCardAction) {
        locationHalfCardAction.getClass();
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).q5(locationHalfCardAction);
    }

    public final dagger.a I1() {
        dagger.a aVar = this.e1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final void J0(boolean z) {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).E5(z);
        if (!z) {
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).C4().j();
        } else if (((in.swiggy.android.discovery.pageviewmodels.k) u1()).C4().c()) {
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).C4().l(true);
            ((in.swiggy.android.discovery.usecases.d0) ((in.swiggy.android.discovery.pageviewmodels.k) u1()).t4().B4()).invoke(0, 0);
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).t4().A4().f(-1);
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).C4().h().f(0);
            if (com.facebook.appevents.j.O(((IFeatureFlags) E1().get()).getValue("wp_food_toolbar_overlay_background_fix_enabled"), com.facebook.appevents.j.O("true", true))) {
                ((in.swiggy.android.discovery.pageviewmodels.k) u1()).L4().b();
            } else {
                ((in.swiggy.android.discovery.pageviewmodels.k) u1()).L4().e().f(((in.swiggy.android.mvvm.services.k) ((in.swiggy.android.discovery.pageviewmodels.k) u1()).S4().get()).a(in.swiggy.android.commonsui.ui.f.transparent));
            }
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).L4().h().f(((in.swiggy.android.mvvm.services.k) H1().get()).a(in.swiggy.android.commonsui.ui.f.transparent));
            in.swiggy.android.mndutils.theming.f.a(((in.swiggy.android.discovery.pageviewmodels.k) u1()).D4());
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).C4().l(false);
        }
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).L4().r(null, z);
    }

    public final dagger.a J1() {
        dagger.a aVar = this.e2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyPreFetchViewProvidersV2");
        throw null;
    }

    @Override // in.swiggy.android.clusterwidget.masthead.e
    public final void K(String str) {
        str.getClass();
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).L4().a(str);
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).o4().e();
    }

    @Override // in.swiggy.android.bottombar.interfaces.e
    public final void K1(boolean z) {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).K1(z);
    }

    public final void L1() {
        androidx.databinding.z zVar = (androidx.databinding.z) ((z0) t1()).w.b;
        f1 f1Var = zVar instanceof f1 ? (f1) zVar : null;
        if (f1Var != null) {
            f7 f7Var = f1Var.K;
            ConstraintLayout constraintLayout = f1Var.x;
            if (((in.swiggy.android.discovery.pageviewmodels.k) u1()).f5().b) {
                androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
                qVar.g(constraintLayout);
                qVar.e(f7Var.f10142e.getId(), 3);
                qVar.h(f7Var.f10142e.getId(), 3, f1Var.I.getId(), 4);
                qVar.b(constraintLayout);
            }
        }
    }

    public final void M1(boolean z) {
        View view = this.p0;
        if (view == null) {
            return;
        }
        this.p0 = null;
        view.setOnTouchListener(null);
        int i2 = 0;
        view.setClickable(false);
        view.setFocusable(false);
        in.swiggy.android.composer.feature.referral.ui.t tVar = new in.swiggy.android.composer.feature.referral.ui.t(19, (DLSLottieAnimationView) view.findViewById(in.swiggy.android.commonapp.h.full_screen_overlay_lottie), this, view);
        if (!z || !view.isAttachedToWindow()) {
            view.animate().cancel();
            tVar.invoke();
        } else {
            view.setAlpha(1.0f);
            view.animate().cancel();
            view.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(500L).withEndAction(new e(tVar, i2)).start();
        }
    }

    public final void N1() {
        androidx.databinding.z zVar = (androidx.databinding.z) ((z0) t1()).A.b;
        a1 a1Var = zVar instanceof a1 ? (a1) zVar : null;
        if (a1Var == null) {
            return;
        }
        androidx.compose.runtime.internal.b bVar = a1Var.y;
        bVar.getClass();
        androidx.databinding.z zVar2 = (androidx.databinding.z) bVar.b;
        w0 w0Var = zVar2 instanceof w0 ? (w0) zVar2 : null;
        if (w0Var == null) {
            return;
        }
        ContextualTriggerView contextualTriggerView = w0Var.w;
        contextualTriggerView.getClass();
        dagger.a aVar = this.b2;
        if (aVar == null) {
            Intrinsics.l("deeplinkHandler");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) obj;
        if (this.T1 != null) {
            new f2(this, this, cVar, new in.swiggy.android.discovery.services.c(contextualTriggerView), null, null, 96).Y(((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) ((in.swiggy.android.discovery.pageviewmodels.k) u1()).n4().get()).g());
        } else {
            Intrinsics.l("kClassProvider");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [in.swiggy.android.discovery.fragment.g] */
    /* JADX WARN: Type inference failed for: r7v0, types: [in.swiggy.android.discovery.fragment.g] */
    public final void O1() {
        Object objB;
        if (in.swiggy.android.dodineoutwidgets.di.a.z(this)) {
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            String value = ((IFeatureFlags) E1().get()).getValue("im_rating_config");
            if (value == null) {
                value = "{\"track_delay\":5,\"eligible_orders_interval\":5,\"title\":\"Like Instamart?\",\"subtitle\":\"Mind giving us some feedback!\"}";
            }
            if (StringsKt.T(value)) {
                objB = null;
            } else {
                try {
                    kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                    rVar2.getClass();
                    objB = rVar2.b(value, in.swiggy.android.apputils.k.Companion.serializer());
                } catch (Throwable th) {
                    in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                    objB = null;
                }
            }
            in.swiggy.android.apputils.k kVar = (in.swiggy.android.apputils.k) objB;
            if (kVar == null) {
                kVar = new in.swiggy.android.apputils.k();
            }
            dagger.a aVar = this.f2;
            if (aVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            final in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) obj;
            com.google.android.play.core.splitinstall.l.W(bVar);
            String strB = kVar.b();
            String strA = kVar.a();
            String string = getString(in.swiggy.android.overlays.h.im_rating_popup_cta_yes);
            string.getClass();
            String string2 = getString(in.swiggy.android.overlays.h.im_rating_popup_cta_no);
            string2.getClass();
            final int i2 = 0;
            ?? r6 = new Function0(this) { // from class: in.swiggy.android.discovery.fragment.g
                public final /* synthetic */ DiscoveryFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    in.swiggy.android.analytics.newrelic.b bVar2 = bVar;
                    DiscoveryFragment discoveryFragment = this.b;
                    switch (i3) {
                        case 0:
                            int i4 = DiscoveryFragment.v2;
                            Object obj2 = discoveryFragment.I1().get();
                            obj2.getClass();
                            com.google.android.play.core.splitinstall.l.X((SharedPreferences) obj2, bVar2);
                            FragmentActivity activity = discoveryFragment.getActivity();
                            if (activity != null) {
                                in.swiggy.android.tejas.network.utils.i.r(activity);
                            }
                            break;
                        default:
                            int i5 = DiscoveryFragment.v2;
                            Object obj3 = discoveryFragment.I1().get();
                            obj3.getClass();
                            bVar2.a("im_custom_rating_skip_tapped", p0.e(new Pair("im_custom_rating_skip_tapped", Boolean.TRUE)));
                            SharedPreferences.Editor editorEdit = ((SharedPreferences) obj3).edit();
                            editorEdit.putLong("im_custom_rating_skip_ts", System.currentTimeMillis());
                            editorEdit.putInt("im_inapp_review_trigger_count", 0);
                            editorEdit.apply();
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            final int i3 = 1;
            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.restaurantlistingpage.repeatitems.e.A(strB, strA, string, string2, r6, new Function0(this) { // from class: in.swiggy.android.discovery.fragment.g
                public final /* synthetic */ DiscoveryFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    in.swiggy.android.analytics.newrelic.b bVar2 = bVar;
                    DiscoveryFragment discoveryFragment = this.b;
                    switch (i4) {
                        case 0:
                            int i5 = DiscoveryFragment.v2;
                            Object obj2 = discoveryFragment.I1().get();
                            obj2.getClass();
                            com.google.android.play.core.splitinstall.l.X((SharedPreferences) obj2, bVar2);
                            FragmentActivity activity = discoveryFragment.getActivity();
                            if (activity != null) {
                                in.swiggy.android.tejas.network.utils.i.r(activity);
                            }
                            break;
                        default:
                            int i6 = DiscoveryFragment.v2;
                            Object obj3 = discoveryFragment.I1().get();
                            obj3.getClass();
                            bVar2.a("im_custom_rating_skip_tapped", p0.e(new Pair("im_custom_rating_skip_tapped", Boolean.TRUE)));
                            SharedPreferences.Editor editorEdit = ((SharedPreferences) obj3).edit();
                            editorEdit.putLong("im_custom_rating_skip_ts", System.currentTimeMillis());
                            editorEdit.putInt("im_inapp_review_trigger_count", 0);
                            editorEdit.apply();
                            break;
                    }
                    return Unit.f87273a;
                }
            }), getChildFragmentManager(), "im_home_app_rating_dialog", false);
        }
    }

    @Override // in.swiggy.android.feature.address.dormantNudges.f
    public final void T() {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).l5();
    }

    @Override // in.swiggy.android.discovery.fragment.y
    public final void W() {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).Z4();
    }

    @Override // in.swiggy.android.apputils.interfaces.b
    public final String a1() {
        return B1().s();
    }

    @Override // in.swiggy.android.discovery.utils.locationdefaulting.a
    public final void d1() {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).a4();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        LinkedHashMap linkedHashMap = in.swiggy.android.perfmetrics.utils.a.f62144a;
        return "discovery-fragment-".concat(B1().s());
    }

    @Override // in.swiggy.android.perfkit.jankstats.g
    public final String k0() {
        return B1().i();
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final BusinessLine m0() {
        return ((in.swiggy.android.discovery.pageviewmodels.k) u1()).q4().c();
    }

    @Override // in.swiggy.android.mndutils.interfaces.v
    public final void n0(String str) {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).D5();
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).t4().w4().Z3(str);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FragmentActivity activity;
        Object objE;
        super.onCreate(bundle);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new DiscoveryFragment$listenToHabitFormationOnboardingEvents$1(this, null), 3);
        B1().H();
        dagger.a aVar = this.Y1;
        if (aVar == null) {
            Intrinsics.l("locationComponentService");
            throw null;
        }
        ((in.swiggy.android.fragmentservices.impl.e) aVar.get()).b(this.n2, this.p2, m0());
        if (in.swiggy.android.dish.dishviewmodels.s.O(B1())) {
            dagger.a aVar2 = this.a2;
            if (aVar2 == null) {
                Intrinsics.l("imLaunchUseCase");
                throw null;
            }
            if (((in.swiggy.android.feature.instamart.usecase.b) aVar2.get()).b() && (activity = getActivity()) != null) {
                Context applicationContext = activity.getApplicationContext();
                applicationContext.getClass();
                Object obj = E1().get();
                obj.getClass();
                String value = ((IFeatureFlags) obj).getValue("use_remote_work");
                boolean zO = com.facebook.appevents.j.O("true", true);
                if (value != null) {
                    zO = StringsKt.T(value) ? false : com.facebook.appevents.j.O(value, zO);
                }
                if (zO) {
                    objE = androidx.work.multiprocess.p.c(applicationContext);
                } else {
                    objE = androidx.work.impl.q.e(applicationContext);
                    objE.getClass();
                }
                if (this.c1 == null) {
                    Intrinsics.l("workerService");
                    throw null;
                }
                LayoutType layoutType = LayoutType.INSTAMART;
                layoutType.getClass();
                com.google.android.play.core.splitinstall.o.P(objE, layoutType);
                dagger.a aVar3 = this.a2;
                if (aVar3 == null) {
                    Intrinsics.l("imLaunchUseCase");
                    throw null;
                }
                ((in.swiggy.android.feature.instamart.usecase.b) aVar3.get()).c();
            }
        }
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).F5(getActivity() instanceof in.swiggy.android.discovery.interfaces.h);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        LinkedHashMap linkedHashMap = in.swiggy.android.perfmetrics.utils.a.f62144a;
        String strConcat = "discovery-fragment-".concat(((in.swiggy.android.discovery.pageviewmodels.k) u1()).q4().s());
        in.swiggy.android.discovery.utils.o.c(strConcat, "WrapperToFragment");
        in.swiggy.android.discovery.utils.o.d(strConcat, "FragmentToListingUC");
        if (m0() == BusinessLine.Events) {
            i2 = in.swiggy.android.apputils.d0.d(((in.swiggy.android.discovery.pageviewmodels.k) u1()).X4(), ((in.swiggy.android.discovery.pageviewmodels.k) u1()).q4().s(), m0());
        } else if (m0() == BusinessLine.Dineout) {
            in.swiggy.android.apputils.d0 d0VarX4 = ((in.swiggy.android.discovery.pageviewmodels.k) u1()).X4();
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).q4().s();
            i2 = d0VarX4.b();
        } else {
            i2 = in.swiggy.android.apputils.c.i(12, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.discovery.pageviewmodels.k) u1()).d4()).a(), m0());
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).u4().f(null);
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).s4().onDestroy();
        super.onDestroy();
        dagger.a aVar = this.c2;
        if (aVar == null) {
            Intrinsics.l("exoPlayerProvider");
            throw null;
        }
        ((in.swiggy.android.commonsui.exoplayerpool.c) aVar.get()).a();
        in.swiggy.android.utils.h hVarA = in.swiggy.android.utils.h.a();
        hVarA.f68028e.remove(this.q2);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        if (in.swiggy.android.dish.dishviewmodels.s.H(B1())) {
            u1 u1Var = this.A0;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.A0 = null;
            M1(false);
        }
        LifecycleOwner parentFragment = getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment : null;
        if (jVar != null && ((DiscoveryWrapperFragment) jVar).J1()) {
            ((in.swiggy.android.discovery.services.o) ((x4) D1().get()).b()).r();
        }
        super.onDestroyView();
        u1 u1Var2 = this.g2;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.g2 = null;
        u1 u1Var3 = this.h2;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        this.h2 = null;
        this.s2 = null;
        MatchHourFloatyView matchHourFloatyViewF1 = F1();
        if (matchHourFloatyViewF1 != null) {
            matchHourFloatyViewF1.o();
        }
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        in.swiggy.android.instamart_tooltip_kit.u.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).G5(z);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        s();
        LayoutInflater.Factory activity = getActivity();
        in.swiggy.android.commonsui.bindingadapters.interfaces.a aVar = activity instanceof in.swiggy.android.commonsui.bindingadapters.interfaces.a ? (in.swiggy.android.commonsui.bindingadapters.interfaces.a) activity : null;
        if (aVar != null) {
            aVar.l0();
            int i2 = in.swiggy.android.commonsui.rv.e.f32347a;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        Context context;
        super.onResume();
        if (in.swiggy.android.dish.dishviewmodels.s.R(B1())) {
            Context applicationContext = requireContext().getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application != null) {
                String str = in.swiggy.android.analytics.mixpanel.b.f30074a;
                String str2 = in.swiggy.android.dish.dishviewmodels.s.O(B1()) ? "instamart_home" : "instamart_discovery";
                Object obj = E1().get();
                obj.getClass();
                in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) ((in.swiggy.android.discovery.pageviewmodels.k) u1()).K4().get();
                ((in.swiggy.android.discovery.pageviewmodels.k) u1()).h4();
                in.swiggy.android.analytics.mixpanel.b.g(str2, application, (IFeatureFlags) obj, aVar);
            }
        }
        A1();
        if (((in.swiggy.android.discovery.pageviewmodels.k) u1()).t4().Z4().b && (context = getF30397e()) != null && in.swiggy.android.foodcartcommons.services.c.H(context)) {
            ((z0) t1()).f10142e.sendAccessibilityEvent(16384);
            View view = ((z0) t1()).f10142e;
            Context context2 = getF30397e();
            view.announceForAccessibility(context2 != null ? context2.getString(in.swiggy.android.commonapp.m.announce_dineout_home_page_content_description) : null);
        }
        dagger.a aVar2 = this.c2;
        if (aVar2 == null) {
            Intrinsics.l("exoPlayerProvider");
            throw null;
        }
        ((in.swiggy.android.commonsui.exoplayerpool.c) aVar2.get()).d();
        if (((in.swiggy.android.discovery.pageviewmodels.k) u1()).h5()) {
            s();
            return;
        }
        A();
        if (((SharedPreferences) I1().get()).getBoolean("home_screen_refresh_flag", false)) {
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).C5();
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).V3();
        }
        View view2 = this.k2;
        if (view2 != null) {
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
            in.swiggy.android.instamart_tooltip_kit.u.y(z.c(view2));
        }
        dagger.a aVar3 = this.i2;
        if (aVar3 == null) {
            Intrinsics.l("screenshotRecorder");
            throw null;
        }
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) ((in.swiggy.android.discovery.pageviewmodels.k) u1()).K4().get())).T();
        boolean zG5 = ((in.swiggy.android.discovery.pageviewmodels.k) u1()).g5();
        boolean zBooleanValue = ((Boolean) this.j2.getF87262a()).booleanValue();
        if (zT && zG5 && !zBooleanValue) {
            Object obj2 = aVar3.get();
            obj2.getClass();
            ((in.swiggy.android.screenshotcapture.internal.recording.d) obj2).e(getActivity(), B1().s());
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).k5(true);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).k5(false);
        super.onStop();
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).z4().d();
        dagger.a aVar = this.c2;
        if (aVar != null) {
            ((in.swiggy.android.commonsui.exoplayerpool.c) aVar.get()).b();
        } else {
            Intrinsics.l("exoPlayerProvider");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:200:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:202:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:203:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:206:0x05db  */
    /* JADX WARN: Code duplicated, block: B:233:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:234:0x06da  */
    /* JADX WARN: Code duplicated, block: B:236:0x06dd  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Context context;
        int color;
        Object failure;
        LayoutInflater.Factory activity;
        g0 g0Var;
        Context context2;
        androidx.compose.runtime.internal.b bVar;
        androidx.databinding.z zVar;
        f1 f1Var;
        ContextualTriggerView contextualTriggerView;
        ContextualTriggerView contextualTriggerView2;
        ContextualTriggerView contextualTriggerView3;
        ContextualTriggerView contextualTriggerView4;
        Long l2;
        in.swiggy.android.discovery.pageviewmodels.m mVar;
        e0 e0VarU3;
        view.getClass();
        Fragment parentFragment = getParentFragment();
        DiscoveryWrapperFragment discoveryWrapperFragment = parentFragment instanceof DiscoveryWrapperFragment ? (DiscoveryWrapperFragment) parentFragment : null;
        if (discoveryWrapperFragment != null && (mVar = (in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()) != null && (e0VarU3 = mVar.U3()) != null) {
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).U3(e0VarU3);
        }
        LayoutInflater.Factory activity2 = getActivity();
        in.swiggy.android.discovery.interfaces.h hVar = activity2 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity2 : null;
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).T3(hVar != null ? ((in.swiggy.android.mvvm.home.viewmodel.w) ((HomeActivity) hVar).D0()).T4().R3(B1().i(), B1().E()) : null);
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.discovery.pageviewmodels.k) u1()).u4().b;
        int i2 = 3;
        if (iVar != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new DiscoveryFragment$setupSwiggyOneLottieInSearchBar$1(this, iVar, null), 3);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.H(B1()) && ((in.swiggy.android.discovery.pageviewmodels.k) u1()).d5()) {
            u1 u1Var = this.A0;
            if (u1Var != null) {
                u1Var.e(null);
            }
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            this.A0 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new DiscoveryFragment$setupWelcomeLottieOverlayHosting$1(this, null), 3);
        }
        ImmutableMap immutableMap = this.W1;
        if (immutableMap == null) {
            Intrinsics.l("callbacks");
            throw null;
        }
        in.swiggy.android.discovery.fragmentcallback.f fVar = (in.swiggy.android.discovery.fragmentcallback.f) immutableMap.get(B1().k().getValue());
        if (fVar != null) {
            fVar.a();
        }
        super.onViewCreated(view, bundle);
        if (in.swiggy.android.dish.dishviewmodels.s.O(B1())) {
            dagger.a aVar = this.i2;
            if (aVar == null) {
                Intrinsics.l("screenshotRecorder");
                throw null;
            }
            boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) ((in.swiggy.android.discovery.pageviewmodels.k) u1()).K4().get())).T();
            boolean zG5 = ((in.swiggy.android.discovery.pageviewmodels.k) u1()).g5();
            boolean zBooleanValue = ((Boolean) this.j2.getF87262a()).booleanValue();
            if (zT && zG5 && !zBooleanValue) {
                Object obj = aVar.get();
                obj.getClass();
                ((in.swiggy.android.screenshotcapture.internal.recording.d) obj).c();
            }
        }
        LinkedHashMap linkedHashMap = in.swiggy.android.perfmetrics.utils.a.f62144a;
        Object obj2 = E1().get();
        obj2.getClass();
        String strConcat = "discovery-fragment-".concat(B1().s());
        if (in.swiggy.android.perfmetrics.utils.a.c((IFeatureFlags) obj2) && (l2 = (Long) in.swiggy.android.perfmetrics.utils.a.b.remove("discovery_fragmentMapper_to_onViewCreated")) != null) {
            in.swiggy.android.perfmetrics.utils.a.a(Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()), strConcat, "discovery_fragmentMapper_to_onViewCreated_ms");
        }
        Object obj3 = E1().get();
        obj3.getClass();
        if (in.swiggy.android.perfmetrics.utils.a.c((IFeatureFlags) obj3)) {
            in.swiggy.android.perfmetrics.utils.a.b.put("discovery_onViewCreated_to_landing_request", Long.valueOf(SystemClock.uptimeMillis()));
        }
        final int i3 = 2;
        final int i4 = 0;
        final int i5 = 1;
        if (((z0) t1()).A.m()) {
            androidx.databinding.z zVar2 = (androidx.databinding.z) ((z0) t1()).A.b;
            a1 a1Var = zVar2 instanceof a1 ? (a1) zVar2 : null;
            if (a1Var != null) {
                androidx.compose.runtime.internal.b bVar2 = a1Var.y;
                androidx.databinding.z zVar3 = (androidx.databinding.z) a1Var.z.b;
                in.swiggy.android.commonapp.databinding.q0 q0Var = zVar3 instanceof in.swiggy.android.commonapp.databinding.q0 ? (in.swiggy.android.commonapp.databinding.q0) zVar3 : null;
                if (q0Var != null) {
                    h0.Z(B1(), ((in.swiggy.android.discovery.pageviewmodels.k) u1()).V4(), q0Var, new b(this, i4));
                    if (bVar2.m()) {
                        androidx.databinding.z zVar4 = (androidx.databinding.z) bVar2.b;
                        w0 w0Var = zVar4 instanceof w0 ? (w0) zVar4 : null;
                        if (w0Var != null && (contextualTriggerView4 = w0Var.w) != null) {
                            SwiggyCommonRecyclerView swiggyCommonRecyclerView = q0Var.D.w;
                            swiggyCommonRecyclerView.getClass();
                            contextualTriggerView4.setupWithRecyclerView(swiggyCommonRecyclerView);
                        }
                    } else {
                        bVar2.o(new f(i4, this, a1Var, q0Var));
                    }
                }
                androidx.databinding.z zVar5 = (androidx.databinding.z) a1Var.A.b;
                r0 r0Var = zVar5 instanceof r0 ? (r0) zVar5 : null;
                if (r0Var != null) {
                    if (((in.swiggy.android.discovery.pageviewmodels.k) u1()).V4().f64514f) {
                        boolean zO = in.swiggy.android.dish.dishviewmodels.s.O(B1());
                        LayoutInflater.Factory activity3 = getActivity();
                        in.swiggy.android.discovery.interfaces.h hVar2 = activity3 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity3 : null;
                        if (hVar2 != null) {
                            ((HomeActivity) hVar2).I1(zO, in.swiggy.android.dish.dishviewmodels.s.u(B1()));
                        }
                    }
                    if (bVar2.m()) {
                        androidx.databinding.z zVar6 = (androidx.databinding.z) bVar2.b;
                        w0 w0Var2 = zVar6 instanceof w0 ? (w0) zVar6 : null;
                        if (w0Var2 != null && (contextualTriggerView3 = w0Var2.w) != null) {
                            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = r0Var.A.w;
                            swiggyCommonRecyclerView2.getClass();
                            contextualTriggerView3.setupWithRecyclerView(swiggyCommonRecyclerView2);
                        }
                    } else {
                        bVar2.o(new f(i5, this, a1Var, r0Var));
                    }
                    ((in.swiggy.android.discovery.pageviewmodels.k) u1()).t4().l4().p(r0Var.I);
                }
                androidx.databinding.z zVar7 = (androidx.databinding.z) a1Var.H.b;
                u0 u0Var = zVar7 instanceof u0 ? (u0) zVar7 : null;
                if (u0Var != null) {
                    if (((in.swiggy.android.discovery.pageviewmodels.k) u1()).V4().f64514f) {
                        boolean zO2 = in.swiggy.android.dish.dishviewmodels.s.O(B1());
                        LayoutInflater.Factory activity4 = getActivity();
                        in.swiggy.android.discovery.interfaces.h hVar3 = activity4 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity4 : null;
                        if (hVar3 != null) {
                            ((HomeActivity) hVar3).I1(zO2, in.swiggy.android.dish.dishviewmodels.s.u(B1()));
                        }
                    }
                    if (bVar2.m()) {
                        androidx.databinding.z zVar8 = (androidx.databinding.z) bVar2.b;
                        w0 w0Var3 = zVar8 instanceof w0 ? (w0) zVar8 : null;
                        if (w0Var3 != null && (contextualTriggerView2 = w0Var3.w) != null) {
                            SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = u0Var.A.w;
                            swiggyCommonRecyclerView3.getClass();
                            contextualTriggerView2.setupWithRecyclerView(swiggyCommonRecyclerView3);
                        }
                    } else {
                        bVar2.o(new f(i3, this, a1Var, u0Var));
                    }
                }
                androidx.databinding.z zVar9 = (androidx.databinding.z) a1Var.G.b;
                s0 s0Var = zVar9 instanceof s0 ? (s0) zVar9 : null;
                if (s0Var != null) {
                    h0.a0(B1(), ((in.swiggy.android.discovery.pageviewmodels.k) u1()).V4(), s0Var, new b(this, i3));
                    if (bVar2.m()) {
                        androidx.databinding.z zVar10 = (androidx.databinding.z) bVar2.b;
                        w0 w0Var4 = zVar10 instanceof w0 ? (w0) zVar10 : null;
                        if (w0Var4 != null && (contextualTriggerView = w0Var4.w) != null) {
                            SwiggyCommonRecyclerView swiggyCommonRecyclerView4 = s0Var.C.w;
                            swiggyCommonRecyclerView4.getClass();
                            contextualTriggerView.setupWithRecyclerView(swiggyCommonRecyclerView4);
                        }
                    } else {
                        bVar2.o(new f(i2, this, a1Var, s0Var));
                    }
                }
            }
        }
        if (((z0) t1()).y.m()) {
            androidx.databinding.z zVar11 = (androidx.databinding.z) ((z0) t1()).y.b;
            o0 o0Var = zVar11 instanceof o0 ? (o0) zVar11 : null;
            if (o0Var != null) {
                ((in.swiggy.android.discovery.pageviewmodels.k) u1()).t4().l4().p(o0Var.p0);
            }
        }
        Object obj4 = D1().get();
        obj4.getClass();
        x4 x4Var = (x4) obj4;
        dagger.a aVar2 = this.y1;
        if (aVar2 == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        Object obj5 = aVar2.get();
        obj5.getClass();
        in.swiggy.android.discovery.services.a aVar3 = (in.swiggy.android.discovery.services.a) obj5;
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        dagger.a aVar4 = this.U1;
        if (aVar4 == null) {
            Intrinsics.l("cartCommunicationService");
            throw null;
        }
        w4 w4Var = new w4(x4Var, aVar3, viewLifecycleOwner3, (in.swiggy.android.cartkit.interfaces.a) aVar4.get());
        w4Var.b(((in.swiggy.android.discovery.pageviewmodels.k) u1()).H4());
        w4Var.e(((in.swiggy.android.discovery.pageviewmodels.k) u1()).r4());
        w4Var.i(((in.swiggy.android.discovery.pageviewmodels.k) u1()).T4());
        w4Var.f((MediatorLiveData) ((in.swiggy.android.discovery.pageviewmodels.k) u1()).B4());
        w4Var.c(((in.swiggy.android.discovery.pageviewmodels.k) u1()).G4());
        dagger.a aVar5 = this.C1;
        if (aVar5 == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        w4Var.d(((in.swiggy.android.mndutils.interfaces.p) aVar5.get()).f());
        w4Var.h(((in.swiggy.android.discovery.pageviewmodels.k) u1()).P4());
        LayoutInflater.Factory activity5 = getActivity();
        in.swiggy.android.discovery.interfaces.h hVar4 = activity5 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity5 : null;
        if (hVar4 != null) {
            LiveData liveDataD1 = ((HomeActivity) hVar4).d1(((in.swiggy.android.discovery.pageviewmodels.k) u1()).q4().i(), B1().E());
            if (liveDataD1 != null) {
                w4Var.g(liveDataD1);
            }
        }
        int i6 = 5;
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).g4().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(i6, new d(this, 6)));
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass6(null), 3);
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        viewLifecycleOwner4.getClass();
        Object obj6 = ((in.swiggy.android.discovery.pageviewmodels.k) u1()).j4().get();
        obj6.getClass();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) obj6;
        dagger.a aVar6 = this.U1;
        if (aVar6 == null) {
            Intrinsics.l("cartCommunicationService");
            throw null;
        }
        Object obj7 = aVar6.get();
        obj7.getClass();
        new androidx.constraintlayout.core.motion.utils.f(viewLifecycleOwner4, kVar, (in.swiggy.android.cartkit.interfaces.a) obj7, ((in.swiggy.android.discovery.pageviewmodels.k) u1()).L2()).o(((in.swiggy.android.discovery.pageviewmodels.k) u1()).v4().b());
        LifecycleOwner parentFragment2 = getParentFragment();
        in.swiggy.android.discovery.interfaces.j jVar = parentFragment2 instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) parentFragment2 : null;
        boolean zE = Intrinsics.e(jVar != null ? Boolean.valueOf(((DiscoveryWrapperFragment) jVar).J1()) : null, Boolean.TRUE);
        d dVar = this.t2;
        if (zE) {
            in.swiggy.android.discovery.services.o oVar = (in.swiggy.android.discovery.services.o) ((x4) D1().get()).b();
            oVar.s0(dVar);
            oVar.t0(this.u2);
        } else if (jVar != null) {
            ConstraintLayout constraintLayout = ((s1) ((DiscoveryWrapperFragment) jVar).t1()).w;
            constraintLayout.getClass();
            constraintLayout.addOnLayoutChangeListener(new j(i4, this, constraintLayout));
            dVar.invoke(Integer.valueOf(constraintLayout.getHeight()));
        }
        in.swiggy.android.utils.h.a().f68028e.add(this.q2);
        ((in.swiggy.android.feature.menuv2.viewmodel.i) this.l2.getF87262a()).J3().observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new d(this, 4)));
        in.swiggy.android.locationhalfcard.handler.c cVarF4 = ((in.swiggy.android.discovery.pageviewmodels.k) u1()).F4();
        if (cVarF4 != null && !cVarF4.c()) {
            cVarF4.a();
        }
        if (in.swiggy.android.dish.dishviewmodels.s.R(B1())) {
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
            Object obj8 = I1().get();
            obj8.getClass();
            Object obj9 = E1().get();
            obj9.getClass();
            if (in.swiggy.android.instamart_tooltip_kit.u.z((SharedPreferences) obj8, (IFeatureFlags) obj9, null, null)) {
                if (((z0) t1()).A.m()) {
                    androidx.databinding.z zVar12 = (androidx.databinding.z) ((z0) t1()).A.b;
                    a1 a1Var2 = zVar12 instanceof a1 ? (a1) zVar12 : null;
                    if (a1Var2 != null) {
                        final androidx.compose.runtime.internal.b bVar3 = a1Var2.G;
                        bVar3.getClass();
                        bVar3.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.discovery.fragment.i
                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub, View view2) {
                                int i7 = i4;
                                DiscoveryFragment discoveryFragment = this;
                                androidx.compose.runtime.internal.b bVar4 = bVar3;
                                switch (i7) {
                                    case 0:
                                        int i8 = DiscoveryFragment.v2;
                                        androidx.databinding.z zVar13 = (androidx.databinding.z) bVar4.b;
                                        s0 s0Var2 = zVar13 instanceof s0 ? (s0) zVar13 : null;
                                        if (s0Var2 != null) {
                                            CustomAppBarLayout customAppBarLayout = s0Var2.A;
                                            discoveryFragment.k2 = customAppBarLayout;
                                            BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                            in.swiggy.android.instamart_tooltip_kit.u.y(z.c(customAppBarLayout));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        int i9 = DiscoveryFragment.v2;
                                        androidx.databinding.z zVar14 = (androidx.databinding.z) bVar4.b;
                                        u0 u0Var2 = zVar14 instanceof u0 ? (u0) zVar14 : null;
                                        if (u0Var2 != null) {
                                            ConstraintLayout constraintLayout2 = u0Var2.y;
                                            discoveryFragment.k2 = constraintLayout2;
                                            BucketKey$BucketKeyValue bucketKey$BucketKeyValue3 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                            in.swiggy.android.instamart_tooltip_kit.u.y(z.c(constraintLayout2));
                                            break;
                                        }
                                        break;
                                    default:
                                        int i10 = DiscoveryFragment.v2;
                                        androidx.databinding.z zVar15 = (androidx.databinding.z) bVar4.b;
                                        l5 l5Var = zVar15 instanceof l5 ? (l5) zVar15 : null;
                                        if (l5Var != null) {
                                            View view3 = l5Var.f10142e;
                                            discoveryFragment.k2 = view3;
                                            BucketKey$BucketKeyValue bucketKey$BucketKeyValue4 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                            in.swiggy.android.instamart_tooltip_kit.u.y(z.c(view3));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        final androidx.compose.runtime.internal.b bVar4 = a1Var2.H;
                        bVar4.getClass();
                        bVar4.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.discovery.fragment.i
                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub, View view2) {
                                int i7 = i5;
                                DiscoveryFragment discoveryFragment = this;
                                androidx.compose.runtime.internal.b bVar5 = bVar4;
                                switch (i7) {
                                    case 0:
                                        int i8 = DiscoveryFragment.v2;
                                        androidx.databinding.z zVar13 = (androidx.databinding.z) bVar5.b;
                                        s0 s0Var2 = zVar13 instanceof s0 ? (s0) zVar13 : null;
                                        if (s0Var2 != null) {
                                            CustomAppBarLayout customAppBarLayout = s0Var2.A;
                                            discoveryFragment.k2 = customAppBarLayout;
                                            BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                            in.swiggy.android.instamart_tooltip_kit.u.y(z.c(customAppBarLayout));
                                            break;
                                        }
                                        break;
                                    case 1:
                                        int i9 = DiscoveryFragment.v2;
                                        androidx.databinding.z zVar14 = (androidx.databinding.z) bVar5.b;
                                        u0 u0Var2 = zVar14 instanceof u0 ? (u0) zVar14 : null;
                                        if (u0Var2 != null) {
                                            ConstraintLayout constraintLayout2 = u0Var2.y;
                                            discoveryFragment.k2 = constraintLayout2;
                                            BucketKey$BucketKeyValue bucketKey$BucketKeyValue3 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                            in.swiggy.android.instamart_tooltip_kit.u.y(z.c(constraintLayout2));
                                            break;
                                        }
                                        break;
                                    default:
                                        int i10 = DiscoveryFragment.v2;
                                        androidx.databinding.z zVar15 = (androidx.databinding.z) bVar5.b;
                                        l5 l5Var = zVar15 instanceof l5 ? (l5) zVar15 : null;
                                        if (l5Var != null) {
                                            View view3 = l5Var.f10142e;
                                            discoveryFragment.k2 = view3;
                                            BucketKey$BucketKeyValue bucketKey$BucketKeyValue4 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                            in.swiggy.android.instamart_tooltip_kit.u.y(z.c(view3));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        bVar = ((z0) t1()).w;
                        bVar.getClass();
                        if (bVar.m()) {
                            zVar = (androidx.databinding.z) ((z0) t1()).w.b;
                            if (zVar instanceof f1) {
                                f1Var = (f1) zVar;
                            } else {
                                f1Var = null;
                            }
                            if (f1Var != null) {
                                final androidx.compose.runtime.internal.b bVar5 = f1Var.J;
                                bVar5.getClass();
                                bVar5.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.discovery.fragment.i
                                    @Override // android.view.ViewStub.OnInflateListener
                                    public final void onInflate(ViewStub viewStub, View view2) {
                                        int i7 = i3;
                                        DiscoveryFragment discoveryFragment = this;
                                        androidx.compose.runtime.internal.b bVar6 = bVar5;
                                        switch (i7) {
                                            case 0:
                                                int i8 = DiscoveryFragment.v2;
                                                androidx.databinding.z zVar13 = (androidx.databinding.z) bVar6.b;
                                                s0 s0Var2 = zVar13 instanceof s0 ? (s0) zVar13 : null;
                                                if (s0Var2 != null) {
                                                    CustomAppBarLayout customAppBarLayout = s0Var2.A;
                                                    discoveryFragment.k2 = customAppBarLayout;
                                                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                                    in.swiggy.android.instamart_tooltip_kit.u.y(z.c(customAppBarLayout));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                int i9 = DiscoveryFragment.v2;
                                                androidx.databinding.z zVar14 = (androidx.databinding.z) bVar6.b;
                                                u0 u0Var2 = zVar14 instanceof u0 ? (u0) zVar14 : null;
                                                if (u0Var2 != null) {
                                                    ConstraintLayout constraintLayout2 = u0Var2.y;
                                                    discoveryFragment.k2 = constraintLayout2;
                                                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue3 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                                    in.swiggy.android.instamart_tooltip_kit.u.y(z.c(constraintLayout2));
                                                    break;
                                                }
                                                break;
                                            default:
                                                int i10 = DiscoveryFragment.v2;
                                                androidx.databinding.z zVar15 = (androidx.databinding.z) bVar6.b;
                                                l5 l5Var = zVar15 instanceof l5 ? (l5) zVar15 : null;
                                                if (l5Var != null) {
                                                    View view3 = l5Var.f10142e;
                                                    discoveryFragment.k2 = view3;
                                                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue4 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                                    in.swiggy.android.instamart_tooltip_kit.u.y(z.c(view3));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                    }
                } else {
                    bVar = ((z0) t1()).w;
                    bVar.getClass();
                    if (bVar.m()) {
                        zVar = (androidx.databinding.z) ((z0) t1()).w.b;
                        if (zVar instanceof f1) {
                            f1Var = (f1) zVar;
                        } else {
                            f1Var = null;
                        }
                        if (f1Var != null) {
                            final androidx.compose.runtime.internal.b bVar6 = f1Var.J;
                            bVar6.getClass();
                            bVar6.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.discovery.fragment.i
                                @Override // android.view.ViewStub.OnInflateListener
                                public final void onInflate(ViewStub viewStub, View view2) {
                                    int i7 = i3;
                                    DiscoveryFragment discoveryFragment = this;
                                    androidx.compose.runtime.internal.b bVar7 = bVar6;
                                    switch (i7) {
                                        case 0:
                                            int i8 = DiscoveryFragment.v2;
                                            androidx.databinding.z zVar13 = (androidx.databinding.z) bVar7.b;
                                            s0 s0Var2 = zVar13 instanceof s0 ? (s0) zVar13 : null;
                                            if (s0Var2 != null) {
                                                CustomAppBarLayout customAppBarLayout = s0Var2.A;
                                                discoveryFragment.k2 = customAppBarLayout;
                                                BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                                in.swiggy.android.instamart_tooltip_kit.u.y(z.c(customAppBarLayout));
                                                break;
                                            }
                                            break;
                                        case 1:
                                            int i9 = DiscoveryFragment.v2;
                                            androidx.databinding.z zVar14 = (androidx.databinding.z) bVar7.b;
                                            u0 u0Var2 = zVar14 instanceof u0 ? (u0) zVar14 : null;
                                            if (u0Var2 != null) {
                                                ConstraintLayout constraintLayout2 = u0Var2.y;
                                                discoveryFragment.k2 = constraintLayout2;
                                                BucketKey$BucketKeyValue bucketKey$BucketKeyValue3 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                                in.swiggy.android.instamart_tooltip_kit.u.y(z.c(constraintLayout2));
                                                break;
                                            }
                                            break;
                                        default:
                                            int i10 = DiscoveryFragment.v2;
                                            androidx.databinding.z zVar15 = (androidx.databinding.z) bVar7.b;
                                            l5 l5Var = zVar15 instanceof l5 ? (l5) zVar15 : null;
                                            if (l5Var != null) {
                                                View view3 = l5Var.f10142e;
                                                discoveryFragment.k2 = view3;
                                                BucketKey$BucketKeyValue bucketKey$BucketKeyValue4 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                                                in.swiggy.android.instamart_tooltip_kit.u.y(z.c(view3));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                    }
                }
            }
        }
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass10(null), 3);
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        viewLifecycleOwner5.getClass();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner5), null, null, new AnonymousClass11(null), 3);
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        viewLifecycleOwner6.getClass();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner6), null, null, new AnonymousClass12(null), 3);
        if (((z0) t1()).w.m()) {
            L1();
        } else {
            ((z0) t1()).w.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.discovery.fragment.h
                public final /* synthetic */ DiscoveryFragment b;

                {
                    this.b = this;
                }

                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub, View view2) {
                    int i7 = i5;
                    DiscoveryFragment discoveryFragment = this.b;
                    switch (i7) {
                        case 0:
                            int i8 = DiscoveryFragment.v2;
                            MatchHourFloatyView matchHourFloatyViewF1 = discoveryFragment.F1();
                            if (matchHourFloatyViewF1 != null) {
                                matchHourFloatyViewF1.setInteractionListener(((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).M4());
                            }
                            view2.getClass();
                            if (view2.getVisibility() == 0) {
                                in.swiggy.android.discovery.pageviewmodels.k kVar2 = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1();
                                in.swiggy.matchhours_kit.state.f fVarE = kVar2.M4().e();
                                if (fVarE != null) {
                                    kVar2.y3.setValue(new in.swiggy.android.commons.utils.l(new w1(fVarE)));
                                }
                            }
                            break;
                        default:
                            int i9 = DiscoveryFragment.v2;
                            discoveryFragment.L1();
                            break;
                    }
                }
            });
        }
        boolean zW = in.swiggy.android.menu.header.s.w(((in.swiggy.android.discovery.pageviewmodels.k) u1()).X4().e(((in.swiggy.android.discovery.pageviewmodels.k) u1()).q4().c(), null, ((in.swiggy.android.discovery.pageviewmodels.k) u1()).q4().s()));
        if (m0() == BusinessLine.Dineout) {
            View view2 = getView();
            if ((view2 != null && (context2 = view2.getContext()) != null) || (context2 = getF30397e()) != null) {
                TypedArray typedArrayObtainStyledAttributes = context2.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.canvasPrimary});
                typedArrayObtainStyledAttributes.getClass();
                color = typedArrayObtainStyledAttributes.getColor(0, 0);
                typedArrayObtainStyledAttributes.recycle();
                activity = getActivity();
                if (activity instanceof g0) {
                    g0Var = (g0) activity;
                } else {
                    g0Var = null;
                }
                if (g0Var != null) {
                    g0Var.a(color, zW);
                }
            }
        } else {
            if (zW) {
                color = -16777216;
            } else {
                View view3 = getView();
                if ((view3 != null && (context = view3.getContext()) != null) || (context = getF30397e()) != null) {
                    TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.colorBackgroundPrimary});
                    typedArrayObtainStyledAttributes2.getClass();
                    color = typedArrayObtainStyledAttributes2.getColor(0, -1);
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
            activity = getActivity();
            if (activity instanceof g0) {
                g0Var = (g0) activity;
            } else {
                g0Var = null;
            }
            if (g0Var != null) {
                g0Var.a(color, zW);
            }
        }
        ((z0) t1()).z.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.discovery.fragment.h
            public final /* synthetic */ DiscoveryFragment b;

            {
                this.b = this;
            }

            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view4) {
                int i7 = i4;
                DiscoveryFragment discoveryFragment = this.b;
                switch (i7) {
                    case 0:
                        int i8 = DiscoveryFragment.v2;
                        MatchHourFloatyView matchHourFloatyViewF1 = discoveryFragment.F1();
                        if (matchHourFloatyViewF1 != null) {
                            matchHourFloatyViewF1.setInteractionListener(((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).M4());
                        }
                        view4.getClass();
                        if (view4.getVisibility() == 0) {
                            in.swiggy.android.discovery.pageviewmodels.k kVar2 = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1();
                            in.swiggy.matchhours_kit.state.f fVarE = kVar2.M4().e();
                            if (fVarE != null) {
                                kVar2.y3.setValue(new in.swiggy.android.commons.utils.l(new w1(fVarE)));
                            }
                        }
                        break;
                    default:
                        int i9 = DiscoveryFragment.v2;
                        discoveryFragment.L1();
                        break;
                }
            }
        });
        if (!com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.discovery.pageviewmodels.k) u1()).d4()).a()) && (in.swiggy.android.dish.dishviewmodels.s.O(B1()) || in.swiggy.android.dish.dishviewmodels.s.H(B1()))) {
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).y4().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(i6, new d(this, i2)));
        }
        int i7 = 7;
        if (in.swiggy.android.dish.dishviewmodels.s.O(((in.swiggy.android.discovery.pageviewmodels.k) u1()).q4())) {
            MutableLiveData mutableLiveData = in.swiggy.android.discovery.contextualtrigger.triggers.m.f41758a;
            in.swiggy.android.discovery.contextualtrigger.triggers.m.a().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(i6, new d(this, i7)));
            Context context3 = getF30397e();
            if (context3 != null) {
                File cacheDir = context3.getCacheDir();
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
                kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a, null, new DiscoveryFragment$cacheImCartCroutonLottiesIfNeeded$1(cacheDir, context3, null), 2);
            }
            Context context4 = getF30397e();
            if (context4 != null) {
                File cacheDir2 = context4.getCacheDir();
                LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(this);
                kotlinx.coroutines.scheduling.e eVar2 = kotlinx.coroutines.o0.f88175a;
                kotlinx.coroutines.n.w(lifecycleScope2, kotlinx.coroutines.scheduling.d.f88225a, null, new DiscoveryFragment$cacheSwitchItemLottieIfNeeded$1(cacheDir2, context4, null), 2);
            }
            boolean zO3 = com.facebook.appevents.j.O(((IFeatureFlags) E1().get()).getValue("android_im_rating_config_kill_switch"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
            if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) v1()).a()) && !zO3) {
                u1 u1Var2 = this.g2;
                if (u1Var2 != null) {
                    u1Var2.e(null);
                }
                LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
                viewLifecycleOwner7.getClass();
                this.g2 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner7), null, null, new DiscoveryFragment$initImRatingListeners$1(this, null), 3);
                if (!com.google.android.play.core.splitinstall.l.q()) {
                    in.swiggy.android.feature.home.c cVarW3 = ((in.swiggy.android.discovery.pageviewmodels.k) u1()).s4().W3();
                    if ((cVarW3 != null ? cVarW3.e() : null) == null) {
                        Object obj10 = I1().get();
                        obj10.getClass();
                        SharedPreferences sharedPreferences = (SharedPreferences) obj10;
                        String string = sharedPreferences.getString("im_pending_rating_action", null);
                        if (string != null) {
                            try {
                                kotlin.k kVar2 = Result.b;
                                failure = IMRatingManager$IMRatingAction.valueOf(string);
                            } catch (Throwable th) {
                                kotlin.k kVar3 = Result.b;
                                failure = new Result.Failure(th);
                            }
                            if (failure instanceof Result.Failure) {
                                failure = null;
                            }
                            IMRatingManager$IMRatingAction iMRatingManager$IMRatingAction = (IMRatingManager$IMRatingAction) failure;
                            if (iMRatingManager$IMRatingAction != null && iMRatingManager$IMRatingAction != IMRatingManager$IMRatingAction.SUPPRESS) {
                                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                editorEdit.remove("im_pending_rating_action");
                                editorEdit.apply();
                                int i8 = k.f41923a[iMRatingManager$IMRatingAction.ordinal()];
                                if (i8 == 1) {
                                    ((in.swiggy.android.discovery.services.o) ((x4) D1().get()).b()).k();
                                } else if (i8 == 2) {
                                    O1();
                                } else if (i8 != 3) {
                                    androidx.work.impl.model.p.j();
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (in.swiggy.android.dish.dishviewmodels.s.O(((in.swiggy.android.discovery.pageviewmodels.k) u1()).q4()) || ((in.swiggy.android.discovery.pageviewmodels.k) u1()).q4().B()) {
            u1 u1Var3 = this.h2;
            if (u1Var3 != null) {
                u1Var3.e(null);
            }
            LifecycleOwner viewLifecycleOwner8 = getViewLifecycleOwner();
            viewLifecycleOwner8.getClass();
            this.h2 = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner8), null, null, new DiscoveryFragment$listenToRatingRefreshEvents$1(this, null), 3);
        }
        if (((z0) t1()).A.m()) {
            androidx.databinding.z zVar13 = (androidx.databinding.z) ((z0) t1()).A.b;
            a1 a1Var3 = zVar13 instanceof a1 ? (a1) zVar13 : null;
            q0 q0Var2 = ((in.swiggy.android.discovery.pageviewmodels.k) u1()).Q4().f46798i;
            LifecycleOwner viewLifecycleOwner9 = getViewLifecycleOwner();
            viewLifecycleOwner9.getClass();
            new in.swiggy.dls.componentkit.basecrouton.ui.j(q0Var2, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner9), getViewLifecycleOwner().getLifecycle(), new q(a1Var3, i7));
        }
        if (B1().z()) {
            if (in.swiggy.android.widget.list.expandable.cta.di.a.P(this) != null) {
                androidx.databinding.z zVar14 = (androidx.databinding.z) ((z0) t1()).y.b;
                o0 o0Var2 = zVar14 instanceof o0 ? (o0) zVar14 : null;
                if (o0Var2 != null) {
                    ConstraintLayout constraintLayout2 = o0Var2.c1;
                    constraintLayout2.getClass();
                    kotlin.jvm.internal.u.f(constraintLayout2, false, true);
                }
            } else {
                androidx.databinding.z zVar15 = (androidx.databinding.z) ((z0) t1()).y.b;
                o0 o0Var3 = zVar15 instanceof o0 ? (o0) zVar15 : null;
                if (o0Var3 != null) {
                    o0Var3.c1.setPadding(0, 0, 0, kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.j(48.0f, getF30397e())));
                }
            }
        }
        Fragment parentFragment3 = getParentFragment();
        Bundle arguments = parentFragment3 != null ? parentFragment3.getArguments() : null;
        String strI = B1().i();
        if ((arguments != null ? arguments.getBoolean("from_share", false) : false) && Intrinsics.e(strI != null ? Boolean.valueOf(StringsKt.K(strI, "from_share", false)) : null, Boolean.TRUE)) {
            Fragment parentFragment4 = getParentFragment();
            Bundle arguments2 = parentFragment4 != null ? parentFragment4.getArguments() : null;
            ArrayList parcelableArrayList = arguments2 != null ? arguments2.getParcelableArrayList("shared_file_uris_for_print") : null;
            if (((parcelableArrayList == null || parcelableArrayList.isEmpty()) ? 1 : 0) != 0) {
                return;
            }
            ((in.swiggy.android.discovery.pageviewmodels.k) u1()).R4().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(i6, new l0(25, this, parcelableArrayList)));
        }
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void s() {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).n5();
        MatchHourFloatyView matchHourFloatyViewF1 = F1();
        if (matchHourFloatyViewF1 != null) {
            matchHourFloatyViewF1.q();
        }
        VideoPopupState videoPopupState = VideoPopupState.HIDE;
        videoPopupState.getClass();
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).J5(videoPopupState);
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void v(boolean z) {
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).G5(z);
        org.jose4j.jwa.e eVar = this.m2;
        if (eVar != null) {
            eVar.C(!z);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void w() {
        ((in.swiggy.android.discovery.services.o) ((x4) D1().get()).b()).n(true, m0());
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment
    public final HashMap w1() {
        HashMap map = new HashMap();
        if (in.swiggy.android.dish.dishviewmodels.s.S(B1())) {
            map = (HashMap) ((in.swiggy.android.mvvm.o) ((in.swiggy.android.mvvm.g) J1().get())).K.getF87262a();
        }
        if (in.swiggy.android.dish.dishviewmodels.s.O(B1())) {
            map = (HashMap) ((in.swiggy.android.mvvm.g) J1().get()).f57545i.getF87262a();
        }
        if (B1().A()) {
            map = (HashMap) ((in.swiggy.android.mvvm.g) J1().get()).f57547k.getF87262a();
        }
        if (B1().B()) {
            map = (HashMap) ((in.swiggy.android.mvvm.g) J1().get()).f57546j.getF87262a();
        }
        if (in.swiggy.android.dish.dishviewmodels.s.H(B1())) {
            map = (HashMap) ((in.swiggy.android.mvvm.o) ((in.swiggy.android.mvvm.g) J1().get())).L.getF87262a();
        }
        return in.swiggy.android.dish.dishviewmodels.s.T(B1()) ? (HashMap) ((in.swiggy.android.mvvm.g) J1().get()).f57548l.getF87262a() : map;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment
    public final BusinessLine y1() {
        return ((in.swiggy.android.discovery.pageviewmodels.k) u1()).q4().c();
    }

    @Override // in.swiggy.android.apputils.interfaces.g
    public final void z() {
        if (((z0) t1()).A.m()) {
            androidx.databinding.z zVar = (androidx.databinding.z) ((z0) t1()).A.b;
            a1 a1Var = zVar instanceof a1 ? (a1) zVar : null;
            if (a1Var != null) {
                androidx.databinding.z zVar2 = (androidx.databinding.z) a1Var.z.b;
                in.swiggy.android.commonapp.databinding.q0 q0Var = zVar2 instanceof in.swiggy.android.commonapp.databinding.q0 ? (in.swiggy.android.commonapp.databinding.q0) zVar2 : null;
                if (q0Var != null) {
                    c3 c3Var = q0Var.L;
                    c3Var.getClass();
                    (in.swiggy.android.dish.dishviewmodels.s.O(B1()) ? c3Var.x.getAddressIcon() : c3Var.w.getIconIvBinding()).setAlpha(1.0f);
                }
                androidx.databinding.z zVar3 = (androidx.databinding.z) a1Var.G.b;
                s0 s0Var = zVar3 instanceof s0 ? (s0) zVar3 : null;
                if (s0Var != null) {
                    c3 c3Var2 = s0Var.H;
                    c3Var2.getClass();
                    c3Var2.x.getAddressIcon().setAlpha(1.0f);
                }
            }
        }
        if (((in.swiggy.android.discovery.pageviewmodels.k) u1()).t4().q4().b) {
            C1();
            in.swiggy.android.commonapp.navigator.e.Q(this);
        }
        ((in.swiggy.android.discovery.pageviewmodels.k) u1()).r5();
    }
}
