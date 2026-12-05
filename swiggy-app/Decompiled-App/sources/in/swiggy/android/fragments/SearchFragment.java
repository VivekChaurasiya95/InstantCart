package in.swiggy.android.fragments;

import android.animation.AnimatorSet;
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
import androidx.camera.core.impl.i0;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.work.impl.model.p;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.commonapp.databinding.e4;
import in.swiggy.android.commonapp.databinding.f4;
import in.swiggy.android.commonapp.databinding.g4;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dls.utils.AsyncViewStub;
import in.swiggy.android.feature.landing.croutonbanner.CartCroutonPage;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.feature.search.v;
import in.swiggy.android.foodcartcommons.fragment.ComponentCartFragment;
import in.swiggy.android.imCart.k;
import in.swiggy.android.imCart.m;
import in.swiggy.android.imCart.n;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_tooltip_kit.u;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mndutils.navigation.w4;
import in.swiggy.android.mndutils.navigation.x4;
import in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.r;
import in.swiggy.android.track.o;
import in.swiggy.android.utils.g0;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.android.view.SearchRecyclerView;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\u00062\u00020\n:\u0001\rB\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/fragments/SearchFragment;", "Lin/swiggy/android/foodcartcommons/fragment/ComponentCartFragment;", "Lin/swiggy/android/feature/search/v;", "Lin/swiggy/android/commonapp/databinding/c2;", "Ldagger/android/d;", "Lin/swiggy/android/dishkit/interfaces/a;", "", "Lin/swiggy/android/listingkit/handlers/b;", "Lin/swiggy/android/searchpagecommons/modular/a;", "Lin/swiggy/android/apputils/interfaces/b;", "Lin/swiggy/android/discovery/interfaces/i;", "<init>", "()V", "in/swiggy/android/notificationkit/processors/b", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SearchFragment extends ComponentCartFragment<v, c2> implements in.swiggy.android.dishkit.interfaces.a, in.swiggy.android.listingkit.handlers.b, in.swiggy.android.searchpagecommons.modular.a, in.swiggy.android.apputils.interfaces.b, in.swiggy.android.discovery.interfaces.i {
    public static final /* synthetic */ int y2 = 0;
    public dagger.a A1;
    public dagger.a C1;
    public dagger.a T1;
    public dagger.a U1;
    public Optional V1;
    public Optional W1;
    public dagger.a X1;
    public dagger.a Y1;
    public dagger.a Z1;
    public final io.reactivex.processors.c a2;
    public dagger.a b2;
    public dagger.a c2;
    public dagger.a d2;
    public final /* synthetic */ in.swiggy.android.feature.search.modular.a e1;
    public dagger.a e2;
    public dagger.a f2;
    public final /* synthetic */ com.google.android.gms.dynamic.d g1;
    public dagger.a g2;
    public dagger.a h2;
    public dagger.a i2;
    public dagger.a j2;
    public dagger.a k2;
    public dagger.a l2;
    public c0 m2;
    public IFeatureFlags n2;
    public final in.swiggy.android.permission.e o2;
    public dagger.a p1;
    public in.swiggy.android.fragmentservices.impl.c p2;
    public in.swiggy.android.activityservices.impl.quickOverlayAnimation.f q2;
    public in.swiggy.android.commonapp_kit.databinding.b r2;
    public final Lazy s2;
    public final Lazy t2;
    public final Lazy u2;
    public final i v2;
    public in.swiggy.android.commonapp_kit.feature.header.location.a w2;
    public dagger.a x1;
    public final i x2;
    public dagger.a y1;

    /* JADX INFO: renamed from: in.swiggy.android.fragments.SearchFragment$onViewCreated$6, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.SearchFragment$onViewCreated$6", f = "SearchFragment.kt", l = {r.ERROR_CODE_THROTTLE}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass6 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51350a;

        /* JADX INFO: renamed from: in.swiggy.android.fragments.SearchFragment$onViewCreated$6$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.SearchFragment$onViewCreated$6$1", f = "SearchFragment.kt", l = {430, 440}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f51351a;
            public final /* synthetic */ SearchFragment b;

            /* JADX INFO: renamed from: in.swiggy.android.fragments.SearchFragment$onViewCreated$6$1$1, reason: invalid class name and collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.SearchFragment$onViewCreated$6$1$1", f = "SearchFragment.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/n;", "it", "", "<anonymous>", "(Lin/swiggy/android/imCart/n;)V"}, k = 3, mv = {2, 2, 0})
            final class C00761 extends SuspendLambda implements Function2<n, kotlin.coroutines.d<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f51352a;
                public final /* synthetic */ SearchFragment b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00761(SearchFragment searchFragment, kotlin.coroutines.d dVar) {
                    super(2, dVar);
                    this.b = searchFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                    C00761 c00761 = new C00761(this.b, dVar);
                    c00761.f51352a = obj;
                    return c00761;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C00761) create((n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    n nVar = (n) this.f51352a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    l.b(obj);
                    boolean zE = Intrinsics.e(nVar, in.swiggy.android.imCart.l.f52373a);
                    SearchFragment searchFragment = this.b;
                    if (zE) {
                        ((v) searchFragment.u1()).w5();
                    } else if (Intrinsics.e(nVar, in.swiggy.android.imCart.j.f52371a)) {
                        searchFragment.L0();
                    } else if (nVar instanceof m) {
                        String str = ((m) nVar).f52390a;
                        if (!((v) searchFragment.u1()).s5() && str != null) {
                            ((v) searchFragment.u1()).u0(str);
                        }
                    } else {
                        if (!Intrinsics.e(nVar, k.f52372a)) {
                            p.j();
                            return null;
                        }
                        int i2 = SearchFragment.y2;
                        FragmentManager supportFragmentManager = searchFragment.getSupportFragmentManager();
                        Fragment fragmentFindFragmentByTag = supportFragmentManager != null ? supportFragmentManager.findFragmentByTag("LocationChangeFragment") : null;
                        if (fragmentFindFragmentByTag != null) {
                            LocationChangeFragment locationChangeFragment = fragmentFindFragmentByTag instanceof LocationChangeFragment ? (LocationChangeFragment) fragmentFindFragmentByTag : null;
                            if (locationChangeFragment != null) {
                                locationChangeFragment.dismissAllowingStateLoss();
                            }
                        }
                    }
                    return Unit.f87273a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SearchFragment searchFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = searchFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass1(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
            
                if (r6 == r0) goto L20;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f51351a;
                SearchFragment searchFragment = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        l.b(obj);
                    } else {
                        if (i2 != 2) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l.b(obj);
                    }
                    return Unit.f87273a;
                }
                l.b(obj);
                dagger.a aVar = searchFragment.d2;
                if (aVar == null) {
                    Intrinsics.l("instamartCart");
                    throw null;
                }
                j0 j0VarQ = ((y) aVar.get()).q();
                C00761 c00761 = new C00761(searchFragment, null);
                this.f51351a = 1;
                if (kotlinx.coroutines.flow.i.h(j0VarQ, c00761, this) != obj2) {
                }
                return obj2;
                this.f51351a = 2;
                int i3 = SearchFragment.y2;
                Object objH = kotlinx.coroutines.flow.i.h(in.swiggy.android.vegmode.e.f68135d, new SearchFragment$subscribeToVegToggleStatus$2(searchFragment, null), this);
                if (objH != obj2) {
                    objH = Unit.f87273a;
                }
            }
        }

        public AnonymousClass6(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return SearchFragment.this.new AnonymousClass6(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f51350a;
            if (i2 == 0) {
                l.b(obj);
                Lifecycle.State state = Lifecycle.State.RESUMED;
                SearchFragment searchFragment = SearchFragment.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(searchFragment, null);
                this.f51350a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(searchFragment, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.fragments.SearchFragment$onViewCreated$7, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.SearchFragment$onViewCreated$7", f = "SearchFragment.kt", l = {459}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass7 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51353a;

        /* JADX INFO: renamed from: in.swiggy.android.fragments.SearchFragment$onViewCreated$7$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.SearchFragment$onViewCreated$7$1", f = "SearchFragment.kt", l = {460}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f51354a;
            public final /* synthetic */ SearchFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SearchFragment searchFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = searchFragment;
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
                int i2 = this.f51354a;
                if (i2 == 0) {
                    l.b(obj);
                    SearchFragment searchFragment = this.b;
                    kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) ((v) searchFragment.u1()).N3.getF87262a();
                    FragmentManager childFragmentManager = searchFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f51354a = 1;
                    if (searchFragment.g1.w(gVar, childFragmentManager, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
        }

        public AnonymousClass7(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return SearchFragment.this.new AnonymousClass7(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass7) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f51353a;
            if (i2 == 0) {
                l.b(obj);
                Lifecycle.State state = Lifecycle.State.RESUMED;
                SearchFragment searchFragment = SearchFragment.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(searchFragment, null);
                this.f51353a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(searchFragment, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.fragments.SearchFragment$onViewCreated$8, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.SearchFragment$onViewCreated$8", f = "SearchFragment.kt", l = {468}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass8 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51355a;

        /* JADX INFO: renamed from: in.swiggy.android.fragments.SearchFragment$onViewCreated$8$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.SearchFragment$onViewCreated$8$1", f = "SearchFragment.kt", l = {469}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f51356a;
            public final /* synthetic */ SearchFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SearchFragment searchFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = searchFragment;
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
                int i2 = this.f51356a;
                if (i2 == 0) {
                    l.b(obj);
                    SearchFragment searchFragment = this.b;
                    kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) ((v) searchFragment.u1()).O3.getF87262a();
                    FragmentManager childFragmentManager = searchFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f51356a = 1;
                    if (searchFragment.g1.y(gVar, childFragmentManager, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
        }

        public AnonymousClass8(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return SearchFragment.this.new AnonymousClass8(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass8) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f51355a;
            if (i2 == 0) {
                l.b(obj);
                SearchFragment searchFragment = SearchFragment.this;
                LifecycleOwner viewLifecycleOwner = searchFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(searchFragment, null);
                this.f51355a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.fragments.SearchFragment$onViewCreated$9, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.SearchFragment$onViewCreated$9", f = "SearchFragment.kt", l = {477}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass9 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51357a;

        /* JADX INFO: renamed from: in.swiggy.android.fragments.SearchFragment$onViewCreated$9$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.SearchFragment$onViewCreated$9$1", f = "SearchFragment.kt", l = {478}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f51358a;
            public final /* synthetic */ SearchFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SearchFragment searchFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = searchFragment;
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
                int i2 = this.f51358a;
                if (i2 == 0) {
                    l.b(obj);
                    SearchFragment searchFragment = this.b;
                    kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) ((v) searchFragment.u1()).P3.getF87262a();
                    FragmentManager childFragmentManager = searchFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f51358a = 1;
                    if (searchFragment.g1.x(gVar, childFragmentManager, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
        }

        public AnonymousClass9(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return SearchFragment.this.new AnonymousClass9(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass9) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f51357a;
            if (i2 == 0) {
                l.b(obj);
                SearchFragment searchFragment = SearchFragment.this;
                LifecycleOwner viewLifecycleOwner = searchFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(searchFragment, null);
                this.f51357a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    public SearchFragment() {
        super(in.swiggy.android.commonapp.i.fragment_search, q.a(v.class));
        this.e1 = new in.swiggy.android.feature.search.modular.a();
        this.g1 = new com.google.android.gms.dynamic.d((byte) 0, 26);
        this.a2 = new io.reactivex.processors.c();
        this.o2 = new in.swiggy.android.permission.e(this, z.c("android.permission.POST_NOTIFICATIONS"));
        this.s2 = LazyKt.lazy(new h(this, 0));
        this.t2 = LazyKt.lazy(new h(this, 2));
        this.u2 = LazyKt.lazy(new h(this, 3));
        this.v2 = new i(this, 5);
        this.x2 = new i(this, 6);
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment
    public final String B1() {
        return a1();
    }

    public final dagger.a D1() {
        dagger.a aVar = this.C1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final MatchHourFloatyView E1() {
        androidx.databinding.z zVar = (androidx.databinding.z) ((c2) t1()).C1.b;
        in.swiggy.android.foodcommons.databinding.h hVar = zVar instanceof in.swiggy.android.foodcommons.databinding.h ? (in.swiggy.android.foodcommons.databinding.h) zVar : null;
        View view = hVar != null ? hVar.f10142e : null;
        if (view instanceof MatchHourFloatyView) {
            return (MatchHourFloatyView) view;
        }
        return null;
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final void F(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        function0.getClass();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager != null) {
            int i2 = MenuItemDetailsBottomSheetV4Fragment.j2;
            MenuItem menuItem = listingMenuItem.getMenuItem();
            in.swiggy.android.cartkit.interfaces.a aVarC1 = C1();
            dagger.a aVar = this.T1;
            if (aVar == null) {
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            }
            ((in.swiggy.android.differentialapps.b) aVar.get()).getClass();
            MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4FragmentM = in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, analyticsData, aVarC1, true, map, requestContextMetadata, function0, null, null, null, analyticsData2, z, null, null, 236928);
            dagger.a aVar2 = this.A1;
            if (aVar2 == null) {
                Intrinsics.l("injectService");
                throw null;
            }
            ((in.swiggy.android.mvvm.e) aVar2.get()).f57536a.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.M(menuItemDetailsBottomSheetV4FragmentM, supportFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
        }
    }

    public final boolean F1() {
        View view;
        LifecycleOwner lifecycleOwnerFindFragmentByTag;
        if (!((v) u1()).c5().R2.i()) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (supportFragmentManager == null || supportFragmentManager.findFragmentByTag("ImProductDescriptionFra") == null) {
                FragmentManager supportFragmentManager2 = getSupportFragmentManager();
                if (supportFragmentManager2 == null || (lifecycleOwnerFindFragmentByTag = supportFragmentManager2.findFragmentByTag("RestaurantListingFragme")) == null) {
                    if (((c2) t1()).T1.getVisibility() == 0) {
                        ((in.swiggy.android.fragmentservices.impl.l) ((v) u1()).D).M();
                        return true;
                    }
                    if (((c2) t1()).C.getVisibility() == 0) {
                        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) ((v) u1()).D;
                        z2 z2Var = lVar.f51575f;
                        if (z2Var != null && (view = (View) z2Var.f40679g) != null) {
                            view.setVisibility(8);
                        }
                        lVar.D.invoke();
                        return true;
                    }
                    FrameLayout frameLayout = ((c2) t1()).v2;
                    frameLayout.getClass();
                    if (frameLayout.getVisibility() == 0) {
                        IFeatureFlags iFeatureFlags = this.n2;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        dagger.a aVar = this.y1;
                        if (aVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        boolean zJ1 = false;
                        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_im_modular_search"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                        boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) ((in.swiggy.android.repositories.interfaces.b) obj)).b("search_modular_config", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
                        if (zO && zEquals) {
                            in.swiggy.android.feature.search.modular.a aVar2 = this.e1;
                            if (aVar2.f50456f) {
                                aVar2.f50456f = false;
                                aVar2.f50457g = true;
                            } else {
                                LynxFragment lynxFragment = aVar2.f50452a;
                                if (lynxFragment != null) {
                                    zJ1 = lynxFragment.J1();
                                }
                            }
                            if (!zJ1) {
                                return ((v) u1()).l5();
                            }
                        }
                    }
                    return ((v) u1()).l5();
                }
                in.swiggy.android.commonsui.ui.arch.f fVar = lifecycleOwnerFindFragmentByTag instanceof in.swiggy.android.commonsui.ui.arch.f ? (in.swiggy.android.commonsui.ui.arch.f) lifecycleOwnerFindFragmentByTag : null;
                Boolean boolValueOf = fVar != null ? Boolean.valueOf(fVar.m()) : null;
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.e(boolValueOf, bool)) {
                    FragmentManager supportFragmentManager3 = getSupportFragmentManager();
                    if (supportFragmentManager3 != null) {
                        supportFragmentManager3.popBackStack();
                    }
                    this.a2.onNext(bool);
                    return true;
                }
            } else {
                FragmentManager supportFragmentManager4 = getSupportFragmentManager();
                if (supportFragmentManager4 != null) {
                    supportFragmentManager4.popBackStack();
                    return true;
                }
            }
        }
        return true;
    }

    public final void H1() {
        Object obj = ((v) u1()).G.get();
        obj.getClass();
        h1 h1Var = (h1) obj;
        AsyncViewStub asyncViewStub = ((c2) t1()).y1;
        asyncViewStub.getClass();
        asyncViewStub.a(new i0(10, this, asyncViewStub.getLayoutParams(), h1Var));
        h1Var.k(true);
    }

    public final void I1() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new SearchFragment$listenCouponLessOffers$1(this, null), 3);
    }

    public final void J1(int i2) {
        ViewGroup.LayoutParams layoutParams = ((c2) t1()).x.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, i2, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            ((c2) t1()).x.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void L0() {
        in.swiggy.android.feature.search.instamart.f fVar = ((v) u1()).V;
        boolean zE = Intrinsics.e(fVar != null ? Boolean.valueOf(fVar.d()) : null, Boolean.TRUE);
        boolean z = ((v) u1()).c5().q2.p() instanceof o0;
        if (zE || !z) {
            return;
        }
        v vVar = (v) u1();
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) vVar.J.get();
        IInstamartCartOperationsService iInstamartCartOperationsService = vVar.X;
        if (iInstamartCartOperationsService == null) {
            Intrinsics.l("instamartCartOperationsService");
            throw null;
        }
        aVar.a(aVar.f(9999, "explore", "impression-clear-IM-cart", "-", iInstamartCartOperationsService.getInstamartCartStoreId()));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager == null || supportFragmentManager.findFragmentByTag("LocationChangeFragment") != null) {
            return;
        }
        dagger.a aVar2 = this.i2;
        if (aVar2 == null) {
            Intrinsics.l("newRelic");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) obj;
        dagger.a aVar3 = this.k2;
        if (aVar3 == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        Object obj2 = aVar3.get();
        obj2.getClass();
        in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) obj2;
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) v1()).a();
        dagger.a aVar5 = this.e2;
        if (aVar5 == null) {
            Intrinsics.l("pageSkeletonDataManager");
            throw null;
        }
        int i2 = 1;
        LocationChangeFragment locationChangeFragmentS = in.swiggy.android.commonapp.navigator.d.s(bVar, aVar4, appTypeA, null, "search_result", ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar5.get())).u(), ((v) u1()).E4() == SearchEntryPoint.INSTAMART, 136);
        locationChangeFragmentS.setStyle(0, o.FullScreenDialogStyle);
        locationChangeFragmentS.W = new h(this, i2);
        locationChangeFragmentS.V = new in.swiggy.android.feature.home.b(21, this, locationChangeFragmentS);
        in.swiggy.android.dodineoutwidgets.di.a.M(locationChangeFragmentS, supportFragmentManager, "LocationChangeFragment", false);
    }

    public final boolean L1() {
        dagger.a aVar = this.l2;
        if (aVar == null) {
            Intrinsics.l(LogSubCategory.Action.USER);
            throw null;
        }
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar.get())).T();
        IFeatureFlags iFeatureFlags = this.n2;
        if (iFeatureFlags != null) {
            return zT && com.facebook.appevents.j.O(iFeatureFlags.getValue("android_instamart_wishlist_tooltip_enabled"), com.facebook.appevents.j.O("true", false));
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final Function1 L2() {
        return this.v2;
    }

    @Override // in.swiggy.android.searchpagecommons.modular.a
    public final void S() {
        this.e1.S();
    }

    @Override // in.swiggy.android.apputils.interfaces.b
    public final String a1() {
        return ((in.swiggy.android.searchcommons.f) ((v) u1()).X4().get()).j();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return a1();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        dagger.a aVar = this.Y1;
        if (aVar == null) {
            Intrinsics.l("dashLynxData");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.swiggylynx.lynxdata.c cVar = (in.swiggy.android.swiggylynx.lynxdata.c) obj;
        Integer numValueOf = Integer.valueOf(in.swiggy.android.swiggylynx.e.webContainer);
        in.swiggy.android.feature.search.modular.a aVar2 = this.e1;
        aVar2.getClass();
        fragmentActivityRequireActivity.getClass();
        cVar.getClass();
        aVar2.b = fragmentActivityRequireActivity;
        aVar2.f50454d = supportFragmentManager;
        aVar2.f50455e = numValueOf;
        aVar2.f50453c = cVar;
        ((v) u1()).l4(getArguments());
        dagger.a aVar3 = this.X1;
        if (aVar3 == null) {
            Intrinsics.l("searchControllerComponentServiceMembersInjector");
            throw null;
        }
        dagger.b bVar = (dagger.b) aVar3.get();
        in.swiggy.android.searchpagecommons.interfaces.a aVar4 = ((v) u1()).D;
        aVar4.getClass();
        bVar.injectMembers((in.swiggy.android.fragmentservices.impl.l) aVar4);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iB;
        layoutInflater.getClass();
        in.swiggy.android.searchutils.a aVar = SearchEntryPoint.Companion;
        String str = ((v) u1()).t3;
        aVar.getClass();
        SearchEntryPoint searchEntryPointA = in.swiggy.android.searchutils.a.a(str);
        dagger.a aVar2 = ((v) u1()).g2;
        if (aVar2 == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        in.swiggy.android.apputils.d0 d0Var = (in.swiggy.android.apputils.d0) obj;
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) v1()).a();
        searchEntryPointA.getClass();
        appTypeA.getClass();
        if (searchEntryPointA == SearchEntryPoint.INSTAMART || com.bumptech.glide.d.c0(appTypeA)) {
            iB = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else if (searchEntryPointA == SearchEntryPoint.DINEOUT || com.bumptech.glide.d.Z(appTypeA)) {
            iB = d0Var.b();
        } else if (searchEntryPointA == SearchEntryPoint.EVENTS) {
            iB = d0Var.e(null, searchEntryPointA, "DO-Event-presearch") == ThemeType.DARK ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        } else {
            iB = com.bumptech.glide.d.h0(appTypeA) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), iB));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        in.swiggy.android.foodcartcommons.services.b bVar = this.c1;
        if (bVar != null) {
            bVar.y();
        }
        this.c1 = null;
        dagger.a aVar = this.j2;
        if (aVar == null) {
            Intrinsics.l("exoPlayerProvider");
            throw null;
        }
        ((in.swiggy.android.commonsui.exoplayerpool.c) aVar.get()).a();
        super.onDestroy();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ObservableBoolean observableBoolean;
        ((v) u1()).c5().o3 = null;
        in.swiggy.android.fragmentservices.impl.c cVar = this.p2;
        if (cVar != null) {
            ValueAnimator valueAnimator = cVar.b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            AnimatorSet animatorSet = cVar.f51550c;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = cVar.f51551d;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            cVar.f51552e = null;
        }
        in.swiggy.android.searchpagecommons.interfaces.a aVar = ((v) u1()).D;
        if (aVar == null) {
            aVar = null;
        }
        if (aVar != null) {
            in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) aVar;
            in.swiggy.android.fragmentservices.impl.j jVar = lVar.B;
            if (jVar != null && (observableBoolean = lVar.C) != null) {
                observableBoolean.y3(jVar);
            }
            lVar.B = null;
            lVar.C = null;
        }
        in.swiggy.android.activityservices.impl.quickOverlayAnimation.f fVar = this.q2;
        if (fVar != null) {
            ((c2) t1()).d2.l(fVar);
        }
        this.q2 = null;
        MatchHourFloatyView matchHourFloatyViewE1 = E1();
        if (matchHourFloatyViewE1 != null) {
            matchHourFloatyViewE1.o();
        }
        ((c2) t1()).k2.setAdapter(null);
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((c2) t1()).A1.setIsInForeground(false);
        ((c2) t1()).D.setIsInForeground(false);
        MatchHourFloatyView matchHourFloatyViewE1 = E1();
        if (matchHourFloatyViewE1 != null) {
            matchHourFloatyViewE1.q();
        }
        v vVar = (v) u1();
        vVar.p0 = false;
        vVar.c5().R2.a0(null, false);
        in.swiggy.android.feature.landing.croutonbanner.b bVar = vVar.Y;
        if (bVar == null) {
            Intrinsics.l("cartCroutonBannerUseCase");
            throw null;
        }
        bVar.c(CartCroutonPage.SEARCH, vVar);
        vVar.O4().t();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((v) u1()).c5().R2.W();
        dagger.a aVar = this.j2;
        if (aVar == null) {
            Intrinsics.l("exoPlayerProvider");
            throw null;
        }
        ((in.swiggy.android.commonsui.exoplayerpool.c) aVar.get()).d();
        ((c2) t1()).D.setIsInForeground(true);
        ((c2) t1()).A1.setIsInForeground(true);
        dagger.a aVar2 = this.x1;
        if (aVar2 == null) {
            Intrinsics.l("dineoutFavService");
            throw null;
        }
        ((in.swiggy.android.mxn.feature.dineout.viewModels.services.c) aVar2.get()).a();
        ((v) u1()).v5();
        v vVar = (v) u1();
        vVar.p0 = true;
        k0 k0Var = vVar.c5().R2;
        in.swiggy.android.feature.landing.croutonbanner.c cVar = vVar.c0;
        k0Var.a0(cVar.f49260a, cVar.b);
        in.swiggy.android.feature.landing.croutonbanner.b bVar = vVar.Y;
        if (bVar == null) {
            Intrinsics.l("cartCroutonBannerUseCase");
            throw null;
        }
        bVar.b(CartCroutonPage.SEARCH, vVar.c0, null, vVar);
        vVar.O4().k();
        MatchHourFloatyView matchHourFloatyViewE1 = E1();
        if (matchHourFloatyViewE1 != null) {
            matchHourFloatyViewE1.r();
        }
        in.swiggy.matchhours.viewmodel.b bVarO4 = ((v) u1()).O4();
        MatchHourFloatyView matchHourFloatyViewE2 = E1();
        bVarO4.p(matchHourFloatyViewE2 != null && matchHourFloatyViewE2.getVisibility() == 0);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ((v) u1()).A5(true);
        dagger.a aVar = this.j2;
        if (aVar != null) {
            ((in.swiggy.android.commonsui.exoplayerpool.c) aVar.get()).b();
        } else {
            Intrinsics.l("exoPlayerProvider");
            throw null;
        }
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment, in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Object obj;
        SearchQueryHintLayout searchQueryHintLayout;
        ObservableBoolean observableBoolean;
        in.swiggy.android.commonsui.rv.c cVarD;
        view.getClass();
        super.onViewCreated(view, bundle);
        ((v) u1()).c5().o3 = new h(this, 4);
        in.swiggy.android.searchpagecommons.interfaces.a aVar = ((v) u1()).D;
        SearchRecyclerView searchRecyclerView = ((c2) t1()).k2;
        if (((v) u1()).s5()) {
            androidx.databinding.z zVar = (androidx.databinding.z) ((c2) t1()).j2.y.b;
            zVar.getClass();
            obj = ((g4) zVar).z;
            obj.getClass();
        } else {
            c0 c0Var = this.m2;
            if (c0Var == null) {
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
            }
            if (c0Var.c()) {
                androidx.databinding.z zVar2 = (androidx.databinding.z) ((c2) t1()).j2.x.b;
                zVar2.getClass();
                obj = ((f4) zVar2).A;
                obj.getClass();
            } else {
                androidx.databinding.z zVar3 = (androidx.databinding.z) ((c2) t1()).j2.w.b;
                zVar3.getClass();
                obj = ((e4) zVar3).A;
                obj.getClass();
            }
        }
        FrameLayout frameLayout = ((c2) t1()).U1;
        View view2 = ((c2) t1()).T1;
        LinearLayout linearLayout = ((c2) t1()).V1.x;
        if (((v) u1()).s5()) {
            androidx.databinding.z zVar4 = (androidx.databinding.z) ((c2) t1()).j2.y.b;
            zVar4.getClass();
            searchQueryHintLayout = ((g4) zVar4).E;
        } else {
            c0 c0Var2 = this.m2;
            if (c0Var2 == null) {
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
            }
            if (c0Var2.c()) {
                androidx.databinding.z zVar5 = (androidx.databinding.z) ((c2) t1()).j2.x.b;
                zVar5.getClass();
                searchQueryHintLayout = ((f4) zVar5).E;
            } else {
                androidx.databinding.z zVar6 = (androidx.databinding.z) ((c2) t1()).j2.w.b;
                zVar6.getClass();
                searchQueryHintLayout = ((e4) zVar6).E;
            }
        }
        View view3 = ((c2) t1()).C;
        LinearLayout linearLayout2 = ((c2) t1()).i2;
        View view4 = ((c2) t1()).g2.f10142e;
        View view5 = ((c2) t1()).p1.f10142e;
        DLSLottieAnimationView dLSLottieAnimationView = ((c2) t1()).A1;
        ViewStub viewStub = (ViewStub) ((c2) t1()).c0.f6552a;
        ViewStub viewStub2 = (ViewStub) ((c2) t1()).M.f6552a;
        FrameLayout frameLayout2 = ((c2) t1()).z;
        frameLayout2.getClass();
        in.swiggy.android.feature.logout.a.c(frameLayout2);
        z2 z2Var = new z2();
        z2Var.f40674a = searchRecyclerView;
        z2Var.b = obj;
        z2Var.f40675c = frameLayout;
        z2Var.f40676d = view2;
        z2Var.f40677e = linearLayout;
        z2Var.f40678f = searchQueryHintLayout;
        z2Var.f40679g = view3;
        z2Var.f40680h = linearLayout2;
        z2Var.f40681i = view4;
        z2Var.f40682j = view5;
        z2Var.f40683k = dLSLottieAnimationView;
        z2Var.f40684l = viewStub;
        z2Var.f40685m = viewStub2;
        z2Var.n = frameLayout2;
        z2Var.o = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(z2Var, 26));
        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) aVar;
        lVar.getClass();
        lVar.f51575f = z2Var;
        lVar.w = null;
        LayoutInflater.Factory activity = getActivity();
        in.swiggy.android.commonsui.interfaces.a aVar2 = activity instanceof in.swiggy.android.commonsui.interfaces.a ? (in.swiggy.android.commonsui.interfaces.a) activity : null;
        if (aVar2 != null && (cVarD = aVar2.D()) != null) {
            SearchRecyclerView searchRecyclerView2 = ((c2) t1()).k2;
            searchRecyclerView2.getClass();
            cVarD.f(searchRecyclerView2, (BusinessLine) ((v) u1()).G3.getF87262a());
        }
        in.swiggy.android.searchpagecommons.interfaces.a aVar3 = ((v) u1()).D;
        ObservableBoolean observableBoolean2 = ((v) u1()).c5().R2.k2;
        in.swiggy.android.fragmentservices.impl.l lVar2 = (in.swiggy.android.fragmentservices.impl.l) aVar3;
        lVar2.getClass();
        observableBoolean2.getClass();
        in.swiggy.android.fragmentservices.impl.j jVar = lVar2.B;
        if (jVar != null && (observableBoolean = lVar2.C) != null) {
            observableBoolean.y3(jVar);
        }
        lVar2.B = null;
        lVar2.C = null;
        in.swiggy.android.fragmentservices.impl.j jVar2 = new in.swiggy.android.fragmentservices.impl.j(observableBoolean2, lVar2, lVar2.I().n(in.swiggy.android.commonsui.ui.g.dimen_16dp), lVar2.I().n(in.swiggy.android.commonsui.ui.g.dimen_94dp));
        observableBoolean2.z(jVar2);
        lVar2.B = jVar2;
        lVar2.C = observableBoolean2;
        int i2 = 7;
        if (((Boolean) ((v) u1()).M3.getF87262a()).booleanValue()) {
            Object obj2 = ((v) u1()).N.get();
            obj2.getClass();
            in.swiggy.android.discovery.gifting.f fVar = (in.swiggy.android.discovery.gifting.f) obj2;
            ((c2) t1()).c0.o(new in.swiggy.android.clusterwidget.e(i2, this, fVar));
            in.swiggy.android.discovery.gifting.f.g(fVar);
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        Object obj3 = ((v) u1()).w4().get();
        obj3.getClass();
        androidx.constraintlayout.core.motion.utils.f fVar2 = new androidx.constraintlayout.core.motion.utils.f(null, viewLifecycleOwner, (in.swiggy.android.listingkit.interfaces.k) obj3, C1(), this.x2, null, null, null, null);
        dagger.a aVar4 = ((v) u1()).U1;
        if (aVar4 == null) {
            Intrinsics.l("dishClickNavigationService");
            throw null;
        }
        fVar2.o(((in.swiggy.android.dish.impl.a) aVar4.get()).b);
        dagger.a aVar5 = this.f2;
        if (aVar5 == null) {
            Intrinsics.l("discoveryNavigatorService");
            throw null;
        }
        Object obj4 = aVar5.get();
        obj4.getClass();
        x4 x4Var = (x4) obj4;
        dagger.a aVar6 = this.g2;
        if (aVar6 == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        Object obj5 = aVar6.get();
        obj5.getClass();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        w4 w4Var = new w4(x4Var, (in.swiggy.android.discovery.services.a) obj5, viewLifecycleOwner2, null);
        w4Var.e(((v) u1()).H2);
        dagger.a aVar7 = this.h2;
        if (aVar7 == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        w4Var.d(((in.swiggy.android.mndutils.interfaces.p) aVar7.get()).f());
        ((v) u1()).B2.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new i(this, 8)));
        ContextualTriggerView contextualTriggerView = ((c2) t1()).D;
        contextualTriggerView.getClass();
        SearchRecyclerView searchRecyclerView3 = ((c2) t1()).k2;
        searchRecyclerView3.getClass();
        View view6 = ((c2) t1()).g2.f10142e;
        dagger.a aVar8 = this.b2;
        if (aVar8 == null) {
            Intrinsics.l("deeplinkHandler");
            throw null;
        }
        Object obj6 = aVar8.get();
        obj6.getClass();
        in.swiggy.android.deeplink.c cVar = (in.swiggy.android.deeplink.c) obj6;
        MutableLiveData mutableLiveDataG = ((in.swiggy.android.contextualtriggerkit.interfaces.a) ((v) u1()).y4().get()).g();
        dagger.a aVar9 = ((v) u1()).Y1;
        if (aVar9 == null) {
            Intrinsics.l("contextualTriggerMarginManager");
            throw null;
        }
        in.swiggy.android.instamart_widgets.di.a.O(this, contextualTriggerView, searchRecyclerView3, view6, cVar, mutableLiveDataG, ((in.swiggy.android.discovery.contextualtrigger.triggers.d) aVar9.get()).f41726k);
        ContextualTriggerView contextualTriggerView2 = ((c2) t1()).D;
        SearchRecyclerView searchRecyclerView4 = ((c2) t1()).k2;
        searchRecyclerView4.getClass();
        contextualTriggerView2.setupWithRecyclerView(searchRecyclerView4);
        dagger.a aVar10 = this.c2;
        if (aVar10 == null) {
            Intrinsics.l("hasFoodOrder");
            throw null;
        }
        ((in.swiggy.android.discovery.contextualtrigger.triggers.l) aVar10.get()).f41757d.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(26, new i(this, i2)));
        DLSLottieAnimationView dLSLottieAnimationView2 = ((c2) t1()).d2;
        dLSLottieAnimationView2.getClass();
        this.q2 = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.i(dLSLottieAnimationView2, new h(this, 5));
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
        dagger.a aVar11 = this.p1;
        if (aVar11 == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        Set<String> stringSet = ((SharedPreferences) aVar11.get()).getStringSet("search_filter_tooltip_asset_ids", null);
        if (stringSet == null) {
            stringSet = EmptySet.f87282a;
        }
        List listE0 = CollectionsKt.E0(stringSet);
        if (!listE0.isEmpty()) {
            Context context = getF30397e();
            dagger.a aVar12 = this.p1;
            if (aVar12 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            Object obj7 = aVar12.get();
            obj7.getClass();
            u.t(context, (SharedPreferences) obj7, listE0);
            u.d();
        }
        int i3 = 3;
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass6(null), 3);
        int i4 = 1;
        if (((v) u1()).s5()) {
            boolean z = false;
            ((v) u1()).A5(false);
            v vVar = (v) u1();
            if (in.swiggy.android.restaurantlistingpage.repeatitems.e.b) {
                vVar.getClass();
            } else {
                Bundle bundle2 = vVar.f57508a;
                if (bundle2 != null && bundle2.getInt("yPosition", -1) == -1) {
                    z = true;
                }
                if (((Boolean) vVar.q3.getF87262a()).booleanValue() && !z) {
                    if (!isRemoving() && !isDetached()) {
                        in.swiggy.android.fragmentservices.impl.c cVar2 = new in.swiggy.android.fragmentservices.impl.c(this);
                        this.p2 = cVar2;
                        cVar2.b();
                    }
                }
            }
            H1();
            I1();
        }
        int i5 = 2;
        if (!((v) u1()).s5()) {
            ((v) u1()).T4().f63675h.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(26, new i(this, i3)));
            FrameLayout frameLayout3 = ((c2) t1()).x1;
            frameLayout3.getClass();
            in.swiggy.android.feature.logout.a.c(frameLayout3);
            View view7 = ((c2) t1()).O.f10142e;
            view7.getClass();
            in.swiggy.android.feature.logout.a.c(view7);
            View view8 = ((c2) t1()).s2.f10142e;
            view8.getClass();
            in.swiggy.android.feature.logout.a.c(view8);
            k0 k0Var = ((v) u1()).c5().R2;
            q0 q0Var = k0Var.x1;
            LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
            viewLifecycleOwner3.getClass();
            new in.swiggy.dls.componentkit.basecrouton.ui.j(q0Var, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), getViewLifecycleOwner().getLifecycle(), new i(this, i4));
            q0 q0Var2 = k0Var.A1;
            LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
            viewLifecycleOwner4.getClass();
            new in.swiggy.dls.componentkit.basecrouton.ui.j(q0Var2, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner4), getViewLifecycleOwner().getLifecycle(), new i(this, i5));
        }
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass7(null), 3);
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        viewLifecycleOwner5.getClass();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner5), null, null, new AnonymousClass8(null), 3);
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        viewLifecycleOwner6.getClass();
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner6), null, null, new AnonymousClass9(null), 3);
        dagger.a aVar13 = ((v) u1()).g2;
        if (aVar13 == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        Object obj8 = aVar13.get();
        obj8.getClass();
        boolean zW = s.w(in.swiggy.android.apputils.d0.f((in.swiggy.android.apputils.d0) obj8, ((in.swiggy.android.searchcommons.f) ((v) u1()).X4().get()).j(), null, ((v) u1()).E4(), 2));
        LayoutInflater.Factory activity2 = getActivity();
        g0 g0Var = activity2 instanceof g0 ? (g0) activity2 : null;
        if (g0Var != null) {
            g0Var.a(((v) u1()).q4(in.swiggy.android.dls.f.colorBackgroundPrimary), zW);
        }
        ((c2) t1()).t2.setMargin(((v) u1()).X3);
        ((c2) t1()).t2.requestLayout();
        ((c2) t1()).C1.o(new in.swiggy.android.discovery.fragmentcallback.a(this, i3));
    }

    @Override // in.swiggy.android.searchpagecommons.modular.a
    public final boolean t0() {
        return this.e1.t0();
    }

    @Override // in.swiggy.android.searchpagecommons.modular.a
    public final void u() {
        this.e1.u();
    }

    @Override // in.swiggy.android.searchpagecommons.modular.a
    public final boolean z0(String str, String str2, Function1 function1) {
        function1.getClass();
        return this.e1.z0(str, str2, function1);
    }
}
