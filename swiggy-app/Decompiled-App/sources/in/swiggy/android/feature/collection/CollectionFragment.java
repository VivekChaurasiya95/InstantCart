package in.swiggy.android.feature.collection;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.camera.camera2.internal.f2;
import androidx.compose.runtime.h1;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.z1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.a3;
import in.swiggy.android.commonapp.databinding.h2;
import in.swiggy.android.commonapp.databinding.r1;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.titleBar.DlsTitleBar;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import java.util.HashMap;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r:\u0001\u0010B\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/feature/collection/CollectionFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/feature/collection/k0;", "Lin/swiggy/android/commonapp/databinding/r1;", "Lin/swiggy/android/commonsui/ui/arch/f;", "Lin/swiggy/android/bottombar/interfaces/d;", "Lin/swiggy/android/bottombar/interfaces/c;", "Lin/swiggy/android/clusterwidget/masthead/e;", "Lin/swiggy/android/apputils/interfaces/b;", "Lin/swiggy/android/bottombar/interfaces/e;", "Lin/swiggy/android/perfkit/utils/a;", "Lin/swiggy/android/perfkit/jankstats/g;", "Lin/swiggy/android/foodcart/c;", "Lin/swiggy/android/foodcart/partialcart/f;", "<init>", "()V", "in/swiggy/android/instamart_widgets/di/a", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CollectionFragment extends BaseFragment implements in.swiggy.android.commonsui.ui.arch.f, in.swiggy.android.bottombar.interfaces.d, in.swiggy.android.bottombar.interfaces.c, in.swiggy.android.clusterwidget.masthead.e, in.swiggy.android.apputils.interfaces.b, in.swiggy.android.bottombar.interfaces.e, in.swiggy.android.perfkit.utils.a, in.swiggy.android.perfkit.jankstats.g, in.swiggy.android.foodcart.c, in.swiggy.android.foodcart.partialcart.f {
    public static final /* synthetic */ int w2 = 0;
    public final ViewModelLazy A0;
    public in.swiggy.android.searchresults.f A1;
    public in.swiggy.android.feature.landing.service.g C0;
    public dagger.a C1;
    public dagger.a T1;
    public dagger.a U1;
    public Optional V1;
    public in.swiggy.android.foodcart.overlay.a W1;
    public in.swiggy.android.analytics.interfaces.a X1;
    public in.swiggy.android.navigation.a Y1;
    public dagger.a Z1;
    public in.swiggy.android.partialcart.o a2;
    public ICartPageLifecycleObserver b2;
    public final org.jose4j.jwa.e c0;
    public in.swiggy.android.discovery.services.a c1;
    public dagger.a c2;
    public in.swiggy.android.partialcart.y d2;
    public in.swiggy.android.mndutils.interfaces.p e1;
    public androidx.camera.core.imagecapture.k e2;
    public boolean f2;
    public in.swiggy.android.fragmentservices.impl.e g1;
    public final in.swiggy.android.permission.e g2;
    public in.swiggy.android.mndutils.interfaces.t h2;
    public g i2;
    public s j2;
    public int k2;
    public k l2;
    public final in.swiggy.android.permission.gps.d m2;
    public in.swiggy.android.activityservices.impl.quickOverlayAnimation.f n2;
    public s o2;
    public final ViewModelLazy p0;
    public in.swiggy.android.deeplink.c p1;
    public in.swiggy.android.foodcart.partialcart.a p2;
    public int q2;
    public final h1 r2;
    public f2 s2;
    public in.swiggy.android.notificationkit.utils.j t2;
    public final n u2;
    public final n v2;
    public in.swiggy.android.discovery.contextualtrigger.triggers.l x1;
    public dagger.a y1;

    /* JADX INFO: renamed from: in.swiggy.android.feature.collection.CollectionFragment$onViewCreated$6, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.CollectionFragment$onViewCreated$6", f = "CollectionFragment.kt", l = {394}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass6 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47976a;

        /* JADX INFO: renamed from: in.swiggy.android.feature.collection.CollectionFragment$onViewCreated$6$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.CollectionFragment$onViewCreated$6$1", f = "CollectionFragment.kt", l = {396}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f47977a;
            public final /* synthetic */ CollectionFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CollectionFragment collectionFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = collectionFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass1(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f47977a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
                    CollectionFragment collectionFragment = this.b;
                    if (!in.swiggy.android.apputils.network.f.d(((k0) collectionFragment.u1()).m4())) {
                        return Unit.f87273a;
                    }
                    kotlinx.coroutines.flow.q0 q0Var = in.swiggy.android.apputils.network.f.f30376d;
                    b bVar = new b(collectionFragment, 2);
                    this.f47977a = 1;
                    if (q0Var.collect(bVar, this) == coroutineSingletons) {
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
            return CollectionFragment.this.new AnonymousClass6(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f47976a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                Lifecycle.State state = Lifecycle.State.RESUMED;
                CollectionFragment collectionFragment = CollectionFragment.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(collectionFragment, null);
                this.f47976a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(collectionFragment, state, anonymousClass1, this) == coroutineSingletons) {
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

    public CollectionFragment() {
        super(in.swiggy.android.commonapp.i.fragment_collection, kotlin.jvm.internal.q.a(k0.class));
        this.c0 = new org.jose4j.jwa.e(this, 29);
        this.p0 = z1.a(this, kotlin.jvm.internal.q.a(in.swiggy.android.feature.menuv2.viewmodel.i.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.feature.collection.CollectionFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.feature.collection.CollectionFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.feature.collection.CollectionFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.A0 = z1.a(this, kotlin.jvm.internal.q.a(in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.d.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.feature.collection.CollectionFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.feature.collection.CollectionFragment$special$$inlined$activityViewModels$default$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.feature.collection.CollectionFragment$special$$inlined$activityViewModels$default$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.g2 = new in.swiggy.android.permission.e(this, kotlin.collections.a0.j("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"));
        this.m2 = new in.swiggy.android.permission.gps.d(this, new n(this, 9));
        this.r2 = androidx.compose.runtime.t.p(null);
        this.u2 = new n(this, 10);
        this.v2 = new n(this, 11);
    }

    public static final void A1(CollectionFragment collectionFragment) {
        boolean zJ = ((k0) collectionFragment.u1()).x6().j();
        LinearLayout linearLayout = ((r1) collectionFragment.t1()).o2;
        linearLayout.getClass();
        boolean z = linearLayout.getVisibility() == 0;
        ((k0) collectionFragment.u1()).x6().e(zJ && !z);
        View view = ((r1) collectionFragment.t1()).n2;
        view.getClass();
        view.setVisibility((zJ && z) ? 0 : 8);
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void A() {
        ((k0) u1()).J5();
        in.swiggy.android.mndutils.interfaces.t tVar = this.h2;
        if (tVar != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar).t0(this.v2);
            in.swiggy.android.mndutils.interfaces.t tVar2 = this.h2;
            if (tVar2 != null) {
                ((in.swiggy.android.mvvm.home.services.o) tVar2).u0(this.u2);
            }
        }
        MatchHourFloatyView matchHourFloatyViewB1 = B1();
        if (matchHourFloatyViewB1 != null) {
            matchHourFloatyViewB1.r();
        }
        ContextualTriggerView contextualTriggerView = ((r1) t1()).N;
        contextualTriggerView.getClass();
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = ((r1) t1()).g1;
        swiggyCommonRecyclerView.getClass();
        View view = this.h2 != null ? null : ((r1) t1()).V.f10142e;
        in.swiggy.android.deeplink.c cVar = this.p1;
        if (cVar != null) {
            in.swiggy.android.instamart_widgets.di.a.O(this, contextualTriggerView, swiggyCommonRecyclerView, view, cVar, ((k0) u1()).O4().g(), ((k0) u1()).N4().c());
        } else {
            Intrinsics.l("deeplinkHandler");
            throw null;
        }
    }

    public final MatchHourFloatyView B1() {
        androidx.databinding.z zVar = (androidx.databinding.z) ((r1) t1()).C1.b;
        in.swiggy.android.foodcommons.databinding.h hVar = zVar instanceof in.swiggy.android.foodcommons.databinding.h ? (in.swiggy.android.foodcommons.databinding.h) zVar : null;
        View view = hVar != null ? hVar.f10142e : null;
        if (view instanceof MatchHourFloatyView) {
            return (MatchHourFloatyView) view;
        }
        return null;
    }

    public final in.swiggy.android.analytics.interfaces.a C1() {
        in.swiggy.android.analytics.interfaces.a aVar = this.X1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final SwipeSliderView D1() {
        androidx.databinding.z zVar = (androidx.databinding.z) ((r1) t1()).Y.b;
        a3 a3Var = zVar instanceof a3 ? (a3) zVar : null;
        View view = a3Var != null ? a3Var.f10142e : null;
        if (view instanceof SwipeSliderView) {
            return (SwipeSliderView) view;
        }
        return null;
    }

    @Override // in.swiggy.android.perfkit.jankstats.g
    public final String E0() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("collection_id")) == null) {
            Bundle arguments2 = getArguments();
            string = arguments2 != null ? arguments2.getString("collection_id") : null;
        }
        if (string != null) {
            if (StringsKt.T(string)) {
                string = null;
            }
            if (string != null) {
                return "collection:".concat(string);
            }
        }
        return null;
    }

    public final void E1() {
        ObservableBoolean observableBoolean;
        final View view = ((r1) t1()).V.f10142e;
        view.getClass();
        view.post(new Runnable() { // from class: in.swiggy.android.feature.collection.m
            @Override // java.lang.Runnable
            public final void run() {
                int height;
                int i2 = CollectionFragment.w2;
                CollectionFragment collectionFragment = this.f48076a;
                if (collectionFragment.getView() == null || (height = view.getHeight()) <= 0 || height == collectionFragment.q2) {
                    return;
                }
                collectionFragment.q2 = height;
                ((k0) collectionFragment.u1()).F5(height);
            }
        });
        if (this.h2 == null) {
            this.i2 = new g(this, 3);
            ((r1) t1()).V.f10142e.addOnLayoutChangeListener(this.i2);
            s sVar = new s(this, 1);
            this.j2 = sVar;
            in.swiggy.android.feature.landing.viewmodel.k0 k0VarC5 = ((k0) u1()).c5();
            if (k0VarC5 == null || (observableBoolean = k0VarC5.k2) == null) {
                return;
            }
            observableBoolean.z(sVar);
        }
    }

    @Override // in.swiggy.android.perfkit.utils.a
    /* JADX INFO: renamed from: H0, reason: from getter */
    public final org.jose4j.jwa.e getM2() {
        return this.c0;
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final void J0(boolean z) {
        ((k0) u1()).getClass();
        ((k0) u1()).H5(z);
    }

    @Override // in.swiggy.android.clusterwidget.masthead.e
    public final void K(String str) {
        str.getClass();
        ((k0) u1()).d5().a(str);
    }

    @Override // in.swiggy.android.bottombar.interfaces.e
    public final void K1(boolean z) {
        ((k0) u1()).K1(z);
    }

    @Override // in.swiggy.android.foodcart.c
    public final void M() {
        in.swiggy.android.partialcart.y yVar = this.d2;
        if (yVar != null) {
            yVar.b();
        } else {
            ((k0) u1()).m7();
            ((k0) u1()).F7();
        }
        k kVar = this.l2;
        if (kVar != null) {
            kVar.e();
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void T0(boolean z) {
        in.swiggy.android.partialcart.y yVar = this.d2;
        if (yVar != null) {
            yVar.j(z);
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void a(int i2, ChangeWebViewHeightType changeWebViewHeightType, Function0 function0) {
        changeWebViewHeightType.getClass();
        function0.getClass();
        in.swiggy.android.partialcart.y yVar = this.d2;
        if (yVar != null) {
            yVar.l(i2, changeWebViewHeightType, function0);
        } else {
            function0.invoke();
        }
    }

    @Override // in.swiggy.android.apputils.interfaces.b
    public final String a1() {
        return ((k0) u1()).j();
    }

    @Override // in.swiggy.android.foodcart.c
    public final void c1(String str) {
        str.getClass();
        if (str.equalsIgnoreCase("QUICK_CHECKOUT") || kotlin.text.x.p(str, "QUICK_CHECKOUT", false)) {
            M();
            ((k0) u1()).G7();
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void d(String str) {
        str.getClass();
        in.swiggy.android.partialcart.y yVar = this.d2;
        if (yVar != null) {
            yVar.k(str);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "CollectionFragment";
    }

    @Override // in.swiggy.android.perfkit.jankstats.g
    public final String k0() {
        Intent intent;
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("collection_deeplink")) != null) {
            return string;
        }
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("deeplink") : null;
        if (string2 != null) {
            return string2;
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        return intent.getDataString();
    }

    @Override // in.swiggy.android.foodcart.c
    public final void l0() {
        in.swiggy.android.partialcart.y yVar = this.d2;
        if (yVar != null) {
            yVar.i();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.f
    public final boolean m() {
        in.swiggy.android.feature.landing.viewmodel.k0 k0VarC5 = ((k0) u1()).c5();
        if (k0VarC5 == null || !k0VarC5.i()) {
            if (((k0) u1()).q7()) {
                ((k0) u1()).l6();
                return true;
            }
            FlowContext flowContextX4 = ((k0) u1()).X4();
            if (Intrinsics.e(flowContextX4 != null ? flowContextX4.getType() : null, CTAData.TYPE_PREORDER) && m0() == BusinessLine.Food) {
                ((k0) u1()).f6();
            }
            in.swiggy.android.partialcart.y yVar = this.d2;
            boolean z = false;
            if (yVar == null || !yVar.f()) {
                return false;
            }
            in.swiggy.android.partialcart.y yVar2 = this.d2;
            if (yVar2 != null && yVar2.e()) {
                z = true;
            }
            in.swiggy.android.partialcart.y yVar3 = this.d2;
            if ((yVar3 == null || !yVar3.c()) && !z) {
                return in.swiggy.android.dish.dishviewmodels.h0.S(this);
            }
        }
        return true;
    }

    @Override // in.swiggy.android.bottombar.interfaces.d
    public final BusinessLine m0() {
        return ((k0) u1()).r7() ? BusinessLine.Gifting : BusinessLine.Food;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        in.swiggy.android.fragmentservices.impl.e eVar = this.g1;
        if (eVar != null) {
            eVar.b(this.g2, this.m2, BusinessLine.Food);
        } else {
            Intrinsics.l("locationComponentService");
            throw null;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        BusinessLine businessLine;
        String string;
        int iB;
        layoutInflater.getClass();
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                string = arguments.getString("pageType");
            } catch (Exception unused) {
                businessLine = BusinessLine.Food;
            }
        } else {
            string = null;
        }
        if (Intrinsics.e(string, "GIFTING")) {
            businessLine = BusinessLine.Gifting;
        } else {
            businessLine = arguments != null ? (BusinessLine) com.bumptech.glide.e.x(arguments, "extra_business_line", BusinessLine.class) : null;
            if (businessLine == null) {
                businessLine = BusinessLine.Food;
            }
        }
        Bundle arguments2 = getArguments();
        ThemeCategories themeCategories = Intrinsics.e(arguments2 != null ? arguments2.getString(CollectionLinkProcessor.THEME) : null, "gourmet_dark") ? ThemeCategories.THEME_GOURMET : ThemeCategories.THEME_DEFAULT;
        FragmentActivity activity = getActivity();
        HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
        if (homeActivity != null) {
            homeActivity.Y0(themeCategories == ThemeCategories.THEME_GOURMET);
        }
        BusinessLine businessLine2 = BusinessLine.Gifting;
        if (businessLine == businessLine2) {
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) v1()).a();
            appTypeA.getClass();
            if (businessLine == businessLine2) {
                iB = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_GiftingLight;
            } else {
                iB = (businessLine == BusinessLine.Instamart || com.bumptech.glide.d.c0(appTypeA)) ? in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
            }
        } else {
            Bundle arguments3 = getArguments();
            if (kotlin.text.x.q(arguments3 != null ? arguments3.getString("businessLineId") : null, "dineout", true)) {
                dagger.a aVar = this.c2;
                if (aVar == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                iB = ((in.swiggy.android.apputils.d0) obj).b();
            } else {
                AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) v1()).a();
                appTypeA2.getClass();
                int i2 = themeCategories == null ? -1 : in.swiggy.android.apputils.b.b[themeCategories.ordinal()];
                if (i2 == 1) {
                    iB = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                } else if (i2 == 2) {
                    iB = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Gourmet_Dark;
                } else if (com.bumptech.glide.d.c0(appTypeA2)) {
                    iB = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
                } else {
                    iB = appTypeA2 == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
                }
            }
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), iB));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ShimmerFrameLayout shimmerFrameLayout;
        in.swiggy.android.feature.landing.viewmodel.k0 k0VarC5;
        ObservableBoolean observableBoolean;
        f2 f2Var = this.s2;
        if (f2Var != null) {
            f2Var.m0();
        }
        this.s2 = null;
        androidx.camera.core.imagecapture.k kVar = this.e2;
        if (kVar != null) {
            kVar.p();
        }
        this.e2 = null;
        in.swiggy.android.partialcart.y yVar = this.d2;
        if (yVar != null) {
            yVar.a(true);
        }
        this.d2 = null;
        this.f2 = false;
        this.q2 = 0;
        in.swiggy.android.mndutils.interfaces.t tVar = this.h2;
        if (tVar != null) {
            in.swiggy.android.mvvm.home.services.j jVar = ((in.swiggy.android.mvvm.home.services.o) tVar).b;
            in.swiggy.android.mvvm.home.services.d dVar = jVar.v;
            if (dVar != null) {
                jVar.f().X.removeOnLayoutChangeListener(dVar);
            }
            jVar.v = null;
        }
        in.swiggy.android.mndutils.interfaces.t tVar2 = this.h2;
        if (tVar2 != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar2).b.x = null;
        }
        g gVar = this.i2;
        if (gVar != null) {
            ((r1) t1()).V.f10142e.removeOnLayoutChangeListener(gVar);
        }
        this.i2 = null;
        s sVar = this.j2;
        if (sVar != null && (k0VarC5 = ((k0) u1()).c5()) != null && (observableBoolean = k0VarC5.k2) != null) {
            observableBoolean.y3(sVar);
        }
        this.j2 = null;
        ((r1) t1()).g1.setAdapter(null);
        if (((r1) t1()).y1.m()) {
            androidx.databinding.z zVar = (androidx.databinding.z) ((r1) t1()).y1.b;
            in.swiggy.android.lottieloader.databinding.a aVar = zVar instanceof in.swiggy.android.lottieloader.databinding.a ? (in.swiggy.android.lottieloader.databinding.a) zVar : null;
            if (aVar != null && (shimmerFrameLayout = aVar.w) != null) {
                shimmerFrameLayout.a();
            }
        }
        ((r1) t1()).F.z();
        MatchHourFloatyView matchHourFloatyViewB1 = B1();
        if (matchHourFloatyViewB1 != null) {
            matchHourFloatyViewB1.o();
        }
        ((k0) u1()).T5(null);
        in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVar = this.n2;
        if (fVar != null) {
            ((r1) t1()).B.l(fVar);
        }
        this.n2 = null;
        in.swiggy.android.foodcart.partialcart.a aVar2 = this.p2;
        if (aVar2 != null) {
            aVar2.d();
        }
        this.p2 = null;
        s sVar2 = this.o2;
        if (sVar2 != null) {
            ((k0) u1()).c7().b().y3(sVar2);
        }
        this.o2 = null;
        in.swiggy.android.notificationkit.utils.j jVar2 = this.t2;
        if (jVar2 != null) {
            jVar2.l();
        }
        this.t2 = null;
        in.swiggy.android.feature.landing.service.g gVar2 = this.C0;
        if (gVar2 != null) {
            gVar2.d();
        }
        k kVar2 = this.l2;
        if (kVar2 != null) {
            kVar2.g();
        }
        this.l2 = null;
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((k0) u1()).d6();
        ((k0) u1()).P7(true);
        MatchHourFloatyView matchHourFloatyViewB1 = B1();
        if (matchHourFloatyViewB1 != null) {
            matchHourFloatyViewB1.q();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((k0) u1()).P7(false);
        ((k0) u1()).N7();
        if (((k0) u1()).v7()) {
            in.swiggy.android.notificationkit.utils.j jVar = this.t2;
            if (jVar != null) {
                jVar.l();
            }
            dagger.a aVar = this.U1;
            if (aVar == null) {
                Intrinsics.l("cartCommunicationService");
                throw null;
            }
            Object obj = aVar.get();
            in.swiggy.android.notificationkit.utils.j jVar2 = new in.swiggy.android.notificationkit.utils.j(1, obj instanceof in.swiggy.android.mvvm.services.g ? (in.swiggy.android.mvvm.services.g) obj : null, new CollectionFragment$bindAipLimitListeners$1(u1()), new CollectionFragment$bindAipLimitListeners$2(u1()));
            jVar2.g();
            this.t2 = jVar2;
        }
        if (!((k0) u1()).A7()) {
            A();
        }
        if (((k0) u1()).B5()) {
            dagger.a aVar2 = this.T1;
            if (aVar2 != null) {
                ((in.swiggy.android.widget.restaurant.commons.services.i) aVar2.get()).c();
            } else {
                Intrinsics.l("saveRestaurantService");
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        in.swiggy.android.commonsui.rv.c cVarD;
        Intent intent;
        view.getClass();
        super.onViewCreated(view, bundle);
        LayoutInflater.Factory activity = getActivity();
        in.swiggy.android.commonsui.interfaces.a aVar = activity instanceof in.swiggy.android.commonsui.interfaces.a ? (in.swiggy.android.commonsui.interfaces.a) activity : null;
        if (aVar != null && (cVarD = aVar.D()) != null) {
            View view2 = ((r1) t1()).f10142e;
            view2.getClass();
            cVarD.f((ViewGroup) view2, null);
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString("collection_deeplink") : null;
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString("launchReferrer") : null;
            FragmentActivity activity2 = getActivity();
            if (in.swiggy.android.dodineoutwidgets.di.a.x(kotlin.collections.a0.j(string, string2, (activity2 == null || (intent = activity2.getIntent()) == null) ? null : intent.getDataString()))) {
                dagger.a aVar2 = this.y1;
                if (aVar2 == null) {
                    Intrinsics.l("swiggyPreFetchViewProvidersV2");
                    throw null;
                }
                HashMap map = (HashMap) ((in.swiggy.android.mvvm.o) ((in.swiggy.android.mvvm.g) aVar2.get())).N.getF87262a();
                map.getClass();
                in.swiggy.android.commonsui.rv.g gVar = cVarD.f32344a;
                gVar.getClass();
                ConcurrentHashMap concurrentHashMap = gVar.f32351c;
                concurrentHashMap.clear();
                concurrentHashMap.putAll(map);
                View view3 = ((r1) t1()).f10142e;
                view3.getClass();
                cVarD.b((ViewGroup) view3, null);
            }
        }
        in.swiggy.android.feature.landing.service.g gVar2 = this.C0;
        if (gVar2 != null) {
            in.swiggy.android.discovery.services.a aVar3 = this.c1;
            if (aVar3 == null) {
                Intrinsics.l("clickNavigatorService");
                throw null;
            }
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar4 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(this, gVar2, aVar3);
            aVar4.Q(((k0) u1()).P4());
            aVar4.P(((k0) u1()).v6());
            in.swiggy.android.mndutils.interfaces.p pVar = this.e1;
            if (pVar == null) {
                Intrinsics.l("clickActionNavigationService");
                throw null;
            }
            aVar4.O(pVar.f());
            gVar2.n();
            if (((k0) u1()).B5()) {
                in.swiggy.android.discovery.services.a aVar5 = this.c1;
                if (aVar5 == null) {
                    Intrinsics.l("clickNavigatorService");
                    throw null;
                }
                new io.ktor.client.plugins.api.c(this, gVar2, aVar5).W(((k0) u1()).n4());
            }
        }
        in.swiggy.android.services.h hVar = new in.swiggy.android.services.h(((r1) t1()).F);
        hVar.b(new View.OnClickListener() { // from class: in.swiggy.android.feature.collection.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                int i2 = CollectionFragment.w2;
                this.f48075a.requireActivity().onBackPressed();
            }
        });
        ((k0) u1()).T5(hVar);
        ((k0) u1()).O7(m0());
        int i2 = 0;
        int i3 = 3;
        if (((k0) u1()).e7().f()) {
            DlsTitleBar dlsTitleBar = ((r1) t1()).H;
            dlsTitleBar.getClass();
            dlsTitleBar.setOnBackgroundColorChangedListener(new n(this, 12));
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new CollectionFragment$setupCollectionTitleBar$2(this, dlsTitleBar, null), 3);
            s sVar = new s(this, i2);
            this.o2 = sVar;
            ((k0) u1()).c7().b().z(sVar);
        }
        int i4 = 2;
        ((k0) u1()).K4().observe(getViewLifecycleOwner(), new u(i2, new n(this, i4)));
        ((k0) u1()).o4().observe(getViewLifecycleOwner(), new u(i2, new n(this, 7)));
        ContextualTriggerView contextualTriggerView = ((r1) t1()).I;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = ((r1) t1()).g1;
        swiggyCommonRecyclerView.getClass();
        contextualTriggerView.setupWithRecyclerView(swiggyCommonRecyclerView);
        in.swiggy.android.mndutils.interfaces.t tVar = this.h2;
        if (tVar != null) {
            ((in.swiggy.android.mvvm.home.services.o) tVar).t0(this.v2);
            in.swiggy.android.mndutils.interfaces.t tVar2 = this.h2;
            if (tVar2 != null) {
                ((in.swiggy.android.mvvm.home.services.o) tVar2).u0(this.u2);
            }
        }
        in.swiggy.android.discovery.contextualtrigger.triggers.l lVar = this.x1;
        if (lVar == null) {
            Intrinsics.l("hasFoodOrder");
            throw null;
        }
        lVar.a().observe(getViewLifecycleOwner(), new u(i2, new n(this, 8)));
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass6(null), 3);
        if (((k0) u1()).V7()) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getF30397e(), in.swiggy.android.commonapp.d.slide_up_pocket_hero);
            animationLoadAnimation.setAnimationListener(new t(this));
            ((r1) t1()).X1.startAnimation(animationLoadAnimation);
        } else {
            ((r1) t1()).X1.setVisibility(8);
        }
        ((in.swiggy.android.feature.menuv2.viewmodel.i) this.p0.getF87262a()).J3().observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new n(this, i3)));
        ((r1) t1()).C1.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.feature.collection.p
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view4) {
                int i5 = CollectionFragment.w2;
                CollectionFragment collectionFragment = this.f48145a;
                MatchHourFloatyView matchHourFloatyViewB1 = collectionFragment.B1();
                if (matchHourFloatyViewB1 != null) {
                    matchHourFloatyViewB1.setInteractionListener(((k0) collectionFragment.u1()).e5());
                }
                view4.getClass();
                if (view4.getVisibility() == 0) {
                    in.swiggy.android.feature.landing.viewmodel.u.Y5((in.swiggy.android.feature.landing.viewmodel.u) collectionFragment.u1());
                }
            }
        });
        int i5 = 4;
        ((k0) u1()).i5().a().observe(getViewLifecycleOwner(), new u(i2, new n(this, i5)));
        E1();
        DLSLottieAnimationView dLSLottieAnimationView = ((r1) t1()).B;
        dLSLottieAnimationView.getClass();
        this.n2 = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView, new e(this, 6));
        r1 r1Var = (r1) t1();
        k0 k0Var = (k0) u1();
        Optional optional = this.V1;
        if (optional == null) {
            Intrinsics.l("optionalFloatingCtaViewBinder");
            throw null;
        }
        in.swiggy.android.floatingcta.i iVar = (in.swiggy.android.floatingcta.i) in.swiggy.android.instamart_widgets.di.b.R(optional);
        in.swiggy.android.foodcart.overlay.a aVar6 = this.W1;
        if (aVar6 == null) {
            Intrinsics.l("transparentCartOverlayState");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        int i6 = 1;
        k kVar = new k(r1Var, k0Var, iVar, aVar6, viewLifecycleOwner2, this.h2 != null);
        kVar.b();
        this.l2 = kVar;
        if (((k0) u1()).v7()) {
            ComposeView composeView = ((r1) t1()).w;
            composeView.setViewCompositionStrategy(n2.f8101a);
            composeView.setContent(new androidx.compose.runtime.internal.f(new b0(this, i4), true, -615631840));
            in.swiggy.android.partialcart.o oVar = this.a2;
            if (oVar == null) {
                Intrinsics.l("aipRestaurantClosingPillCoordinator");
                throw null;
            }
            LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
            viewLifecycleOwner3.getClass();
            Bundle arguments3 = getArguments();
            String string3 = arguments3 != null ? arguments3.getString("extra_mro_cart_scope") : null;
            if (string3 == null) {
                string3 = "";
            }
            String str = string3;
            ConstraintLayout constraintLayout = ((r1) t1()).Y1;
            constraintLayout.getClass();
            ComposeView composeView2 = ((r1) t1()).w;
            composeView2.getClass();
            f2 f2Var = new f2(oVar, viewLifecycleOwner3, str, constraintLayout, composeView2, new e(this, i3), new e(this, i5), new n(this, i6), new e(this, 5));
            f2Var.u();
            this.s2 = f2Var;
            in.swiggy.android.partialcart.m mVarS6 = ((k0) u1()).s6();
            in.swiggy.android.partialcart.y yVar = new in.swiggy.android.partialcart.y(new n(this, i2), new CollectionFragment$bindPartialWebCart$2(u1()), new e(this, i4));
            LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
            viewLifecycleOwner4.getClass();
            yVar.g(viewLifecycleOwner4, mVarS6.c(), mVarS6.b(), mVarS6.a());
            this.d2 = yVar;
            SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = ((r1) t1()).g1;
            swiggyCommonRecyclerView2.getClass();
            View view4 = ((r1) t1()).C;
            view4.getClass();
            androidx.camera.core.imagecapture.k kVar2 = new androidx.camera.core.imagecapture.k(swiggyCommonRecyclerView2, view4);
            kVar2.h();
            this.e2 = kVar2;
            in.swiggy.android.partialcart.m mVarS7 = ((k0) u1()).s6();
            DLSLottieAnimationView dLSLottieAnimationView2 = ((r1) t1()).W1;
            dLSLottieAnimationView2.getClass();
            ImageView imageView = ((r1) t1()).V1;
            imageView.getClass();
            in.swiggy.android.foodcart.partialcart.a aVar7 = new in.swiggy.android.foodcart.partialcart.a(dLSLottieAnimationView2, imageView, mVarS7.g(), mVarS7.e(), mVarS7.f(), mVarS7.d(), ((k0) u1()).U4(), ((k0) u1()).V4(), new e(this, i6), new CollectionFragment$bindSavingsReinforcement$2(u1()), new CollectionFragment$bindSavingsReinforcement$3(u1()));
            aVar7.a();
            this.p2 = aVar7;
        }
        if (((k0) u1()).r7() && !((k0) u1()).t4()) {
            Object obj = ((k0) u1()).E6().get();
            obj.getClass();
            final in.swiggy.android.discovery.gifting.f fVar = (in.swiggy.android.discovery.gifting.f) obj;
            ((r1) t1()).W.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.feature.collection.o
                @Override // android.view.ViewStub.OnInflateListener
                public final void onInflate(ViewStub viewStub, View view5) {
                    int i7 = CollectionFragment.w2;
                    CollectionFragment collectionFragment = this.f48139a;
                    androidx.databinding.z zVar = (androidx.databinding.z) ((r1) collectionFragment.t1()).W.b;
                    if (zVar instanceof h2) {
                        h2 h2Var = (h2) zVar;
                        h2Var.N(225, fVar.a());
                        h2Var.J(collectionFragment);
                    }
                }
            });
            ViewStub viewStub = (ViewStub) ((r1) t1()).W.f6552a;
            if (viewStub != null) {
                viewStub.inflate();
            }
        }
        if (((k0) u1()).B5() || ((k0) u1()).v7()) {
            dagger.a aVar8 = this.C1;
            if (aVar8 == null) {
                Intrinsics.l("loyaltyStore");
                throw null;
            }
            ((in.swiggy.android.feature.loyalty.a) aVar8.get()).a();
            LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
            viewLifecycleOwner5.getClass();
            in.swiggy.android.listingkit.interfaces.k kVarI = ((k0) u1()).I();
            dagger.a aVar9 = this.U1;
            if (aVar9 == null) {
                Intrinsics.l("cartCommunicationService");
                throw null;
            }
            Object obj2 = aVar9.get();
            obj2.getClass();
            new androidx.constraintlayout.core.motion.utils.f(viewLifecycleOwner5, kVarI, (in.swiggy.android.cartkit.interfaces.a) obj2, ((k0) u1()).L2()).o(((k0) u1()).T4().b());
        }
        in.swiggy.android.feature.landing.viewmodel.k0 k0VarC5 = ((k0) u1()).c5();
        if (k0VarC5 != null) {
            kotlinx.coroutines.flow.q0 q0Var = k0VarC5.x1;
            LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
            viewLifecycleOwner6.getClass();
            new in.swiggy.dls.componentkit.basecrouton.ui.j(q0Var, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner6), getViewLifecycleOwner().getLifecycle(), new n(this, 13));
            kotlinx.coroutines.flow.q0 q0Var2 = k0VarC5.A1;
            LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
            viewLifecycleOwner7.getClass();
            new in.swiggy.dls.componentkit.basecrouton.ui.j(q0Var2, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner7), getViewLifecycleOwner().getLifecycle(), new n(this, 14));
        }
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void s() {
        ((k0) u1()).I5();
        ((k0) u1()).I7();
    }

    @Override // in.swiggy.android.bottombar.interfaces.c
    public final void v(boolean z) {
        ((k0) u1()).S7(z);
        ((k0) u1()).b8(z);
        org.jose4j.jwa.e eVar = this.c0;
        if (eVar != null) {
            eVar.C(!z);
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void w0() {
        in.swiggy.android.partialcart.y yVar;
        boolean z = true;
        if (!this.f2 && ((yVar = this.d2) == null || !yVar.d())) {
            z = false;
        }
        this.f2 = z;
        ((k0) u1()).J7();
    }

    @Override // in.swiggy.android.foodcart.partialcart.f
    public final void y0(int i2, int i3, Intent intent) {
        in.swiggy.android.partialcart.y yVar = this.d2;
        if (yVar != null) {
            yVar.h(i2, i3, intent);
        }
    }
}
