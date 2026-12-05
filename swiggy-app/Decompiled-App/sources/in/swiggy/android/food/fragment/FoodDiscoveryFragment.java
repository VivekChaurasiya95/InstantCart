package in.swiggy.android.food.fragment;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.i0;
import androidx.camera.camera2.internal.f2;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.z;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.z1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.q;
import in.swiggy.android.discovery.contextualtrigger.triggers.l;
import in.swiggy.android.discovery.fragment.y;
import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.food.databinding.k;
import in.swiggy.android.food.pmm.i;
import in.swiggy.android.food.pmm.m;
import in.swiggy.android.foodcommons.databinding.h;
import in.swiggy.android.mndutils.enums.LocationHalfCardAction;
import in.swiggy.android.mndutils.interfaces.s;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mndutils.interfaces.u;
import in.swiggy.android.mndutils.interfaces.v;
import in.swiggy.android.mndutils.navigation.w1;
import in.swiggy.android.mndutils.navigation.w4;
import in.swiggy.android.mndutils.navigation.x4;
import in.swiggy.android.mvvm.home.services.j;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.splashcommon.models.InitialSplashPage;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u00102\u00020\u00112\u00020\u00122\u00020\u00132\u00020\u00142\u00020\u00152\u00020\u0016B\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/food/fragment/FoodDiscoveryFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/food/pageviewmodels/y;", "Lin/swiggy/android/food/databinding/k;", "Lin/swiggy/android/mndutils/interfaces/u;", "Lin/swiggy/android/bottombar/interfaces/b;", "Lin/swiggy/android/feature/address/dormantNudges/f;", "Lin/swiggy/android/swiggylynx/interfaces/a;", "Lin/swiggy/android/feature/address/smartNudges/a;", "Lin/swiggy/android/bottombar/interfaces/d;", "Lin/swiggy/android/bottombar/interfaces/c;", "Lin/swiggy/android/commonsui/view/q;", "Lin/swiggy/android/discovery/utils/locationdefaulting/a;", "Lin/swiggy/android/clusterwidget/masthead/e;", "Lin/swiggy/android/apputils/interfaces/b;", "Lin/swiggy/android/apputils/interfaces/g;", "Lin/swiggy/android/discovery/fragment/y;", "Lin/swiggy/android/mndutils/interfaces/v;", "Lin/swiggy/android/discovery/permissions/pushnotification/e;", "Lin/swiggy/android/discovery/interfaces/d;", "Lin/swiggy/android/bottombar/interfaces/e;", "Lin/swiggy/android/perfkit/utils/a;", "Lin/swiggy/android/discovery/fragment/a;", "<init>", "()V", "food"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FoodDiscoveryFragment extends BaseFragment implements u, in.swiggy.android.bottombar.interfaces.b, in.swiggy.android.feature.address.dormantNudges.f, in.swiggy.android.swiggylynx.interfaces.a, in.swiggy.android.feature.address.smartNudges.a, in.swiggy.android.bottombar.interfaces.d, in.swiggy.android.bottombar.interfaces.c, q, in.swiggy.android.discovery.utils.locationdefaulting.a, in.swiggy.android.clusterwidget.masthead.e, in.swiggy.android.apputils.interfaces.b, in.swiggy.android.apputils.interfaces.g, y, v, in.swiggy.android.discovery.permissions.pushnotification.e, in.swiggy.android.discovery.interfaces.d, in.swiggy.android.bottombar.interfaces.e, in.swiggy.android.perfkit.utils.a, in.swiggy.android.discovery.fragment.a {
    public static final /* synthetic */ int m2 = 0;
    public in.swiggy.android.deeplink.c A0;
    public dagger.a A1;
    public l C0;
    public dagger.a C1;
    public final Lazy T1;
    public t U1;
    public SwiggyCommonRecyclerView V1;
    public View W1;
    public FrameLayout X1;
    public FrameLayout Y1;
    public in.swiggy.android.food.pathways.e Z1;
    public int a2;
    public final Lazy b2;
    public x4 c0;
    public IFeatureFlags c1;
    public i c2;
    public final ViewModelLazy d2;
    public final ObservableBoolean e1;
    public final ViewModelLazy e2;
    public final org.jose4j.jwa.e f2;
    public in.swiggy.android.fragmentservices.impl.e g1;
    public final in.swiggy.android.permission.e g2;
    public final in.swiggy.android.permission.e h2;
    public final in.swiggy.android.permission.gps.d i2;
    public final in.swiggy.android.discovery.fragment.l j2;
    public final a k2;
    public in.swiggy.android.blpathways.tutorial.g l2;
    public in.swiggy.android.discovery.services.a p0;
    public in.swiggy.android.commoninterfaces.a p1;
    public in.swiggy.android.commonsui.rv.c x1;
    public in.swiggy.android.searchresults.f y1;

    /* JADX INFO: renamed from: in.swiggy.android.food.fragment.FoodDiscoveryFragment$onViewCreated$12, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.fragment.FoodDiscoveryFragment$onViewCreated$12", f = "FoodDiscoveryFragment.kt", l = {458}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass12 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50819a;

        /* JADX INFO: renamed from: in.swiggy.android.food.fragment.FoodDiscoveryFragment$onViewCreated$12$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.fragment.FoodDiscoveryFragment$onViewCreated$12$1", f = "FoodDiscoveryFragment.kt", l = {460}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f50820a;
            public final /* synthetic */ FoodDiscoveryFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FoodDiscoveryFragment foodDiscoveryFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = foodDiscoveryFragment;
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
                int i2 = this.f50820a;
                int i3 = 1;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
                    FoodDiscoveryFragment foodDiscoveryFragment = this.b;
                    IFeatureFlags iFeatureFlags = foodDiscoveryFragment.c1;
                    if (iFeatureFlags == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    if (!in.swiggy.android.apputils.network.f.d(iFeatureFlags)) {
                        return Unit.f87273a;
                    }
                    q0 q0Var = in.swiggy.android.apputils.network.f.f30376d;
                    kotlinx.coroutines.reactive.c cVar = new kotlinx.coroutines.reactive.c(foodDiscoveryFragment, i3);
                    this.f50820a = 1;
                    if (q0Var.collect(cVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                p.e();
                return null;
            }
        }

        public AnonymousClass12(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return FoodDiscoveryFragment.this.new AnonymousClass12(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass12) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f50819a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                Lifecycle.State state = Lifecycle.State.RESUMED;
                FoodDiscoveryFragment foodDiscoveryFragment = FoodDiscoveryFragment.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(foodDiscoveryFragment, null);
                this.f50819a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(foodDiscoveryFragment, state, anonymousClass1, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.food.fragment.FoodDiscoveryFragment$onViewCreated$13, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements Function1<m, Unit> {
        public AnonymousClass13(FoodDiscoveryFragment foodDiscoveryFragment) {
            super(1, foodDiscoveryFragment, FoodDiscoveryFragment.class, "showAiSearchPmm", "showAiSearchPmm(Lin/swiggy/android/food/pmm/AiSearchPmmViewData;)V", 0);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0156  */
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            t tVar;
            m mVar = (m) obj;
            mVar.getClass();
            FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) this.receiver;
            if (foodDiscoveryFragment.c2 == null) {
                ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).K5();
                FoodPmmOrchestrator$PmmType foodPmmOrchestrator$PmmType = FoodPmmOrchestrator$PmmType.AI_SEARCH;
                if (in.swiggy.android.discovery.pmm.a.f42307a.a(foodPmmOrchestrator$PmmType) && (tVar = foodDiscoveryFragment.U1) != null) {
                    try {
                        Context contextRequireContext = foodDiscoveryFragment.requireContext();
                        contextRequireContext.getClass();
                        i iVar = new i(contextRequireContext);
                        iVar.setTag("ai_search_pmm_overlay");
                        iVar.c(mVar, new FoodDiscoveryFragment$showAiSearchPmm$overlay$1$1(1, foodDiscoveryFragment, FoodDiscoveryFragment.class, "handleAiSearchPmmAction", "handleAiSearchPmmAction(Lin/swiggy/android/food/pmm/AiSearchPmmAction;)V", 0));
                        foodDiscoveryFragment.c2 = iVar;
                        o oVar = (o) tVar;
                        oVar.x0(iVar);
                        if (iVar.getParent() != null) {
                            in.swiggy.android.food.pmm.l lVarL4 = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l4();
                            SharedPreferences sharedPreferences = lVarL4.f51054a;
                            if (!lVarL4.f51063k) {
                                if (in.swiggy.android.discovery.pmm.a.f(foodPmmOrchestrator$PmmType)) {
                                    long jLongValue = ((Number) lVarL4.f51057e.invoke()).longValue();
                                    int i2 = sharedPreferences.getInt("ai_search_pmm_shown_count", 0) + 1;
                                    sharedPreferences.edit().putInt("ai_search_pmm_shown_count", i2).putInt("ai_search_pmm_today_shown_count", lVarL4.c(jLongValue) + 1).putLong("ai_search_pmm_last_shown_timestamp", jLongValue).apply();
                                    lVarL4.f51063k = true;
                                    lVarL4.f51065m = i2;
                                    lVarL4.f51055c.invoke(Integer.valueOf(i2), (String) lVarL4.f51060h.getF87262a(), ((m) lVarL4.f51062j.getF87262a()).f51067c);
                                } else {
                                    iVar.e();
                                    oVar.r0(iVar);
                                    foodDiscoveryFragment.c2 = null;
                                    ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l4().getClass();
                                    in.swiggy.android.food.pmm.l.e();
                                }
                            }
                            FoodDiscoveryFragment$showAiSearchPmm$1 foodDiscoveryFragment$showAiSearchPmm$1 = new FoodDiscoveryFragment$showAiSearchPmm$1(0, foodDiscoveryFragment, FoodDiscoveryFragment.class, "findVisibleFoodSearchBar", "findVisibleFoodSearchBar()Landroid/view/View;", 0);
                            c cVar = new c(foodDiscoveryFragment, 2);
                            iVar.f51038e = foodDiscoveryFragment$showAiSearchPmm$1;
                            iVar.f51039f = cVar;
                            iVar.post(new in.swiggy.android.food.pmm.e(iVar, 2));
                            if (!iVar.f51036c && iVar.getParent() != null) {
                                iVar.f51040g = 0;
                                iVar.animate().cancel();
                                ValueAnimator valueAnimator = iVar.f51044k;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                }
                                iVar.removeCallbacks(iVar.r);
                                in.swiggy.android.food.databinding.t tVar2 = iVar.f51035a;
                                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) tVar2.f50789f;
                                FrameLayout frameLayout = (FrameLayout) tVar2.f50788e;
                                DlsTextView dlsTextView = tVar2.f50786c;
                                dLSLottieAnimationView.f();
                                ((DLSLottieAnimationView) tVar2.f50789f).setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                dlsTextView.animate().cancel();
                                frameLayout.animate().cancel();
                                dlsTextView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                frameLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                dlsTextView.setScaleX(0.9f);
                                dlsTextView.setScaleY(0.9f);
                                frameLayout.setScaleX(0.9f);
                                frameLayout.setScaleY(0.9f);
                                iVar.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                z.a(iVar, new com.google.android.material.snackbar.g(iVar, iVar));
                            }
                        } else {
                            iVar.e();
                            oVar.r0(iVar);
                            foodDiscoveryFragment.c2 = null;
                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l4().getClass();
                            in.swiggy.android.food.pmm.l.e();
                        }
                    } catch (Exception e2) {
                        w.l("FoodDiscoveryFragment", e2);
                        ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l4().getClass();
                        in.swiggy.android.food.pmm.l.e();
                    }
                } else {
                    ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l4().getClass();
                    in.swiggy.android.food.pmm.l.e();
                }
            } else {
                ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l4().getClass();
                in.swiggy.android.food.pmm.l.e();
            }
            return Unit.f87273a;
        }
    }

    public FoodDiscoveryFragment() {
        super(in.swiggy.android.food.e.fragment_food_discovery, kotlin.jvm.internal.q.a(in.swiggy.android.food.pageviewmodels.y.class));
        this.e1 = new ObservableBoolean(false);
        this.T1 = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(25));
        this.b2 = LazyKt.lazy(new c(this, 1));
        this.d2 = z1.a(this, kotlin.jvm.internal.q.a(in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.d.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.food.fragment.FoodDiscoveryFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.food.fragment.FoodDiscoveryFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.food.fragment.FoodDiscoveryFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.e2 = z1.a(this, kotlin.jvm.internal.q.a(in.swiggy.android.feature.menuv2.viewmodel.i.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.food.fragment.FoodDiscoveryFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.food.fragment.FoodDiscoveryFragment$special$$inlined$activityViewModels$default$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.food.fragment.FoodDiscoveryFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.f2 = new org.jose4j.jwa.e(this, 29);
        this.g2 = new in.swiggy.android.permission.e(this, a0.j("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"));
        this.h2 = new in.swiggy.android.permission.e(this, kotlin.collections.z.c("android.permission.POST_NOTIFICATIONS"));
        this.i2 = new in.swiggy.android.permission.gps.d(this, new a(this, 6));
        this.j2 = new in.swiggy.android.discovery.fragment.l(this, 2);
        this.k2 = new a(this, 8);
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void A() {
        ObservableBoolean observableBoolean = this.e1;
        observableBoolean.f(true);
        F1();
        ((in.swiggy.android.discovery.services.o) C1().b()).s0(this.k2);
        ContextualTriggerView contextualTriggerViewB1 = B1(false);
        if (contextualTriggerViewB1 != null) {
            contextualTriggerViewB1.setIsInForeground(observableBoolean.b);
        }
        MatchHourFloatyView matchHourFloatyViewD1 = D1();
        if (matchHourFloatyViewD1 != null) {
            matchHourFloatyViewD1.r();
        }
        in.swiggy.matchhours.viewmodel.b bVarT4 = ((in.swiggy.android.food.pageviewmodels.y) u1()).T4();
        MatchHourFloatyView matchHourFloatyViewD2 = D1();
        bVarT4.p(matchHourFloatyViewD2 != null && matchHourFloatyViewD2.getVisibility() == 0);
        ((in.swiggy.android.food.pageviewmodels.y) u1()).h6();
        if (((in.swiggy.android.food.pageviewmodels.y) u1()).o5().e() && ((in.swiggy.android.food.pageviewmodels.y) u1()).o5().f()) {
            E1(true, false);
        }
        if (((in.swiggy.android.food.pageviewmodels.y) u1()).Q5()) {
            View view = ((k) t1()).f10142e;
            view.getClass();
            view.post(new com.moengage.pushbase.activities.d(20, getViewLifecycleOwner().getLifecycle(), this, view));
        }
    }

    public final void A1() {
        in.swiggy.android.discovery.usecases.z1 z1VarQ5 = ((in.swiggy.android.food.pageviewmodels.y) u1()).q5();
        l lVar = this.C0;
        if (lVar == null) {
            Intrinsics.l("hasFoodOrder");
            throw null;
        }
        MatchHourFloatyView matchHourFloatyViewD1 = D1();
        Set setA4 = ((in.swiggy.android.food.pageviewmodels.y) u1()).A4();
        b bVar = new b(this, 0);
        z1VarQ5.getClass();
        in.swiggy.android.discovery.usecases.z1.a(lVar, matchHourFloatyViewD1, setA4, bVar);
    }

    public final ContextualTriggerView B1(boolean z) {
        ViewStub viewStub;
        androidx.compose.runtime.internal.b bVar = ((k) t1()).y;
        bVar.getClass();
        if (!bVar.m() && z && (viewStub = (ViewStub) bVar.f6552a) != null) {
            viewStub.inflate();
        }
        androidx.databinding.z zVar = (androidx.databinding.z) bVar.b;
        in.swiggy.android.food.databinding.c cVar = zVar instanceof in.swiggy.android.food.databinding.c ? (in.swiggy.android.food.databinding.c) zVar : null;
        if (cVar != null) {
            return cVar.w;
        }
        return null;
    }

    public final x4 C1() {
        x4 x4Var = this.c0;
        if (x4Var != null) {
            return x4Var;
        }
        Intrinsics.l("discoveryNavigatorService");
        throw null;
    }

    public final MatchHourFloatyView D1() {
        androidx.databinding.z zVar = (androidx.databinding.z) ((k) t1()).L.b;
        h hVar = zVar instanceof h ? (h) zVar : null;
        View view = hVar != null ? hVar.f10142e : null;
        if (view instanceof MatchHourFloatyView) {
            return (MatchHourFloatyView) view;
        }
        return null;
    }

    public final void E1(boolean z, boolean z2) {
        t tVar;
        j jVar;
        if ((z && !((in.swiggy.android.food.pageviewmodels.y) u1()).I5()) || (tVar = this.U1) == null || (jVar = ((o) tVar).b) == null) {
            return;
        }
        ConstraintLayout constraintLayout = jVar.f().X;
        constraintLayout.getClass();
        float dimensionPixelSize = constraintLayout.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_60dp);
        if (z2) {
            constraintLayout.animate().cancel();
            constraintLayout.setTranslationY(dimensionPixelSize);
        }
        if (z != jVar.w) {
            jVar.w = z;
            int childCount = constraintLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                constraintLayout.getChildAt(i2).setTranslationY(z ? dimensionPixelSize : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        }
        I1(z);
    }

    @Override // in.swiggy.android.feature.address.smartNudges.a
    public final void F0() {
        ((in.swiggy.android.food.pageviewmodels.y) u1()).p6();
    }

    public final void F1() {
        if (((in.swiggy.android.food.pageviewmodels.y) u1()).X5()) {
            return;
        }
        ((in.swiggy.android.discovery.services.o) C1().b()).z0();
        s sVarB = C1().b();
        Boolean boolB = ((in.swiggy.android.food.pageviewmodels.y) u1()).S4().B();
        ((in.swiggy.android.discovery.services.o) sVarB).A0(boolB != null ? boolB.booleanValue() : true);
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void G() {
        ((in.swiggy.android.food.pageviewmodels.y) u1()).s5().invoke();
    }

    @Override // in.swiggy.android.discovery.fragment.a
    public final void H(Bundle bundle) {
        String string;
        if (bundle == null || (string = bundle.getString("deeplink")) == null) {
            return;
        }
        ((in.swiggy.android.food.pageviewmodels.y) u1()).m6(string);
    }

    @Override // in.swiggy.android.perfkit.utils.a
    /* JADX INFO: renamed from: H0, reason: from getter */
    public final org.jose4j.jwa.e getC0() {
        return this.f2;
    }

    public final void H1(androidx.compose.runtime.internal.b bVar, RecyclerView recyclerView) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ViewStub viewStub = (ViewStub) bVar.f6552a;
        if (viewStub != null) {
            viewStub.setOnInflateListener(new in.swiggy.android.clusterwidget.e(5, ref$ObjectRef, this));
        }
        ((in.swiggy.android.food.utils.k) this.b2.getF87262a()).a(recyclerView, new in.swiggy.android.feature.home.b(14, ref$ObjectRef, bVar));
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void I(LocationHalfCardAction locationHalfCardAction) {
        locationHalfCardAction.getClass();
        ((in.swiggy.android.food.pageviewmodels.y) u1()).e4(locationHalfCardAction);
    }

    public final void I1(boolean z) {
        int dimensionPixelSize = this.a2;
        if (z && (dimensionPixelSize = dimensionPixelSize - getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_60dp)) < 0) {
            dimensionPixelSize = 0;
        }
        ((in.swiggy.android.food.pageviewmodels.y) u1()).u4().c().invoke(Integer.valueOf(dimensionPixelSize));
        ((in.swiggy.android.food.pageviewmodels.y) u1()).m4().a().invoke(Integer.valueOf(dimensionPixelSize));
    }

    @Override // in.swiggy.android.discovery.permissions.pushnotification.e
    public final String J() {
        return ((in.swiggy.android.food.pageviewmodels.y) u1()).f5();
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final void J0(boolean z) {
        ((in.swiggy.android.food.pageviewmodels.y) u1()).L6(z);
        if (z) {
            if (((in.swiggy.android.food.pageviewmodels.y) u1()).o5().e() && ((in.swiggy.android.food.pageviewmodels.y) u1()).o5().f()) {
                E1(true, false);
            }
        } else if (((in.swiggy.android.food.pageviewmodels.y) u1()).o5().e()) {
            E1(false, false);
        }
        if (z && ((in.swiggy.android.food.pageviewmodels.y) u1()).J4().c()) {
            ((in.swiggy.android.food.pageviewmodels.y) u1()).J4().l(true);
            ((in.swiggy.android.food.pageviewmodels.y) u1()).t5().c();
            ((in.swiggy.android.food.pageviewmodels.e) ((in.swiggy.android.food.pageviewmodels.y) u1()).g5()).invoke(0, 0);
            ((in.swiggy.android.food.pageviewmodels.y) u1()).J4().h().f(0);
            IFeatureFlags iFeatureFlags = this.c1;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            if (com.facebook.appevents.j.O(iFeatureFlags.getValue("wp_food_toolbar_overlay_background_fix_enabled"), com.facebook.appevents.j.O("true", true))) {
                ((in.swiggy.android.food.pageviewmodels.y) u1()).S4().b();
            } else {
                ((in.swiggy.android.food.pageviewmodels.y) u1()).S4().e().f(((in.swiggy.android.food.pageviewmodels.y) u1()).d5().a(in.swiggy.android.commonsui.ui.f.transparent));
            }
            in.swiggy.android.mndutils.theming.f.a(((in.swiggy.android.food.pageviewmodels.y) u1()).K4());
            ((in.swiggy.android.food.pageviewmodels.y) u1()).S4().h().f(((in.swiggy.android.food.pageviewmodels.y) u1()).d5().a(in.swiggy.android.commonsui.ui.f.transparent));
            ((in.swiggy.android.food.pageviewmodels.y) u1()).J4().l(false);
        }
        ((in.swiggy.android.food.pageviewmodels.y) u1()).S4().r(((k) t1()).f10142e, z);
    }

    @Override // in.swiggy.android.clusterwidget.masthead.e
    public final void K(String str) {
        str.getClass();
        ((in.swiggy.android.food.pageviewmodels.y) u1()).S4().a(str);
        if (((in.swiggy.android.food.pageviewmodels.y) u1()).r5()) {
            ((in.swiggy.android.food.pageviewmodels.y) u1()).R6(1200L);
        } else {
            ((in.swiggy.android.food.pageviewmodels.y) u1()).M6();
        }
    }

    @Override // in.swiggy.android.discovery.permissions.pushnotification.e
    public final void K0(String str, String str2, boolean z) {
        str2.getClass();
        ((in.swiggy.android.food.pageviewmodels.y) u1()).D5(str, str2, z);
    }

    @Override // in.swiggy.android.bottombar.interfaces.e
    public final void K1(boolean z) {
        ((in.swiggy.android.food.pageviewmodels.y) u1()).K1(z);
    }

    @Override // in.swiggy.android.feature.address.dormantNudges.f
    public final void T() {
        ((in.swiggy.android.food.pageviewmodels.y) u1()).f6();
    }

    @Override // in.swiggy.android.discovery.fragment.y
    public final void W() {
        ((in.swiggy.android.food.pageviewmodels.y) u1()).w5();
    }

    @Override // in.swiggy.android.swiggylynx.interfaces.a
    public final void X0() {
        in.swiggy.android.food.pageviewmodels.y.y6((in.swiggy.android.food.pageviewmodels.y) u1(), RequestMode.REQUEST_MODE_MANUAL_REFRESH.INSTANCE);
    }

    @Override // in.swiggy.android.apputils.interfaces.b
    public final String a1() {
        return ((in.swiggy.android.food.pageviewmodels.y) u1()).j();
    }

    @Override // in.swiggy.android.discovery.utils.locationdefaulting.a
    public final void d1() {
        ((in.swiggy.android.food.pageviewmodels.y) u1()).f4();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "FoodDiscoveryFragment";
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final BusinessLine m0() {
        return BusinessLine.Food;
    }

    @Override // in.swiggy.android.mndutils.interfaces.v
    public final void n0(String str) {
        ((in.swiggy.android.food.pageviewmodels.y) u1()).G6();
        ((in.swiggy.android.food.pageviewmodels.y) u1()).B5(str);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        i0 onBackPressedDispatcher;
        super.onCreate(bundle);
        in.swiggy.android.fragmentservices.impl.e eVar = this.g1;
        if (eVar == null) {
            Intrinsics.l("locationComponentService");
            throw null;
        }
        eVar.b(this.g2, this.i2, BusinessLine.Food);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.b(new androidx.activity.compose.internal.b(this, 9), this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) v1()).a();
        appTypeA.getClass();
        if (com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = appTypeA == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isChangingConfigurations()) {
            ((in.swiggy.android.food.pageviewmodels.y) u1()).Z3();
        }
        super.onDestroy();
        in.swiggy.android.utils.h hVarA = in.swiggy.android.utils.h.a();
        hVarA.f68028e.remove(this.j2);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        in.swiggy.android.food.pathways.e eVar = this.Z1;
        if (eVar != null) {
            eVar.d();
        }
        this.Z1 = null;
        ((in.swiggy.android.food.pageviewmodels.y) u1()).y4().f(null);
        in.swiggy.android.food.utils.k.b((in.swiggy.android.food.utils.k) this.b2.getF87262a());
        if (((in.swiggy.android.food.pageviewmodels.y) u1()).o5().e()) {
            E1(false, false);
        }
        t tVar = this.U1;
        if (tVar != null) {
            j jVar = ((o) tVar).b;
            in.swiggy.android.mvvm.home.services.d dVar = jVar.v;
            if (dVar != null) {
                jVar.f().X.removeOnLayoutChangeListener(dVar);
            }
            jVar.v = null;
        }
        in.swiggy.android.blpathways.tutorial.g gVar = this.l2;
        if (gVar != null) {
            t tVar2 = this.U1;
            if (tVar2 != null) {
                ((o) tVar2).r0(gVar);
            }
            this.l2 = null;
            in.swiggy.android.discovery.pmm.a.f42307a.c(FoodPmmOrchestrator$PmmType.PATHWAYS);
        }
        i iVar = this.c2;
        if (iVar != null) {
            iVar.e();
            t tVar3 = this.U1;
            if (tVar3 != null) {
                ((o) tVar3).r0(iVar);
            }
            this.c2 = null;
            ((in.swiggy.android.food.pageviewmodels.y) u1()).l4().d();
        }
        ((in.swiggy.android.food.pageviewmodels.y) u1()).C6();
        C1().a().f();
        super.onDestroyView();
        MatchHourFloatyView matchHourFloatyViewD1 = D1();
        if (matchHourFloatyViewD1 != null) {
            matchHourFloatyViewD1.o();
        }
        this.V1 = null;
        this.W1 = null;
        this.X1 = null;
        this.Y1 = null;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        s();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        A1();
        super.onResume();
        if (((in.swiggy.android.food.pageviewmodels.y) u1()).X5()) {
            s();
            return;
        }
        if (in.swiggy.android.vegmode.e.a()) {
            in.swiggy.android.vegmode.e.d(in.swiggy.android.vegmode.d.f68132a);
            ((in.swiggy.android.food.pageviewmodels.y) u1()).G5();
        }
        A();
        dagger.a aVar = this.C1;
        if (aVar == null) {
            Intrinsics.l("screenshotRecorder");
            throw null;
        }
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.food.pageviewmodels.y) u1()).R4()).T();
        boolean zT5 = ((in.swiggy.android.food.pageviewmodels.y) u1()).T5();
        boolean zBooleanValue = ((Boolean) this.T1.getF87262a()).booleanValue();
        if (zT && zT5 && !zBooleanValue) {
            Object obj = aVar.get();
            obj.getClass();
            ((in.swiggy.android.screenshotcapture.internal.recording.d) obj).e(getActivity(), ((in.swiggy.android.food.pageviewmodels.y) u1()).j());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DynamicBottomBar dynamicBottomBarE;
        LiveData liveDataD1;
        MutableLiveData mutableLiveData;
        in.swiggy.android.discovery.viewmodels.i iVarU3;
        in.swiggy.android.commonsui.rv.c cVarD;
        View viewD;
        androidx.compose.runtime.internal.b bVar;
        ViewStub viewStub;
        in.swiggy.android.commonsui.rv.c cVarD2;
        View viewD2;
        androidx.compose.runtime.internal.b bVar2;
        ViewStub viewStub2;
        in.swiggy.android.commonsui.rv.c cVarD3;
        view.getClass();
        in.swiggy.android.commonsui.rv.c cVar = this.x1;
        if (cVar == null) {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
        dagger.a aVar = this.A1;
        if (aVar == null) {
            Intrinsics.l("swiggyPreFetchViewProvidersV2");
            throw null;
        }
        cVar.e((HashMap) ((in.swiggy.android.mvvm.o) ((in.swiggy.android.mvvm.g) aVar.get())).F.getF87262a());
        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) v1()).a())) {
            LayoutInflater.Factory activity = getActivity();
            in.swiggy.android.commonsui.interfaces.a aVar2 = activity instanceof in.swiggy.android.commonsui.interfaces.a ? (in.swiggy.android.commonsui.interfaces.a) activity : null;
            if (aVar2 != null && (cVarD3 = aVar2.D()) != null) {
                View view2 = ((k) t1()).f10142e;
                view2.getClass();
                cVarD3.f((ViewGroup) view2, BusinessLine.Food);
            }
            LayoutInflater.Factory activity2 = getActivity();
            in.swiggy.android.commonsui.interfaces.a aVar3 = activity2 instanceof in.swiggy.android.commonsui.interfaces.a ? (in.swiggy.android.commonsui.interfaces.a) activity2 : null;
            if (aVar3 != null && (cVarD2 = aVar3.D()) != null && (viewD2 = cVarD2.d(in.swiggy.android.food.e.food_container_layout_v2)) != null && (bVar2 = ((k) t1()).G) != null && (viewStub2 = (ViewStub) bVar2.f6552a) != null) {
                Context context = viewStub2.getContext();
                context.getClass();
                in.swiggy.android.listingkit.rv.a aVar4 = new in.swiggy.android.listingkit.rv.a(context);
                aVar4.b(viewD2);
                viewStub2.setLayoutInflater(aVar4);
            }
            LayoutInflater.Factory activity3 = getActivity();
            in.swiggy.android.commonsui.interfaces.a aVar5 = activity3 instanceof in.swiggy.android.commonsui.interfaces.a ? (in.swiggy.android.commonsui.interfaces.a) activity3 : null;
            if (aVar5 != null && (cVarD = aVar5.D()) != null && (viewD = cVarD.d(in.swiggy.android.food.e.food_container_layout_v3)) != null && (bVar = ((k) t1()).H) != null && (viewStub = (ViewStub) bVar.f6552a) != null) {
                Context context2 = viewStub.getContext();
                context2.getClass();
                in.swiggy.android.listingkit.rv.a aVar6 = new in.swiggy.android.listingkit.rv.a(context2);
                aVar6.b(viewD);
                viewStub.setLayoutInflater(aVar6);
            }
        }
        LayoutInflater.Factory activity4 = getActivity();
        in.swiggy.android.discovery.interfaces.h hVar = activity4 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity4 : null;
        if (hVar != null && (iVarU3 = ((in.swiggy.android.mvvm.home.viewmodel.w) ((HomeActivity) hVar).D0()).T4().U3()) != null) {
            ((in.swiggy.android.food.pageviewmodels.y) u1()).W3(iVarU3);
        }
        final int i2 = 2;
        ((k) t1()).y.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.food.fragment.g
            public final /* synthetic */ FoodDiscoveryFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view3) {
                DlsIcon iconIvBinding;
                String str;
                in.swiggy.android.perfkit.recyclerview.b bVar3;
                View view4;
                String str2;
                in.swiggy.android.perfkit.recyclerview.b bVar4;
                View view5;
                ViewStub viewStub4;
                int i3 = i2;
                int i4 = 4;
                final int i5 = 0;
                final FoodDiscoveryFragment foodDiscoveryFragment = this.b;
                switch (i3) {
                    case 0:
                        int i6 = FoodDiscoveryFragment.m2;
                        if (foodDiscoveryFragment.getView() == null) {
                            return;
                        }
                        androidx.databinding.z zVar = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).H.b;
                        zVar.getClass();
                        in.swiggy.android.food.databinding.b bVar5 = (in.swiggy.android.food.databinding.b) zVar;
                        in.swiggy.android.food.databinding.l lVar = bVar5.y;
                        bVar5.N(225, foodDiscoveryFragment.u1());
                        bVar5.J(foodDiscoveryFragment.getViewLifecycleOwner());
                        bVar5.j();
                        ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l6(false);
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView = lVar.z;
                        foodDiscoveryFragment.V1 = swiggyCommonRecyclerView;
                        ContextualTriggerView contextualTriggerViewB1 = foodDiscoveryFragment.B1(false);
                        if (contextualTriggerViewB1 != null) {
                            swiggyCommonRecyclerView.getClass();
                            contextualTriggerViewB1.setupWithRecyclerView(swiggyCommonRecyclerView);
                        }
                        in.swiggy.android.commons.utils.a aVarV1 = foodDiscoveryFragment.v1();
                        LinearLayout linearLayout = bVar5.w;
                        final int i7 = 2;
                        if (linearLayout.getVisibility() != 0) {
                            if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                                FragmentActivity activity5 = foodDiscoveryFragment.getActivity();
                                in.swiggy.android.discovery.interfaces.h hVar2 = activity5 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity5 : null;
                                if (hVar2 != null) {
                                    ((HomeActivity) hVar2).G1(new int[2], InitialSplashPage.Food);
                                }
                            }
                        } else if (!linearLayout.isLaidOut() || linearLayout.isLayoutRequested()) {
                            linearLayout.addOnLayoutChangeListener(new androidx.viewpager2.adapter.a(i7, foodDiscoveryFragment, bVar5, aVarV1));
                        } else {
                            int[] iArr = new int[2];
                            if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                                AddressSelectorItem addressSelectorItem = bVar5.z.w;
                                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVarV1).a())) {
                                    addressSelectorItem.getSla().setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    iconIvBinding = addressSelectorItem.getAddressIcon();
                                } else {
                                    iconIvBinding = addressSelectorItem.getIconIvBinding();
                                }
                                iconIvBinding.setVisibility(4);
                                iconIvBinding.getLocationOnScreen(iArr);
                                FragmentActivity activity6 = foodDiscoveryFragment.getActivity();
                                in.swiggy.android.discovery.interfaces.h hVar3 = activity6 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity6 : null;
                                if (hVar3 != null) {
                                    ((HomeActivity) hVar3).G1(iArr, InitialSplashPage.Food);
                                }
                            }
                        }
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) foodDiscoveryFragment.v1()).a())) {
                            final ComposeView composeView = bVar5.C;
                            composeView.getClass();
                            q0 q0VarA = kotlinx.coroutines.flow.i.a(BusinessLine.Food);
                            q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
                            ObservableField observableField = new ObservableField();
                            composeView.setViewCompositionStrategy(n2.f8101a);
                            e0 e0Var = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4().f48923g;
                            FoodDiscoveryFragment$initComposeHeaderView$1 foodDiscoveryFragment$initComposeHeaderView$1 = new FoodDiscoveryFragment$initComposeHeaderView$1(0, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4(), in.swiggy.android.feature.header.e.class, "onAnimationComplete", "onAnimationComplete()V", 0);
                            FoodDiscoveryFragment$initComposeHeaderView$2 foodDiscoveryFragment$initComposeHeaderView$2 = new FoodDiscoveryFragment$initComposeHeaderView$2(1, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4(), in.swiggy.android.feature.header.e.class, "onStoryCollapsed", "onStoryCollapsed(Lin/swiggy/android/commonapp_kit/feature/header/CollapseReason;)V", 0);
                            FoodDiscoveryFragment$initComposeHeaderView$3 foodDiscoveryFragment$initComposeHeaderView$3 = new FoodDiscoveryFragment$initComposeHeaderView$3(0, foodDiscoveryFragment.u1(), in.swiggy.android.food.pageviewmodels.y.class, "onSurgeIntroComplete", "onSurgeIntroComplete()V", 0);
                            in.swiggy.android.header_widget.analytics.b bVar6 = new in.swiggy.android.header_widget.analytics.b(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).Q4(), q0VarA, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).Y4());
                            int iP = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).f50966e.p();
                            q0 q0Var = in.swiggy.android.header_widget.tooltip_manager.b.f51822a;
                            IFeatureFlags iFeatureFlags = foodDiscoveryFragment.c1;
                            if (iFeatureFlags == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("wp_global_pmm_defer_compose_enabled"), com.facebook.appevents.j.O("true", false));
                            c cVar2 = new c(foodDiscoveryFragment, i5);
                            Function0 function0 = new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar;
                                    CTA ctaA3;
                                    int i8 = i5;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i8) {
                                        case 0:
                                            int i9 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i10 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i11 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            final int i8 = 1;
                            in.swiggy.android.header_widget.f.f(composeView, e0Var, cVar2, q0VarA, q0VarA2, observableField, function0, new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar;
                                    CTA ctaA3;
                                    int i9 = i8;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i9) {
                                        case 0:
                                            int i10 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i11 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i12 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            }, new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar;
                                    CTA ctaA3;
                                    int i9 = i7;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i9) {
                                        case 0:
                                            int i10 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i11 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i12 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            }, foodDiscoveryFragment$initComposeHeaderView$1, null, foodDiscoveryFragment$initComposeHeaderView$2, null, new in.swiggy.android.dls.span.d(13, foodDiscoveryFragment, composeView), foodDiscoveryFragment$initComposeHeaderView$3, null, null, null, null, bVar6, iP, zO, false, 8636928);
                        }
                        in.swiggy.android.perfkit.recyclerview.f fVarB = in.swiggy.android.perfkit.recyclerview.f.o.b();
                        if (fVarB.f62036k && (str = fVarB.f62033h) != null && (bVar3 = fVarB.f62035j) != null && (view4 = foodDiscoveryFragment.getView()) != null) {
                            fVarB.a(view4, str, bVar3.a());
                        }
                        androidx.compose.runtime.internal.b bVar7 = lVar.x;
                        bVar7.getClass();
                        swiggyCommonRecyclerView.getClass();
                        foodDiscoveryFragment.H1(bVar7, swiggyCommonRecyclerView);
                        return;
                    case 1:
                        int i9 = FoodDiscoveryFragment.m2;
                        MatchHourFloatyView matchHourFloatyViewD1 = foodDiscoveryFragment.D1();
                        if (matchHourFloatyViewD1 != null) {
                            matchHourFloatyViewD1.setInteractionListener(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).T4());
                        }
                        view3.getClass();
                        if (view3.getVisibility() == 0) {
                            in.swiggy.android.food.pageviewmodels.y yVar = (in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1();
                            int i10 = in.swiggy.android.food.pageviewmodels.y.B6;
                            in.swiggy.matchhours_kit.state.f fVarE = yVar.T4().e();
                            if (fVarE != null) {
                                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new w1(fVarE)));
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        int i11 = FoodDiscoveryFragment.m2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).y.b;
                        in.swiggy.android.food.databinding.c cVar3 = zVar2 instanceof in.swiggy.android.food.databinding.c ? (in.swiggy.android.food.databinding.c) zVar2 : null;
                        if (cVar3 != null) {
                            ContextualTriggerView contextualTriggerView = cVar3.w;
                            cVar3.Z((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1());
                            cVar3.J(foodDiscoveryFragment.getViewLifecycleOwner());
                            cVar3.j();
                            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = foodDiscoveryFragment.V1;
                            if (swiggyCommonRecyclerView2 != null) {
                                contextualTriggerView.getClass();
                                contextualTriggerView.setupWithRecyclerView(swiggyCommonRecyclerView2);
                            }
                            contextualTriggerView.setIsInForeground(foodDiscoveryFragment.e1.b);
                            return;
                        }
                        return;
                    default:
                        int i12 = FoodDiscoveryFragment.m2;
                        if (foodDiscoveryFragment.getView() == null) {
                            return;
                        }
                        androidx.databinding.z zVar3 = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).G.b;
                        zVar3.getClass();
                        in.swiggy.android.food.databinding.a aVar7 = (in.swiggy.android.food.databinding.a) zVar3;
                        androidx.compose.runtime.internal.b bVar8 = aVar7.A;
                        in.swiggy.android.food.databinding.l lVar2 = aVar7.y;
                        bVar8.o(new in.swiggy.android.clusterwidget.e(i4, aVar7, foodDiscoveryFragment));
                        aVar7.N(225, foodDiscoveryFragment.u1());
                        aVar7.J(foodDiscoveryFragment.getViewLifecycleOwner());
                        aVar7.j();
                        if (Intrinsics.e(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).U5.b, Boolean.TRUE)) {
                            if (((View) bVar8.f6553c) != null) {
                                bVar8 = null;
                            }
                            if (bVar8 != null && (viewStub4 = (ViewStub) bVar8.f6552a) != null) {
                                viewStub4.inflate();
                            }
                        }
                        ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l6(false);
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = lVar2.z;
                        foodDiscoveryFragment.V1 = swiggyCommonRecyclerView3;
                        ContextualTriggerView contextualTriggerViewB2 = foodDiscoveryFragment.B1(false);
                        if (contextualTriggerViewB2 != null) {
                            swiggyCommonRecyclerView3.getClass();
                            contextualTriggerViewB2.setupWithRecyclerView(swiggyCommonRecyclerView3);
                        }
                        if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                            InitialSplashPage initialSplashPage = InitialSplashPage.Food;
                            initialSplashPage.getClass();
                            FragmentActivity activity7 = foodDiscoveryFragment.getActivity();
                            in.swiggy.android.discovery.interfaces.h hVar4 = activity7 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity7 : null;
                            if (hVar4 != null) {
                                ((HomeActivity) hVar4).I1(false, initialSplashPage);
                            }
                        }
                        in.swiggy.android.perfkit.recyclerview.f fVarB2 = in.swiggy.android.perfkit.recyclerview.f.o.b();
                        if (fVarB2.f62036k && (str2 = fVarB2.f62033h) != null && (bVar4 = fVarB2.f62035j) != null && (view5 = foodDiscoveryFragment.getView()) != null) {
                            fVarB2.a(view5, str2, bVar4.a());
                        }
                        androidx.compose.runtime.internal.b bVar9 = lVar2.x;
                        bVar9.getClass();
                        swiggyCommonRecyclerView3.getClass();
                        foodDiscoveryFragment.H1(bVar9, swiggyCommonRecyclerView3);
                        return;
                }
            }
        });
        final int i3 = 3;
        ((k) t1()).G.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.food.fragment.g
            public final /* synthetic */ FoodDiscoveryFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view3) {
                DlsIcon iconIvBinding;
                String str;
                in.swiggy.android.perfkit.recyclerview.b bVar3;
                View view4;
                String str2;
                in.swiggy.android.perfkit.recyclerview.b bVar4;
                View view5;
                ViewStub viewStub4;
                int i4 = i3;
                int i5 = 4;
                final int i6 = 0;
                final FoodDiscoveryFragment foodDiscoveryFragment = this.b;
                switch (i4) {
                    case 0:
                        int i7 = FoodDiscoveryFragment.m2;
                        if (foodDiscoveryFragment.getView() == null) {
                            return;
                        }
                        androidx.databinding.z zVar = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).H.b;
                        zVar.getClass();
                        in.swiggy.android.food.databinding.b bVar5 = (in.swiggy.android.food.databinding.b) zVar;
                        in.swiggy.android.food.databinding.l lVar = bVar5.y;
                        bVar5.N(225, foodDiscoveryFragment.u1());
                        bVar5.J(foodDiscoveryFragment.getViewLifecycleOwner());
                        bVar5.j();
                        ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l6(false);
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView = lVar.z;
                        foodDiscoveryFragment.V1 = swiggyCommonRecyclerView;
                        ContextualTriggerView contextualTriggerViewB1 = foodDiscoveryFragment.B1(false);
                        if (contextualTriggerViewB1 != null) {
                            swiggyCommonRecyclerView.getClass();
                            contextualTriggerViewB1.setupWithRecyclerView(swiggyCommonRecyclerView);
                        }
                        in.swiggy.android.commons.utils.a aVarV1 = foodDiscoveryFragment.v1();
                        LinearLayout linearLayout = bVar5.w;
                        final int i8 = 2;
                        if (linearLayout.getVisibility() != 0) {
                            if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                                FragmentActivity activity5 = foodDiscoveryFragment.getActivity();
                                in.swiggy.android.discovery.interfaces.h hVar2 = activity5 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity5 : null;
                                if (hVar2 != null) {
                                    ((HomeActivity) hVar2).G1(new int[2], InitialSplashPage.Food);
                                }
                            }
                        } else if (!linearLayout.isLaidOut() || linearLayout.isLayoutRequested()) {
                            linearLayout.addOnLayoutChangeListener(new androidx.viewpager2.adapter.a(i8, foodDiscoveryFragment, bVar5, aVarV1));
                        } else {
                            int[] iArr = new int[2];
                            if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                                AddressSelectorItem addressSelectorItem = bVar5.z.w;
                                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVarV1).a())) {
                                    addressSelectorItem.getSla().setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    iconIvBinding = addressSelectorItem.getAddressIcon();
                                } else {
                                    iconIvBinding = addressSelectorItem.getIconIvBinding();
                                }
                                iconIvBinding.setVisibility(4);
                                iconIvBinding.getLocationOnScreen(iArr);
                                FragmentActivity activity6 = foodDiscoveryFragment.getActivity();
                                in.swiggy.android.discovery.interfaces.h hVar3 = activity6 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity6 : null;
                                if (hVar3 != null) {
                                    ((HomeActivity) hVar3).G1(iArr, InitialSplashPage.Food);
                                }
                            }
                        }
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) foodDiscoveryFragment.v1()).a())) {
                            final ComposeView composeView = bVar5.C;
                            composeView.getClass();
                            q0 q0VarA = kotlinx.coroutines.flow.i.a(BusinessLine.Food);
                            q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
                            ObservableField observableField = new ObservableField();
                            composeView.setViewCompositionStrategy(n2.f8101a);
                            e0 e0Var = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4().f48923g;
                            FoodDiscoveryFragment$initComposeHeaderView$1 foodDiscoveryFragment$initComposeHeaderView$1 = new FoodDiscoveryFragment$initComposeHeaderView$1(0, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4(), in.swiggy.android.feature.header.e.class, "onAnimationComplete", "onAnimationComplete()V", 0);
                            FoodDiscoveryFragment$initComposeHeaderView$2 foodDiscoveryFragment$initComposeHeaderView$2 = new FoodDiscoveryFragment$initComposeHeaderView$2(1, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4(), in.swiggy.android.feature.header.e.class, "onStoryCollapsed", "onStoryCollapsed(Lin/swiggy/android/commonapp_kit/feature/header/CollapseReason;)V", 0);
                            FoodDiscoveryFragment$initComposeHeaderView$3 foodDiscoveryFragment$initComposeHeaderView$3 = new FoodDiscoveryFragment$initComposeHeaderView$3(0, foodDiscoveryFragment.u1(), in.swiggy.android.food.pageviewmodels.y.class, "onSurgeIntroComplete", "onSurgeIntroComplete()V", 0);
                            in.swiggy.android.header_widget.analytics.b bVar6 = new in.swiggy.android.header_widget.analytics.b(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).Q4(), q0VarA, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).Y4());
                            int iP = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).f50966e.p();
                            q0 q0Var = in.swiggy.android.header_widget.tooltip_manager.b.f51822a;
                            IFeatureFlags iFeatureFlags = foodDiscoveryFragment.c1;
                            if (iFeatureFlags == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("wp_global_pmm_defer_compose_enabled"), com.facebook.appevents.j.O("true", false));
                            c cVar2 = new c(foodDiscoveryFragment, i6);
                            Function0 function0 = new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar;
                                    CTA ctaA3;
                                    int i9 = i6;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i9) {
                                        case 0:
                                            int i10 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i11 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i12 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            final int i9 = 1;
                            in.swiggy.android.header_widget.f.f(composeView, e0Var, cVar2, q0VarA, q0VarA2, observableField, function0, new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar;
                                    CTA ctaA3;
                                    int i10 = i9;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i10) {
                                        case 0:
                                            int i11 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i12 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i13 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            }, new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar;
                                    CTA ctaA3;
                                    int i10 = i8;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i10) {
                                        case 0:
                                            int i11 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i12 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i13 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            }, foodDiscoveryFragment$initComposeHeaderView$1, null, foodDiscoveryFragment$initComposeHeaderView$2, null, new in.swiggy.android.dls.span.d(13, foodDiscoveryFragment, composeView), foodDiscoveryFragment$initComposeHeaderView$3, null, null, null, null, bVar6, iP, zO, false, 8636928);
                        }
                        in.swiggy.android.perfkit.recyclerview.f fVarB = in.swiggy.android.perfkit.recyclerview.f.o.b();
                        if (fVarB.f62036k && (str = fVarB.f62033h) != null && (bVar3 = fVarB.f62035j) != null && (view4 = foodDiscoveryFragment.getView()) != null) {
                            fVarB.a(view4, str, bVar3.a());
                        }
                        androidx.compose.runtime.internal.b bVar7 = lVar.x;
                        bVar7.getClass();
                        swiggyCommonRecyclerView.getClass();
                        foodDiscoveryFragment.H1(bVar7, swiggyCommonRecyclerView);
                        return;
                    case 1:
                        int i10 = FoodDiscoveryFragment.m2;
                        MatchHourFloatyView matchHourFloatyViewD1 = foodDiscoveryFragment.D1();
                        if (matchHourFloatyViewD1 != null) {
                            matchHourFloatyViewD1.setInteractionListener(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).T4());
                        }
                        view3.getClass();
                        if (view3.getVisibility() == 0) {
                            in.swiggy.android.food.pageviewmodels.y yVar = (in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1();
                            int i11 = in.swiggy.android.food.pageviewmodels.y.B6;
                            in.swiggy.matchhours_kit.state.f fVarE = yVar.T4().e();
                            if (fVarE != null) {
                                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new w1(fVarE)));
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        int i12 = FoodDiscoveryFragment.m2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).y.b;
                        in.swiggy.android.food.databinding.c cVar3 = zVar2 instanceof in.swiggy.android.food.databinding.c ? (in.swiggy.android.food.databinding.c) zVar2 : null;
                        if (cVar3 != null) {
                            ContextualTriggerView contextualTriggerView = cVar3.w;
                            cVar3.Z((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1());
                            cVar3.J(foodDiscoveryFragment.getViewLifecycleOwner());
                            cVar3.j();
                            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = foodDiscoveryFragment.V1;
                            if (swiggyCommonRecyclerView2 != null) {
                                contextualTriggerView.getClass();
                                contextualTriggerView.setupWithRecyclerView(swiggyCommonRecyclerView2);
                            }
                            contextualTriggerView.setIsInForeground(foodDiscoveryFragment.e1.b);
                            return;
                        }
                        return;
                    default:
                        int i13 = FoodDiscoveryFragment.m2;
                        if (foodDiscoveryFragment.getView() == null) {
                            return;
                        }
                        androidx.databinding.z zVar3 = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).G.b;
                        zVar3.getClass();
                        in.swiggy.android.food.databinding.a aVar7 = (in.swiggy.android.food.databinding.a) zVar3;
                        androidx.compose.runtime.internal.b bVar8 = aVar7.A;
                        in.swiggy.android.food.databinding.l lVar2 = aVar7.y;
                        bVar8.o(new in.swiggy.android.clusterwidget.e(i5, aVar7, foodDiscoveryFragment));
                        aVar7.N(225, foodDiscoveryFragment.u1());
                        aVar7.J(foodDiscoveryFragment.getViewLifecycleOwner());
                        aVar7.j();
                        if (Intrinsics.e(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).U5.b, Boolean.TRUE)) {
                            if (((View) bVar8.f6553c) != null) {
                                bVar8 = null;
                            }
                            if (bVar8 != null && (viewStub4 = (ViewStub) bVar8.f6552a) != null) {
                                viewStub4.inflate();
                            }
                        }
                        ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l6(false);
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = lVar2.z;
                        foodDiscoveryFragment.V1 = swiggyCommonRecyclerView3;
                        ContextualTriggerView contextualTriggerViewB2 = foodDiscoveryFragment.B1(false);
                        if (contextualTriggerViewB2 != null) {
                            swiggyCommonRecyclerView3.getClass();
                            contextualTriggerViewB2.setupWithRecyclerView(swiggyCommonRecyclerView3);
                        }
                        if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                            InitialSplashPage initialSplashPage = InitialSplashPage.Food;
                            initialSplashPage.getClass();
                            FragmentActivity activity7 = foodDiscoveryFragment.getActivity();
                            in.swiggy.android.discovery.interfaces.h hVar4 = activity7 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity7 : null;
                            if (hVar4 != null) {
                                ((HomeActivity) hVar4).I1(false, initialSplashPage);
                            }
                        }
                        in.swiggy.android.perfkit.recyclerview.f fVarB2 = in.swiggy.android.perfkit.recyclerview.f.o.b();
                        if (fVarB2.f62036k && (str2 = fVarB2.f62033h) != null && (bVar4 = fVarB2.f62035j) != null && (view5 = foodDiscoveryFragment.getView()) != null) {
                            fVarB2.a(view5, str2, bVar4.a());
                        }
                        androidx.compose.runtime.internal.b bVar9 = lVar2.x;
                        bVar9.getClass();
                        swiggyCommonRecyclerView3.getClass();
                        foodDiscoveryFragment.H1(bVar9, swiggyCommonRecyclerView3);
                        return;
                }
            }
        });
        final int i4 = 0;
        ((k) t1()).H.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.food.fragment.g
            public final /* synthetic */ FoodDiscoveryFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view3) {
                DlsIcon iconIvBinding;
                String str;
                in.swiggy.android.perfkit.recyclerview.b bVar3;
                View view4;
                String str2;
                in.swiggy.android.perfkit.recyclerview.b bVar4;
                View view5;
                ViewStub viewStub4;
                int i5 = i4;
                int i6 = 4;
                final int i7 = 0;
                final FoodDiscoveryFragment foodDiscoveryFragment = this.b;
                switch (i5) {
                    case 0:
                        int i8 = FoodDiscoveryFragment.m2;
                        if (foodDiscoveryFragment.getView() == null) {
                            return;
                        }
                        androidx.databinding.z zVar = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).H.b;
                        zVar.getClass();
                        in.swiggy.android.food.databinding.b bVar5 = (in.swiggy.android.food.databinding.b) zVar;
                        in.swiggy.android.food.databinding.l lVar = bVar5.y;
                        bVar5.N(225, foodDiscoveryFragment.u1());
                        bVar5.J(foodDiscoveryFragment.getViewLifecycleOwner());
                        bVar5.j();
                        ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l6(false);
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView = lVar.z;
                        foodDiscoveryFragment.V1 = swiggyCommonRecyclerView;
                        ContextualTriggerView contextualTriggerViewB1 = foodDiscoveryFragment.B1(false);
                        if (contextualTriggerViewB1 != null) {
                            swiggyCommonRecyclerView.getClass();
                            contextualTriggerViewB1.setupWithRecyclerView(swiggyCommonRecyclerView);
                        }
                        in.swiggy.android.commons.utils.a aVarV1 = foodDiscoveryFragment.v1();
                        LinearLayout linearLayout = bVar5.w;
                        final int i9 = 2;
                        if (linearLayout.getVisibility() != 0) {
                            if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                                FragmentActivity activity5 = foodDiscoveryFragment.getActivity();
                                in.swiggy.android.discovery.interfaces.h hVar2 = activity5 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity5 : null;
                                if (hVar2 != null) {
                                    ((HomeActivity) hVar2).G1(new int[2], InitialSplashPage.Food);
                                }
                            }
                        } else if (!linearLayout.isLaidOut() || linearLayout.isLayoutRequested()) {
                            linearLayout.addOnLayoutChangeListener(new androidx.viewpager2.adapter.a(i9, foodDiscoveryFragment, bVar5, aVarV1));
                        } else {
                            int[] iArr = new int[2];
                            if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                                AddressSelectorItem addressSelectorItem = bVar5.z.w;
                                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVarV1).a())) {
                                    addressSelectorItem.getSla().setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    iconIvBinding = addressSelectorItem.getAddressIcon();
                                } else {
                                    iconIvBinding = addressSelectorItem.getIconIvBinding();
                                }
                                iconIvBinding.setVisibility(4);
                                iconIvBinding.getLocationOnScreen(iArr);
                                FragmentActivity activity6 = foodDiscoveryFragment.getActivity();
                                in.swiggy.android.discovery.interfaces.h hVar3 = activity6 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity6 : null;
                                if (hVar3 != null) {
                                    ((HomeActivity) hVar3).G1(iArr, InitialSplashPage.Food);
                                }
                            }
                        }
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) foodDiscoveryFragment.v1()).a())) {
                            final ComposeView composeView = bVar5.C;
                            composeView.getClass();
                            q0 q0VarA = kotlinx.coroutines.flow.i.a(BusinessLine.Food);
                            q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
                            ObservableField observableField = new ObservableField();
                            composeView.setViewCompositionStrategy(n2.f8101a);
                            e0 e0Var = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4().f48923g;
                            FoodDiscoveryFragment$initComposeHeaderView$1 foodDiscoveryFragment$initComposeHeaderView$1 = new FoodDiscoveryFragment$initComposeHeaderView$1(0, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4(), in.swiggy.android.feature.header.e.class, "onAnimationComplete", "onAnimationComplete()V", 0);
                            FoodDiscoveryFragment$initComposeHeaderView$2 foodDiscoveryFragment$initComposeHeaderView$2 = new FoodDiscoveryFragment$initComposeHeaderView$2(1, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4(), in.swiggy.android.feature.header.e.class, "onStoryCollapsed", "onStoryCollapsed(Lin/swiggy/android/commonapp_kit/feature/header/CollapseReason;)V", 0);
                            FoodDiscoveryFragment$initComposeHeaderView$3 foodDiscoveryFragment$initComposeHeaderView$3 = new FoodDiscoveryFragment$initComposeHeaderView$3(0, foodDiscoveryFragment.u1(), in.swiggy.android.food.pageviewmodels.y.class, "onSurgeIntroComplete", "onSurgeIntroComplete()V", 0);
                            in.swiggy.android.header_widget.analytics.b bVar6 = new in.swiggy.android.header_widget.analytics.b(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).Q4(), q0VarA, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).Y4());
                            int iP = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).f50966e.p();
                            q0 q0Var = in.swiggy.android.header_widget.tooltip_manager.b.f51822a;
                            IFeatureFlags iFeatureFlags = foodDiscoveryFragment.c1;
                            if (iFeatureFlags == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("wp_global_pmm_defer_compose_enabled"), com.facebook.appevents.j.O("true", false));
                            c cVar2 = new c(foodDiscoveryFragment, i7);
                            Function0 function0 = new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar;
                                    CTA ctaA3;
                                    int i10 = i7;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i10) {
                                        case 0:
                                            int i11 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i12 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i13 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            final int i10 = 1;
                            in.swiggy.android.header_widget.f.f(composeView, e0Var, cVar2, q0VarA, q0VarA2, observableField, function0, new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar;
                                    CTA ctaA3;
                                    int i11 = i10;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i11) {
                                        case 0:
                                            int i12 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i13 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i14 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            }, new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar;
                                    CTA ctaA3;
                                    int i11 = i9;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i11) {
                                        case 0:
                                            int i12 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i13 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i14 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            }, foodDiscoveryFragment$initComposeHeaderView$1, null, foodDiscoveryFragment$initComposeHeaderView$2, null, new in.swiggy.android.dls.span.d(13, foodDiscoveryFragment, composeView), foodDiscoveryFragment$initComposeHeaderView$3, null, null, null, null, bVar6, iP, zO, false, 8636928);
                        }
                        in.swiggy.android.perfkit.recyclerview.f fVarB = in.swiggy.android.perfkit.recyclerview.f.o.b();
                        if (fVarB.f62036k && (str = fVarB.f62033h) != null && (bVar3 = fVarB.f62035j) != null && (view4 = foodDiscoveryFragment.getView()) != null) {
                            fVarB.a(view4, str, bVar3.a());
                        }
                        androidx.compose.runtime.internal.b bVar7 = lVar.x;
                        bVar7.getClass();
                        swiggyCommonRecyclerView.getClass();
                        foodDiscoveryFragment.H1(bVar7, swiggyCommonRecyclerView);
                        return;
                    case 1:
                        int i11 = FoodDiscoveryFragment.m2;
                        MatchHourFloatyView matchHourFloatyViewD1 = foodDiscoveryFragment.D1();
                        if (matchHourFloatyViewD1 != null) {
                            matchHourFloatyViewD1.setInteractionListener(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).T4());
                        }
                        view3.getClass();
                        if (view3.getVisibility() == 0) {
                            in.swiggy.android.food.pageviewmodels.y yVar = (in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1();
                            int i12 = in.swiggy.android.food.pageviewmodels.y.B6;
                            in.swiggy.matchhours_kit.state.f fVarE = yVar.T4().e();
                            if (fVarE != null) {
                                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new w1(fVarE)));
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        int i13 = FoodDiscoveryFragment.m2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).y.b;
                        in.swiggy.android.food.databinding.c cVar3 = zVar2 instanceof in.swiggy.android.food.databinding.c ? (in.swiggy.android.food.databinding.c) zVar2 : null;
                        if (cVar3 != null) {
                            ContextualTriggerView contextualTriggerView = cVar3.w;
                            cVar3.Z((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1());
                            cVar3.J(foodDiscoveryFragment.getViewLifecycleOwner());
                            cVar3.j();
                            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = foodDiscoveryFragment.V1;
                            if (swiggyCommonRecyclerView2 != null) {
                                contextualTriggerView.getClass();
                                contextualTriggerView.setupWithRecyclerView(swiggyCommonRecyclerView2);
                            }
                            contextualTriggerView.setIsInForeground(foodDiscoveryFragment.e1.b);
                            return;
                        }
                        return;
                    default:
                        int i14 = FoodDiscoveryFragment.m2;
                        if (foodDiscoveryFragment.getView() == null) {
                            return;
                        }
                        androidx.databinding.z zVar3 = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).G.b;
                        zVar3.getClass();
                        in.swiggy.android.food.databinding.a aVar7 = (in.swiggy.android.food.databinding.a) zVar3;
                        androidx.compose.runtime.internal.b bVar8 = aVar7.A;
                        in.swiggy.android.food.databinding.l lVar2 = aVar7.y;
                        bVar8.o(new in.swiggy.android.clusterwidget.e(i6, aVar7, foodDiscoveryFragment));
                        aVar7.N(225, foodDiscoveryFragment.u1());
                        aVar7.J(foodDiscoveryFragment.getViewLifecycleOwner());
                        aVar7.j();
                        if (Intrinsics.e(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).U5.b, Boolean.TRUE)) {
                            if (((View) bVar8.f6553c) != null) {
                                bVar8 = null;
                            }
                            if (bVar8 != null && (viewStub4 = (ViewStub) bVar8.f6552a) != null) {
                                viewStub4.inflate();
                            }
                        }
                        ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l6(false);
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = lVar2.z;
                        foodDiscoveryFragment.V1 = swiggyCommonRecyclerView3;
                        ContextualTriggerView contextualTriggerViewB2 = foodDiscoveryFragment.B1(false);
                        if (contextualTriggerViewB2 != null) {
                            swiggyCommonRecyclerView3.getClass();
                            contextualTriggerViewB2.setupWithRecyclerView(swiggyCommonRecyclerView3);
                        }
                        if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                            InitialSplashPage initialSplashPage = InitialSplashPage.Food;
                            initialSplashPage.getClass();
                            FragmentActivity activity7 = foodDiscoveryFragment.getActivity();
                            in.swiggy.android.discovery.interfaces.h hVar4 = activity7 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity7 : null;
                            if (hVar4 != null) {
                                ((HomeActivity) hVar4).I1(false, initialSplashPage);
                            }
                        }
                        in.swiggy.android.perfkit.recyclerview.f fVarB2 = in.swiggy.android.perfkit.recyclerview.f.o.b();
                        if (fVarB2.f62036k && (str2 = fVarB2.f62033h) != null && (bVar4 = fVarB2.f62035j) != null && (view5 = foodDiscoveryFragment.getView()) != null) {
                            fVarB2.a(view5, str2, bVar4.a());
                        }
                        androidx.compose.runtime.internal.b bVar9 = lVar2.x;
                        bVar9.getClass();
                        swiggyCommonRecyclerView3.getClass();
                        foodDiscoveryFragment.H1(bVar9, swiggyCommonRecyclerView3);
                        return;
                }
            }
        });
        super.onViewCreated(view, bundle);
        dagger.a aVar7 = this.C1;
        if (aVar7 == null) {
            Intrinsics.l("screenshotRecorder");
            throw null;
        }
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.food.pageviewmodels.y) u1()).R4()).T();
        boolean zT5 = ((in.swiggy.android.food.pageviewmodels.y) u1()).T5();
        boolean zBooleanValue = ((Boolean) this.T1.getF87262a()).booleanValue();
        if (zT && zT5 && !zBooleanValue) {
            Object obj = aVar7.get();
            obj.getClass();
            ((in.swiggy.android.screenshotcapture.internal.recording.d) obj).c();
        }
        F1();
        in.swiggy.android.food.pageviewmodels.y yVar = (in.swiggy.android.food.pageviewmodels.y) u1();
        LayoutInflater.Factory activity5 = getActivity();
        in.swiggy.android.discovery.interfaces.h hVar2 = activity5 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity5 : null;
        yVar.K6(hVar2 != null ? ((in.swiggy.android.mvvm.home.viewmodel.w) ((HomeActivity) hVar2).D0()).v5() : null);
        x4 x4VarC1 = C1();
        in.swiggy.android.discovery.services.a aVar8 = this.p0;
        if (aVar8 == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        w4 w4Var = new w4(x4VarC1, aVar8, viewLifecycleOwner);
        w4Var.b(((in.swiggy.android.food.pageviewmodels.y) u1()).P4());
        w4Var.e(((in.swiggy.android.food.pageviewmodels.y) u1()).x4());
        w4Var.c(((in.swiggy.android.food.pageviewmodels.y) u1()).O4());
        LayoutInflater.Factory activity6 = getActivity();
        in.swiggy.android.discovery.interfaces.h hVar3 = activity6 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity6 : null;
        if (hVar3 != null && (mutableLiveData = ((in.swiggy.android.discovery.navigation.b) ((in.swiggy.android.mvvm.home.viewmodel.w) ((HomeActivity) hVar3).D0()).D2.getF87262a()).b) != null) {
            w4Var.d(mutableLiveData);
        }
        LayoutInflater.Factory activity7 = getActivity();
        in.swiggy.android.discovery.interfaces.h hVar4 = activity7 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity7 : null;
        if (hVar4 != null && (liveDataD1 = ((HomeActivity) hVar4).d1("swiggy://restaurantList", false)) != null) {
            w4Var.g(liveDataD1);
        }
        if (((in.swiggy.android.food.pageviewmodels.y) u1()).o5().e()) {
            ((in.swiggy.android.food.pageviewmodels.y) u1()).r4().observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new a(this, 9)));
        }
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        in.swiggy.android.deeplink.c cVar2 = this.A0;
        if (cVar2 == null) {
            Intrinsics.l("deeplinkHandler");
            throw null;
        }
        in.swiggy.android.discovery.backToTop.c cVarN4 = ((in.swiggy.android.food.pageviewmodels.y) u1()).n4();
        if (this.p1 == null) {
            Intrinsics.l("kClassProvider");
            throw null;
        }
        new f2(viewLifecycleOwner2, this, cVar2, null, cVarN4, new a(this, 10), 16).Y(((in.swiggy.android.food.pageviewmodels.y) u1()).v4().g());
        int i5 = 23;
        ((in.swiggy.android.food.pageviewmodels.y) u1()).E4().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(23, new a(this, 11)));
        ((in.swiggy.android.discovery.services.o) C1().b()).b0();
        t tVar = this.U1;
        final int i6 = 1;
        if (tVar != null) {
            j jVar = ((o) tVar).b;
            ((in.swiggy.android.food.pageviewmodels.y) u1()).K1(jVar.f().A.m() && (dynamicBottomBarE = jVar.e()) != null && dynamicBottomBarE.getVisibility() == 0);
        }
        l lVar = this.C0;
        if (lVar == null) {
            Intrinsics.l("hasFoodOrder");
            throw null;
        }
        lVar.a().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(23, new a(this, 12)));
        l lVar2 = this.C0;
        if (lVar2 == null) {
            Intrinsics.l("hasFoodOrder");
            throw null;
        }
        lVar2.b().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(23, new a(this, i4)));
        C1().a().a(((in.swiggy.android.food.pageviewmodels.y) u1()).H4());
        ((in.swiggy.android.food.pageviewmodels.y) u1()).M4().observe(getViewLifecycleOwner(), new in.swiggy.android.activities.l(i5, new a(this, i6)));
        in.swiggy.android.utils.h.a().f68028e.add(this.j2);
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new FoodDiscoveryFragment$subscribeToVegToggleStatus$1(this, null), 3);
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass12(null), 3);
        ((in.swiggy.android.feature.menuv2.viewmodel.i) this.e2.getF87262a()).J3().observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new a(this, 5)));
        ((in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.d) this.d2.getF87262a()).U3().observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new a(this, i2)));
        ((k) t1()).L.o(new ViewStub.OnInflateListener(this) { // from class: in.swiggy.android.food.fragment.g
            public final /* synthetic */ FoodDiscoveryFragment b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view3) {
                DlsIcon iconIvBinding;
                String str;
                in.swiggy.android.perfkit.recyclerview.b bVar3;
                View view4;
                String str2;
                in.swiggy.android.perfkit.recyclerview.b bVar4;
                View view5;
                ViewStub viewStub4;
                int i7 = i6;
                int i8 = 4;
                final int i9 = 0;
                final FoodDiscoveryFragment foodDiscoveryFragment = this.b;
                switch (i7) {
                    case 0:
                        int i10 = FoodDiscoveryFragment.m2;
                        if (foodDiscoveryFragment.getView() == null) {
                            return;
                        }
                        androidx.databinding.z zVar = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).H.b;
                        zVar.getClass();
                        in.swiggy.android.food.databinding.b bVar5 = (in.swiggy.android.food.databinding.b) zVar;
                        in.swiggy.android.food.databinding.l lVar3 = bVar5.y;
                        bVar5.N(225, foodDiscoveryFragment.u1());
                        bVar5.J(foodDiscoveryFragment.getViewLifecycleOwner());
                        bVar5.j();
                        ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l6(false);
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView = lVar3.z;
                        foodDiscoveryFragment.V1 = swiggyCommonRecyclerView;
                        ContextualTriggerView contextualTriggerViewB1 = foodDiscoveryFragment.B1(false);
                        if (contextualTriggerViewB1 != null) {
                            swiggyCommonRecyclerView.getClass();
                            contextualTriggerViewB1.setupWithRecyclerView(swiggyCommonRecyclerView);
                        }
                        in.swiggy.android.commons.utils.a aVarV1 = foodDiscoveryFragment.v1();
                        LinearLayout linearLayout = bVar5.w;
                        final int i11 = 2;
                        if (linearLayout.getVisibility() != 0) {
                            if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                                FragmentActivity activity8 = foodDiscoveryFragment.getActivity();
                                in.swiggy.android.discovery.interfaces.h hVar5 = activity8 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity8 : null;
                                if (hVar5 != null) {
                                    ((HomeActivity) hVar5).G1(new int[2], InitialSplashPage.Food);
                                }
                            }
                        } else if (!linearLayout.isLaidOut() || linearLayout.isLayoutRequested()) {
                            linearLayout.addOnLayoutChangeListener(new androidx.viewpager2.adapter.a(i11, foodDiscoveryFragment, bVar5, aVarV1));
                        } else {
                            int[] iArr = new int[2];
                            if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                                AddressSelectorItem addressSelectorItem = bVar5.z.w;
                                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVarV1).a())) {
                                    addressSelectorItem.getSla().setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    iconIvBinding = addressSelectorItem.getAddressIcon();
                                } else {
                                    iconIvBinding = addressSelectorItem.getIconIvBinding();
                                }
                                iconIvBinding.setVisibility(4);
                                iconIvBinding.getLocationOnScreen(iArr);
                                FragmentActivity activity9 = foodDiscoveryFragment.getActivity();
                                in.swiggy.android.discovery.interfaces.h hVar6 = activity9 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity9 : null;
                                if (hVar6 != null) {
                                    ((HomeActivity) hVar6).G1(iArr, InitialSplashPage.Food);
                                }
                            }
                        }
                        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) foodDiscoveryFragment.v1()).a())) {
                            final ComposeView composeView = bVar5.C;
                            composeView.getClass();
                            q0 q0VarA = kotlinx.coroutines.flow.i.a(BusinessLine.Food);
                            q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
                            ObservableField observableField = new ObservableField();
                            composeView.setViewCompositionStrategy(n2.f8101a);
                            e0 e0Var = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4().f48923g;
                            FoodDiscoveryFragment$initComposeHeaderView$1 foodDiscoveryFragment$initComposeHeaderView$1 = new FoodDiscoveryFragment$initComposeHeaderView$1(0, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4(), in.swiggy.android.feature.header.e.class, "onAnimationComplete", "onAnimationComplete()V", 0);
                            FoodDiscoveryFragment$initComposeHeaderView$2 foodDiscoveryFragment$initComposeHeaderView$2 = new FoodDiscoveryFragment$initComposeHeaderView$2(1, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).G4(), in.swiggy.android.feature.header.e.class, "onStoryCollapsed", "onStoryCollapsed(Lin/swiggy/android/commonapp_kit/feature/header/CollapseReason;)V", 0);
                            FoodDiscoveryFragment$initComposeHeaderView$3 foodDiscoveryFragment$initComposeHeaderView$3 = new FoodDiscoveryFragment$initComposeHeaderView$3(0, foodDiscoveryFragment.u1(), in.swiggy.android.food.pageviewmodels.y.class, "onSurgeIntroComplete", "onSurgeIntroComplete()V", 0);
                            in.swiggy.android.header_widget.analytics.b bVar6 = new in.swiggy.android.header_widget.analytics.b(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).Q4(), q0VarA, ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).Y4());
                            int iP = ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).f50966e.p();
                            q0 q0Var = in.swiggy.android.header_widget.tooltip_manager.b.f51822a;
                            IFeatureFlags iFeatureFlags = foodDiscoveryFragment.c1;
                            if (iFeatureFlags == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("wp_global_pmm_defer_compose_enabled"), com.facebook.appevents.j.O("true", false));
                            c cVar3 = new c(foodDiscoveryFragment, i9);
                            Function0 function0 = new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar2;
                                    CTA ctaA3;
                                    int i12 = i9;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i12) {
                                        case 0:
                                            int i13 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i14 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar2 = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar2).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i15 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            final int i12 = 1;
                            in.swiggy.android.header_widget.f.f(composeView, e0Var, cVar3, q0VarA, q0VarA2, observableField, function0, new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar2;
                                    CTA ctaA3;
                                    int i13 = i12;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i13) {
                                        case 0:
                                            int i14 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i15 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar2 = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar2).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i16 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            }, new Function0() { // from class: in.swiggy.android.food.fragment.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    CTA ctaA;
                                    CTA ctaA2;
                                    t tVar2;
                                    CTA ctaA3;
                                    int i13 = i11;
                                    ComposeView composeView2 = composeView;
                                    FoodDiscoveryFragment foodDiscoveryFragment2 = foodDiscoveryFragment;
                                    switch (i13) {
                                        case 0:
                                            int i14 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar != null) {
                                                iVar.b();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        case 1:
                                            int i15 = FoodDiscoveryFragment.m2;
                                            ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().g();
                                            in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).G4().f48923g.f87960a.getValue();
                                            String link = null;
                                            if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar).b;
                                                if (dVar != null && (ctaA3 = dVar.a()) != null) {
                                                    link = ctaA3.getLink();
                                                }
                                            } else if (gVar instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                                                in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar).b;
                                                if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                                                    link = ctaA2.getLink();
                                                }
                                            } else if ((gVar instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar).f31841a.a()) != null) {
                                                link = ctaA.getLink();
                                            }
                                            if (link != null && link.length() != 0 && (tVar2 = foodDiscoveryFragment2.U1) != null) {
                                                ((o) tVar2).P(link);
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                        default:
                                            int i16 = FoodDiscoveryFragment.m2;
                                            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment2.u1()).J.b;
                                            if (iVar2 != null) {
                                                iVar2.q();
                                            }
                                            composeView2.performHapticFeedback(3);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            }, foodDiscoveryFragment$initComposeHeaderView$1, null, foodDiscoveryFragment$initComposeHeaderView$2, null, new in.swiggy.android.dls.span.d(13, foodDiscoveryFragment, composeView), foodDiscoveryFragment$initComposeHeaderView$3, null, null, null, null, bVar6, iP, zO, false, 8636928);
                        }
                        in.swiggy.android.perfkit.recyclerview.f fVarB = in.swiggy.android.perfkit.recyclerview.f.o.b();
                        if (fVarB.f62036k && (str = fVarB.f62033h) != null && (bVar3 = fVarB.f62035j) != null && (view4 = foodDiscoveryFragment.getView()) != null) {
                            fVarB.a(view4, str, bVar3.a());
                        }
                        androidx.compose.runtime.internal.b bVar7 = lVar3.x;
                        bVar7.getClass();
                        swiggyCommonRecyclerView.getClass();
                        foodDiscoveryFragment.H1(bVar7, swiggyCommonRecyclerView);
                        return;
                    case 1:
                        int i13 = FoodDiscoveryFragment.m2;
                        MatchHourFloatyView matchHourFloatyViewD1 = foodDiscoveryFragment.D1();
                        if (matchHourFloatyViewD1 != null) {
                            matchHourFloatyViewD1.setInteractionListener(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).T4());
                        }
                        view3.getClass();
                        if (view3.getVisibility() == 0) {
                            in.swiggy.android.food.pageviewmodels.y yVar2 = (in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1();
                            int i14 = in.swiggy.android.food.pageviewmodels.y.B6;
                            in.swiggy.matchhours_kit.state.f fVarE = yVar2.T4().e();
                            if (fVarE != null) {
                                yVar2.S.setValue(new in.swiggy.android.commons.utils.l(new w1(fVarE)));
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        int i15 = FoodDiscoveryFragment.m2;
                        androidx.databinding.z zVar2 = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).y.b;
                        in.swiggy.android.food.databinding.c cVar4 = zVar2 instanceof in.swiggy.android.food.databinding.c ? (in.swiggy.android.food.databinding.c) zVar2 : null;
                        if (cVar4 != null) {
                            ContextualTriggerView contextualTriggerView = cVar4.w;
                            cVar4.Z((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1());
                            cVar4.J(foodDiscoveryFragment.getViewLifecycleOwner());
                            cVar4.j();
                            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = foodDiscoveryFragment.V1;
                            if (swiggyCommonRecyclerView2 != null) {
                                contextualTriggerView.getClass();
                                contextualTriggerView.setupWithRecyclerView(swiggyCommonRecyclerView2);
                            }
                            contextualTriggerView.setIsInForeground(foodDiscoveryFragment.e1.b);
                            return;
                        }
                        return;
                    default:
                        int i16 = FoodDiscoveryFragment.m2;
                        if (foodDiscoveryFragment.getView() == null) {
                            return;
                        }
                        androidx.databinding.z zVar3 = (androidx.databinding.z) ((k) foodDiscoveryFragment.t1()).G.b;
                        zVar3.getClass();
                        in.swiggy.android.food.databinding.a aVar9 = (in.swiggy.android.food.databinding.a) zVar3;
                        androidx.compose.runtime.internal.b bVar8 = aVar9.A;
                        in.swiggy.android.food.databinding.l lVar4 = aVar9.y;
                        bVar8.o(new in.swiggy.android.clusterwidget.e(i8, aVar9, foodDiscoveryFragment));
                        aVar9.N(225, foodDiscoveryFragment.u1());
                        aVar9.J(foodDiscoveryFragment.getViewLifecycleOwner());
                        aVar9.j();
                        if (Intrinsics.e(((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).U5.b, Boolean.TRUE)) {
                            if (((View) bVar8.f6553c) != null) {
                                bVar8 = null;
                            }
                            if (bVar8 != null && (viewStub4 = (ViewStub) bVar8.f6552a) != null) {
                                viewStub4.inflate();
                            }
                        }
                        ((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).l6(false);
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = lVar4.z;
                        foodDiscoveryFragment.V1 = swiggyCommonRecyclerView3;
                        ContextualTriggerView contextualTriggerViewB2 = foodDiscoveryFragment.B1(false);
                        if (contextualTriggerViewB2 != null) {
                            swiggyCommonRecyclerView3.getClass();
                            contextualTriggerViewB2.setupWithRecyclerView(swiggyCommonRecyclerView3);
                        }
                        if (((in.swiggy.android.food.pageviewmodels.y) foodDiscoveryFragment.u1()).s.f64514f) {
                            InitialSplashPage initialSplashPage = InitialSplashPage.Food;
                            initialSplashPage.getClass();
                            FragmentActivity activity10 = foodDiscoveryFragment.getActivity();
                            in.swiggy.android.discovery.interfaces.h hVar7 = activity10 instanceof in.swiggy.android.discovery.interfaces.h ? (in.swiggy.android.discovery.interfaces.h) activity10 : null;
                            if (hVar7 != null) {
                                ((HomeActivity) hVar7).I1(false, initialSplashPage);
                            }
                        }
                        in.swiggy.android.perfkit.recyclerview.f fVarB2 = in.swiggy.android.perfkit.recyclerview.f.o.b();
                        if (fVarB2.f62036k && (str2 = fVarB2.f62033h) != null && (bVar4 = fVarB2.f62035j) != null && (view5 = foodDiscoveryFragment.getView()) != null) {
                            fVarB2.a(view5, str2, bVar4.a());
                        }
                        androidx.compose.runtime.internal.b bVar9 = lVar4.x;
                        bVar9.getClass();
                        swiggyCommonRecyclerView3.getClass();
                        foodDiscoveryFragment.H1(bVar9, swiggyCommonRecyclerView3);
                        return;
                }
            }
        });
        this.Y1 = ((k) t1()).A;
        ((k) t1()).A.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.food.fragment.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                in.swiggy.android.widget.primaryfilters.b bVar3;
                int i7 = FoodDiscoveryFragment.m2;
                WeakReference weakReference = ((in.swiggy.android.food.pageviewmodels.y) this.f50829a.u1()).y;
                if (weakReference == null || (bVar3 = (in.swiggy.android.widget.primaryfilters.b) weakReference.get()) == null) {
                    return;
                }
                bVar3.M.removeCallbacksAndMessages(null);
                List list = bVar3.F;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof in.swiggy.android.widget.primaryfilters.internal.c) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((in.swiggy.android.widget.primaryfilters.internal.c) it.next()).W1.f(false);
                }
                in.swiggy.android.food.pageviewmodels.m mVar = bVar3.x;
                if (mVar != null) {
                    mVar.invoke();
                }
            }
        });
        ((in.swiggy.android.food.pageviewmodels.y) u1()).b5().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(23, new a(this, i3)));
        ((in.swiggy.android.food.pageviewmodels.y) u1()).a5().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(23, new a(this, 4)));
        ((in.swiggy.android.food.pageviewmodels.y) u1()).l4().b().observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new AnonymousClass13(this)));
    }

    @Override // in.swiggy.android.discovery.permissions.pushnotification.e
    /* JADX INFO: renamed from: r0, reason: from getter */
    public final in.swiggy.android.permission.e getH2() {
        return this.h2;
    }

    @Override // in.swiggy.android.commonsui.view.q
    public final void r1() {
        ((in.swiggy.android.food.pageviewmodels.y) u1()).t6();
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void s() {
        ((in.swiggy.android.food.pageviewmodels.y) u1()).a4();
        ObservableBoolean observableBoolean = this.e1;
        observableBoolean.f(false);
        if (((in.swiggy.android.food.pageviewmodels.y) u1()).o5().e()) {
            E1(false, false);
        }
        t tVar = this.U1;
        if (tVar != null) {
            j jVar = ((o) tVar).b;
            in.swiggy.android.mvvm.home.services.d dVar = jVar.v;
            if (dVar != null) {
                jVar.f().X.removeOnLayoutChangeListener(dVar);
            }
            jVar.v = null;
        }
        if (((in.swiggy.android.food.pageviewmodels.y) u1()).Q5()) {
            ((in.swiggy.android.food.pageviewmodels.y) u1()).S4().r(null, false);
        }
        ContextualTriggerView contextualTriggerViewB1 = B1(false);
        if (contextualTriggerViewB1 != null) {
            contextualTriggerViewB1.setIsInForeground(observableBoolean.b);
        }
        MatchHourFloatyView matchHourFloatyViewD1 = D1();
        if (matchHourFloatyViewD1 != null) {
            matchHourFloatyViewD1.q();
        }
        ((in.swiggy.android.food.pageviewmodels.y) u1()).g6();
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void v(boolean z) {
        ((in.swiggy.android.food.pageviewmodels.y) u1()).N6(z);
        org.jose4j.jwa.e eVar = this.f2;
        if (eVar != null) {
            eVar.C(!z);
        }
    }

    @Override // in.swiggy.android.mndutils.interfaces.u
    public final void w() {
        ((in.swiggy.android.discovery.services.o) C1().b()).n(true, BusinessLine.Food);
    }

    @Override // in.swiggy.android.apputils.interfaces.g
    public final void z() {
        in.swiggy.android.food.databinding.p pVar;
        AddressSelectorItem addressSelectorItem;
        DlsIcon iconIvBinding;
        androidx.databinding.z zVar = (androidx.databinding.z) ((k) t1()).H.b;
        DlsIcon dlsIcon = null;
        in.swiggy.android.food.databinding.b bVar = zVar instanceof in.swiggy.android.food.databinding.b ? (in.swiggy.android.food.databinding.b) zVar : null;
        if (bVar != null && (pVar = bVar.z) != null && (addressSelectorItem = pVar.w) != null) {
            if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) v1()).a())) {
                addressSelectorItem.getSla().setAlpha(1.0f);
                iconIvBinding = addressSelectorItem.getAddressIcon();
            } else {
                iconIvBinding = addressSelectorItem.getIconIvBinding();
            }
            dlsIcon = iconIvBinding;
        }
        if (dlsIcon != null) {
            dlsIcon.setVisibility(0);
        }
        ((in.swiggy.android.food.pageviewmodels.y) u1()).q6();
    }
}
