package in.swiggy.android.mvvm.home.services;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.commonapp.databinding.n5;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.views.EdgeFadedRevealLayout;
import in.swiggy.android.mndutils.enums.L1BottomBarState;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.splashrevamped.view.AggregatedSkeletonTilesShimmerView;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public ValueAnimator A;
    public int B;
    public final Lazy C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HomeActivity f57658a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f57659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f57660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f57661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f57662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f57663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f57664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.a f57665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.a f57666j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.splashcommon.b f57667k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.a f57668l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f57669m;
    public View n;
    public n5 o;
    public final Lazy p;
    public final in.swiggy.dls.componentkit.tabs.b q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public d v;
    public boolean w;
    public Function1 x;
    public byte y;
    public byte z;

    public j(HomeActivity homeActivity, dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5, dagger.a aVar6, dagger.a aVar7, dagger.a aVar8, dagger.a aVar9, in.swiggy.android.splashcommon.b bVar, dagger.a aVar10) {
        homeActivity.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        aVar6.getClass();
        aVar7.getClass();
        aVar8.getClass();
        aVar9.getClass();
        bVar.getClass();
        aVar10.getClass();
        this.f57658a = homeActivity;
        this.b = aVar;
        this.f57659c = aVar2;
        this.f57660d = aVar3;
        this.f57661e = aVar4;
        this.f57662f = aVar5;
        this.f57663g = aVar6;
        this.f57664h = aVar7;
        this.f57665i = aVar8;
        this.f57666j = aVar9;
        this.f57667k = bVar;
        this.f57668l = aVar10;
        final int i2 = 1;
        this.f57669m = true;
        final int i3 = 0;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.home.services.c
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        return jVar.f57658a.w1();
                    case 1:
                        Object obj = jVar.f57660d.get();
                        obj.getClass();
                        return (in.swiggy.android.apputils.bottombar.d) obj;
                    case 2:
                        in.swiggy.android.commonapp.databinding.f fVarF = jVar.f();
                        HomeActivity homeActivity2 = jVar.f57658a;
                        return new in.swiggy.android.feature.dbbpopup.provider.g(fVarF, homeActivity2.u1(), homeActivity2.v1());
                    case 3:
                        androidx.compose.runtime.internal.b bVar2 = jVar.f().F;
                        bVar2.getClass();
                        HomeActivity homeActivity3 = jVar.f57658a;
                        w wVarV1 = homeActivity3.v1();
                        Object obj2 = jVar.f57663g.get();
                        obj2.getClass();
                        Object obj3 = jVar.f57664h.get();
                        obj3.getClass();
                        return new in.swiggy.android.crosspollination.feature.bottommediasheet.g(bVar2, wVarV1, (in.swiggy.android.overlay.handler.b) obj2, (in.swiggy.android.cappingsdk.b) obj3, ViewModelKt.getViewModelScope(homeActivity3.v1()));
                    case 4:
                        j jVar2 = this.b;
                        ViewPager2 viewPager2 = jVar2.f().P;
                        viewPager2.getClass();
                        dagger.a aVarU1 = jVar2.f57658a.u1();
                        Object obj4 = jVar2.f57662f.get();
                        obj4.getClass();
                        in.swiggy.android.discovery.dynamicbottombar.d dVar = (in.swiggy.android.discovery.dynamicbottombar.d) obj4;
                        Object obj5 = jVar2.f57661e.get();
                        obj5.getClass();
                        in.swiggy.android.deeplink.interfaces.a aVar11 = (in.swiggy.android.deeplink.interfaces.a) obj5;
                        Object obj6 = jVar2.f57665i.get();
                        obj6.getClass();
                        return new in.swiggy.android.discovery.dynamicbottombar.c(viewPager2, jVar2, aVarU1, dVar, aVar11, (in.swiggy.android.deeplink.interfaces.b) obj6);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) jVar.f57668l.get(), "disable_fragment_added_check_for_home_activity_binding_service", false);
                }
            }
        });
        this.q = new in.swiggy.dls.componentkit.tabs.b(800L);
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.home.services.c
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        return jVar.f57658a.w1();
                    case 1:
                        Object obj = jVar.f57660d.get();
                        obj.getClass();
                        return (in.swiggy.android.apputils.bottombar.d) obj;
                    case 2:
                        in.swiggy.android.commonapp.databinding.f fVarF = jVar.f();
                        HomeActivity homeActivity2 = jVar.f57658a;
                        return new in.swiggy.android.feature.dbbpopup.provider.g(fVarF, homeActivity2.u1(), homeActivity2.v1());
                    case 3:
                        androidx.compose.runtime.internal.b bVar2 = jVar.f().F;
                        bVar2.getClass();
                        HomeActivity homeActivity3 = jVar.f57658a;
                        w wVarV1 = homeActivity3.v1();
                        Object obj2 = jVar.f57663g.get();
                        obj2.getClass();
                        Object obj3 = jVar.f57664h.get();
                        obj3.getClass();
                        return new in.swiggy.android.crosspollination.feature.bottommediasheet.g(bVar2, wVarV1, (in.swiggy.android.overlay.handler.b) obj2, (in.swiggy.android.cappingsdk.b) obj3, ViewModelKt.getViewModelScope(homeActivity3.v1()));
                    case 4:
                        j jVar2 = this.b;
                        ViewPager2 viewPager2 = jVar2.f().P;
                        viewPager2.getClass();
                        dagger.a aVarU1 = jVar2.f57658a.u1();
                        Object obj4 = jVar2.f57662f.get();
                        obj4.getClass();
                        in.swiggy.android.discovery.dynamicbottombar.d dVar = (in.swiggy.android.discovery.dynamicbottombar.d) obj4;
                        Object obj5 = jVar2.f57661e.get();
                        obj5.getClass();
                        in.swiggy.android.deeplink.interfaces.a aVar11 = (in.swiggy.android.deeplink.interfaces.a) obj5;
                        Object obj6 = jVar2.f57665i.get();
                        obj6.getClass();
                        return new in.swiggy.android.discovery.dynamicbottombar.c(viewPager2, jVar2, aVarU1, dVar, aVar11, (in.swiggy.android.deeplink.interfaces.b) obj6);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) jVar.f57668l.get(), "disable_fragment_added_check_for_home_activity_binding_service", false);
                }
            }
        });
        final int i4 = 2;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.home.services.c
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                j jVar = this.b;
                switch (i5) {
                    case 0:
                        return jVar.f57658a.w1();
                    case 1:
                        Object obj = jVar.f57660d.get();
                        obj.getClass();
                        return (in.swiggy.android.apputils.bottombar.d) obj;
                    case 2:
                        in.swiggy.android.commonapp.databinding.f fVarF = jVar.f();
                        HomeActivity homeActivity2 = jVar.f57658a;
                        return new in.swiggy.android.feature.dbbpopup.provider.g(fVarF, homeActivity2.u1(), homeActivity2.v1());
                    case 3:
                        androidx.compose.runtime.internal.b bVar2 = jVar.f().F;
                        bVar2.getClass();
                        HomeActivity homeActivity3 = jVar.f57658a;
                        w wVarV1 = homeActivity3.v1();
                        Object obj2 = jVar.f57663g.get();
                        obj2.getClass();
                        Object obj3 = jVar.f57664h.get();
                        obj3.getClass();
                        return new in.swiggy.android.crosspollination.feature.bottommediasheet.g(bVar2, wVarV1, (in.swiggy.android.overlay.handler.b) obj2, (in.swiggy.android.cappingsdk.b) obj3, ViewModelKt.getViewModelScope(homeActivity3.v1()));
                    case 4:
                        j jVar2 = this.b;
                        ViewPager2 viewPager2 = jVar2.f().P;
                        viewPager2.getClass();
                        dagger.a aVarU1 = jVar2.f57658a.u1();
                        Object obj4 = jVar2.f57662f.get();
                        obj4.getClass();
                        in.swiggy.android.discovery.dynamicbottombar.d dVar = (in.swiggy.android.discovery.dynamicbottombar.d) obj4;
                        Object obj5 = jVar2.f57661e.get();
                        obj5.getClass();
                        in.swiggy.android.deeplink.interfaces.a aVar11 = (in.swiggy.android.deeplink.interfaces.a) obj5;
                        Object obj6 = jVar2.f57665i.get();
                        obj6.getClass();
                        return new in.swiggy.android.discovery.dynamicbottombar.c(viewPager2, jVar2, aVarU1, dVar, aVar11, (in.swiggy.android.deeplink.interfaces.b) obj6);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) jVar.f57668l.get(), "disable_fragment_added_check_for_home_activity_binding_service", false);
                }
            }
        });
        final int i5 = 3;
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.home.services.c
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                j jVar = this.b;
                switch (i6) {
                    case 0:
                        return jVar.f57658a.w1();
                    case 1:
                        Object obj = jVar.f57660d.get();
                        obj.getClass();
                        return (in.swiggy.android.apputils.bottombar.d) obj;
                    case 2:
                        in.swiggy.android.commonapp.databinding.f fVarF = jVar.f();
                        HomeActivity homeActivity2 = jVar.f57658a;
                        return new in.swiggy.android.feature.dbbpopup.provider.g(fVarF, homeActivity2.u1(), homeActivity2.v1());
                    case 3:
                        androidx.compose.runtime.internal.b bVar2 = jVar.f().F;
                        bVar2.getClass();
                        HomeActivity homeActivity3 = jVar.f57658a;
                        w wVarV1 = homeActivity3.v1();
                        Object obj2 = jVar.f57663g.get();
                        obj2.getClass();
                        Object obj3 = jVar.f57664h.get();
                        obj3.getClass();
                        return new in.swiggy.android.crosspollination.feature.bottommediasheet.g(bVar2, wVarV1, (in.swiggy.android.overlay.handler.b) obj2, (in.swiggy.android.cappingsdk.b) obj3, ViewModelKt.getViewModelScope(homeActivity3.v1()));
                    case 4:
                        j jVar2 = this.b;
                        ViewPager2 viewPager2 = jVar2.f().P;
                        viewPager2.getClass();
                        dagger.a aVarU1 = jVar2.f57658a.u1();
                        Object obj4 = jVar2.f57662f.get();
                        obj4.getClass();
                        in.swiggy.android.discovery.dynamicbottombar.d dVar = (in.swiggy.android.discovery.dynamicbottombar.d) obj4;
                        Object obj5 = jVar2.f57661e.get();
                        obj5.getClass();
                        in.swiggy.android.deeplink.interfaces.a aVar11 = (in.swiggy.android.deeplink.interfaces.a) obj5;
                        Object obj6 = jVar2.f57665i.get();
                        obj6.getClass();
                        return new in.swiggy.android.discovery.dynamicbottombar.c(viewPager2, jVar2, aVarU1, dVar, aVar11, (in.swiggy.android.deeplink.interfaces.b) obj6);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) jVar.f57668l.get(), "disable_fragment_added_check_for_home_activity_binding_service", false);
                }
            }
        });
        final int i6 = 4;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.home.services.c
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                j jVar = this.b;
                switch (i7) {
                    case 0:
                        return jVar.f57658a.w1();
                    case 1:
                        Object obj = jVar.f57660d.get();
                        obj.getClass();
                        return (in.swiggy.android.apputils.bottombar.d) obj;
                    case 2:
                        in.swiggy.android.commonapp.databinding.f fVarF = jVar.f();
                        HomeActivity homeActivity2 = jVar.f57658a;
                        return new in.swiggy.android.feature.dbbpopup.provider.g(fVarF, homeActivity2.u1(), homeActivity2.v1());
                    case 3:
                        androidx.compose.runtime.internal.b bVar2 = jVar.f().F;
                        bVar2.getClass();
                        HomeActivity homeActivity3 = jVar.f57658a;
                        w wVarV1 = homeActivity3.v1();
                        Object obj2 = jVar.f57663g.get();
                        obj2.getClass();
                        Object obj3 = jVar.f57664h.get();
                        obj3.getClass();
                        return new in.swiggy.android.crosspollination.feature.bottommediasheet.g(bVar2, wVarV1, (in.swiggy.android.overlay.handler.b) obj2, (in.swiggy.android.cappingsdk.b) obj3, ViewModelKt.getViewModelScope(homeActivity3.v1()));
                    case 4:
                        j jVar2 = this.b;
                        ViewPager2 viewPager2 = jVar2.f().P;
                        viewPager2.getClass();
                        dagger.a aVarU1 = jVar2.f57658a.u1();
                        Object obj4 = jVar2.f57662f.get();
                        obj4.getClass();
                        in.swiggy.android.discovery.dynamicbottombar.d dVar = (in.swiggy.android.discovery.dynamicbottombar.d) obj4;
                        Object obj5 = jVar2.f57661e.get();
                        obj5.getClass();
                        in.swiggy.android.deeplink.interfaces.a aVar11 = (in.swiggy.android.deeplink.interfaces.a) obj5;
                        Object obj6 = jVar2.f57665i.get();
                        obj6.getClass();
                        return new in.swiggy.android.discovery.dynamicbottombar.c(viewPager2, jVar2, aVarU1, dVar, aVar11, (in.swiggy.android.deeplink.interfaces.b) obj6);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) jVar.f57668l.get(), "disable_fragment_added_check_for_home_activity_binding_service", false);
                }
            }
        });
        final int i7 = 5;
        this.C = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.home.services.c
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                j jVar = this.b;
                switch (i8) {
                    case 0:
                        return jVar.f57658a.w1();
                    case 1:
                        Object obj = jVar.f57660d.get();
                        obj.getClass();
                        return (in.swiggy.android.apputils.bottombar.d) obj;
                    case 2:
                        in.swiggy.android.commonapp.databinding.f fVarF = jVar.f();
                        HomeActivity homeActivity2 = jVar.f57658a;
                        return new in.swiggy.android.feature.dbbpopup.provider.g(fVarF, homeActivity2.u1(), homeActivity2.v1());
                    case 3:
                        androidx.compose.runtime.internal.b bVar2 = jVar.f().F;
                        bVar2.getClass();
                        HomeActivity homeActivity3 = jVar.f57658a;
                        w wVarV1 = homeActivity3.v1();
                        Object obj2 = jVar.f57663g.get();
                        obj2.getClass();
                        Object obj3 = jVar.f57664h.get();
                        obj3.getClass();
                        return new in.swiggy.android.crosspollination.feature.bottommediasheet.g(bVar2, wVarV1, (in.swiggy.android.overlay.handler.b) obj2, (in.swiggy.android.cappingsdk.b) obj3, ViewModelKt.getViewModelScope(homeActivity3.v1()));
                    case 4:
                        j jVar2 = this.b;
                        ViewPager2 viewPager2 = jVar2.f().P;
                        viewPager2.getClass();
                        dagger.a aVarU1 = jVar2.f57658a.u1();
                        Object obj4 = jVar2.f57662f.get();
                        obj4.getClass();
                        in.swiggy.android.discovery.dynamicbottombar.d dVar = (in.swiggy.android.discovery.dynamicbottombar.d) obj4;
                        Object obj5 = jVar2.f57661e.get();
                        obj5.getClass();
                        in.swiggy.android.deeplink.interfaces.a aVar11 = (in.swiggy.android.deeplink.interfaces.a) obj5;
                        Object obj6 = jVar2.f57665i.get();
                        obj6.getClass();
                        return new in.swiggy.android.discovery.dynamicbottombar.c(viewPager2, jVar2, aVarU1, dVar, aVar11, (in.swiggy.android.deeplink.interfaces.b) obj6);
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) jVar.f57668l.get(), "disable_fragment_added_check_for_home_activity_binding_service", false);
                }
            }
        });
    }

    public static final Object a(AppCompatImageView appCompatImageView, EdgeFadedRevealLayout edgeFadedRevealLayout, j jVar, kotlin.coroutines.d dVar, boolean z) throws Throwable {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        Object objD = kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new HomeActivityBindingService$setBotdImageHeight$2(appCompatImageView, edgeFadedRevealLayout, jVar, null, z), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    public final void b(View view, boolean z) {
        ContextThemeWrapper contextThemeWrapper;
        Drawable drawableMutate;
        if (z) {
            HomeActivity homeActivity = this.f57658a;
            d0 d0Var = homeActivity.v1().N2;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            contextThemeWrapper = new ContextThemeWrapper(homeActivity, d0Var.b());
        } else {
            contextThemeWrapper = null;
        }
        if (view != null) {
            if (contextThemeWrapper != null) {
                Resources resources = contextThemeWrapper.getResources();
                int i2 = in.swiggy.android.commonapp.g.shimmer_dineout_canvas_secondary;
                Resources.Theme theme = contextThemeWrapper.getTheme();
                ThreadLocal threadLocal = androidx.core.content.res.m.f9736a;
                Drawable drawableA = androidx.core.content.res.b.a(i2, theme, resources);
                if (drawableA != null) {
                    drawableMutate = drawableA.mutate();
                } else {
                    drawableMutate = null;
                }
            } else {
                drawableMutate = null;
            }
            view.setBackground(drawableMutate);
        }
        View viewFindViewById = view != null ? view.findViewById(in.swiggy.android.commonapp.h.aggregated_top_nav_shimmer_strip) : null;
        AggregatedSkeletonTilesShimmerView aggregatedSkeletonTilesShimmerView = viewFindViewById instanceof AggregatedSkeletonTilesShimmerView ? (AggregatedSkeletonTilesShimmerView) viewFindViewById : null;
        if (aggregatedSkeletonTilesShimmerView != null) {
            aggregatedSkeletonTilesShimmerView.b(contextThemeWrapper);
        }
    }

    public final Fragment c() {
        Fragment fragmentE;
        ViewPager2 viewPager2 = f().P;
        viewPager2.getClass();
        v0 adapter = viewPager2.getAdapter();
        in.swiggy.android.commonsui.viewpager.b bVar = adapter instanceof in.swiggy.android.commonsui.viewpager.b ? (in.swiggy.android.commonsui.viewpager.b) adapter : null;
        if (bVar == null || viewPager2.getVisibility() != 0 || bVar.f33013l.size() <= 0 || (fragmentE = bVar.E(viewPager2.getCurrentItem())) == null) {
            return null;
        }
        if (fragmentE.isAdded() || ((Boolean) this.C.getF87262a()).booleanValue()) {
            return fragmentE;
        }
        return null;
    }

    public final String d() {
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1;
        String strC;
        LifecycleOwner lifecycleOwnerC = c();
        in.swiggy.android.discovery.interfaces.j jVar = lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC : null;
        return (jVar == null || (bVarC1 = ((DiscoveryWrapperFragment) jVar).C1()) == null || (strC = bVarC1.c()) == null) ? "" : strC;
    }

    public final DynamicBottomBar e() {
        ViewStub viewStub = (ViewStub) f().A.f6552a;
        if (viewStub != null) {
            viewStub.inflate();
        }
        z zVar = (z) f().A.b;
        View view = zVar != null ? zVar.f10142e : null;
        if (view instanceof DynamicBottomBar) {
            return (DynamicBottomBar) view;
        }
        return null;
    }

    public final in.swiggy.android.commonapp.databinding.f f() {
        return (in.swiggy.android.commonapp.databinding.f) this.p.getF87262a();
    }

    public final void g() {
        w wVarV1 = this.f57658a.v1();
        wVarV1.i4();
        wVarV1.v4().b();
        wVarV1.C5(true);
        if (!wVarV1.K5()) {
            wVarV1.D5();
        }
        wVarV1.x5();
        wVarV1.T4().f4(((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) wVarV1.d5().get())).b, wVarV1.h4());
    }

    public final void h() {
        f().B.setVisibility(8);
    }

    public final void i() {
        f().X.setVisibility(8);
        ((in.swiggy.android.discovery.backToTop.b) this.f57659c.get()).a().invoke(0);
        Function1 function1 = this.x;
        if (function1 != null) {
            function1.invoke(Float.valueOf(f().X.getHeight()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    public final boolean j() {
        Object obj;
        ViewPager2 viewPager2 = f().P;
        viewPager2.getClass();
        v0 adapter = viewPager2.getAdapter();
        in.swiggy.android.commonsui.viewpager.b bVar = adapter instanceof in.swiggy.android.commonsui.viewpager.b ? (in.swiggy.android.commonsui.viewpager.b) adapter : null;
        if (bVar == null || bVar.f33013l.size() <= 0) {
            return false;
        }
        Fragment fragmentE = bVar.E(viewPager2.getCurrentItem());
        if (fragmentE != null) {
            boolean zIsAdded = fragmentE.isAdded();
            obj = fragmentE;
            if (!zIsAdded) {
                obj = null;
            }
        } else {
            obj = null;
        }
        in.swiggy.android.discovery.interfaces.j jVar = obj instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) obj : null;
        return (jVar != null ? ((DiscoveryWrapperFragment) jVar).m0() : null) == BusinessLine.Dineout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(boolean z) {
        Fragment fragmentC = c();
        if (Intrinsics.e(fragmentC != 0 ? Boolean.valueOf(fragmentC.isVisible()) : null, Boolean.TRUE) && (fragmentC instanceof in.swiggy.android.bottombar.interfaces.e)) {
            ((in.swiggy.android.bottombar.interfaces.e) fragmentC).K1(z);
        }
    }

    public final View l(int i2) {
        int iIndexOfChild;
        View view = this.n;
        if (view == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null || (iIndexOfChild = viewGroup.indexOfChild(view)) < 0) {
            return view;
        }
        viewGroup.removeViewAt(iIndexOfChild);
        View viewInflate = LayoutInflater.from(this.f57658a).inflate(i2, viewGroup, false);
        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e(-1, 0);
        eVar.f9454j = in.swiggy.android.commonapp.h.dummy_view_expanded_video;
        eVar.f9456l = 0;
        viewInflate.setLayoutParams(eVar);
        viewGroup.addView(viewInflate, iIndexOfChild);
        return viewInflate;
    }

    public final void m() {
        f().B.animate().cancel();
        f().B.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        f().B.setVisibility(0);
    }

    public final void n(n5 n5Var, in.swiggy.android.accounts.components.ui.screen.i iVar) {
        in.swiggy.android.feature.bottombar.l1bottombar.a aVarE1;
        in.swiggy.android.bottombar.j jVarC;
        n5Var.getClass();
        LifecycleOwner lifecycleOwnerC = c();
        in.swiggy.android.discovery.interfaces.j jVar = lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC : null;
        String strB = (jVar == null || (aVarE1 = ((DiscoveryWrapperFragment) jVar).E1()) == null || (jVarC = ((in.swiggy.android.feature.bottombar.l1bottombar.e) aVarE1).c()) == null) ? null : jVarC.b();
        HomeActivity homeActivity = this.f57658a;
        com.bumptech.glide.o oVarH = com.bumptech.glide.c.b(homeActivity).h(homeActivity);
        oVarH.getClass();
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(homeActivity);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityBindingService$setupBotdView$1(jVar, strB, this, n5Var, oVarH, iVar, null), 2);
    }

    public final void o() {
        f().P.setVisibility(0);
        if (this.f57667k.f64514f) {
            return;
        }
        f().U.setVisibility(8);
    }

    public final void p(boolean z, boolean z2) {
        k(z);
        FrameLayout frameLayout = f().B;
        frameLayout.getClass();
        View rootView = frameLayout.getRootView();
        rootView.getClass();
        int i2 = 1;
        ((ViewGroup) rootView).setClipChildren(true);
        if ((((z && this.y == 2) || !z) && this.y == 1) || !z2) {
            frameLayout.animate().cancel();
        }
        f().z.setVisibility(8);
        int i3 = 0;
        if (z2) {
            if (z) {
                com.swiggy.gandalf.widgets.v2.h.g(frameLayout.animate().translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)).setListener(new g(this, i2)).setDuration(300L);
                return;
            } else {
                com.swiggy.gandalf.widgets.v2.h.g(frameLayout.animate().translationY(frameLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_60dp))).setListener(new g(this, i3)).setDuration(300L);
                return;
            }
        }
        if (!z) {
            h();
        } else {
            f().B.setVisibility(0);
            frameLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    public final void q(boolean z, boolean z2) {
        boolean z3 = ((in.swiggy.android.apputils.bottombar.d) this.r.getF87262a()).b().size() >= 2;
        f().B.setVisibility(0);
        if (this.f57658a.v1().J5()) {
            f().z.setVisibility(8);
        }
        k(z && z3);
        final ConstraintLayout constraintLayout = f().X;
        constraintLayout.getClass();
        View rootView = constraintLayout.getRootView();
        rootView.getClass();
        ((ViewGroup) rootView).setClipChildren(true);
        byte b = this.z;
        boolean z4 = b == 1;
        boolean z5 = b == 2;
        if ((((z && z5) || !z) && z4) || !z2) {
            constraintLayout.animate().cancel();
        }
        float height = !z ? f().X.getHeight() : 0.0f;
        if (z2) {
            constraintLayout.animate().cancel();
            com.swiggy.gandalf.widgets.v2.h.g(constraintLayout.animate().translationY(height)).setListener(new i(this, z)).setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.mvvm.home.services.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    valueAnimator.getClass();
                    j jVar = this.f57646a;
                    HomeActivity homeActivity = jVar.f57658a;
                    in.swiggy.android.feature.dineout.loyalty.g gVar = homeActivity.v;
                    MutableLiveData mutableLiveData = gVar != null ? gVar.f48551h : null;
                    boolean zE = mutableLiveData != null ? Intrinsics.e(mutableLiveData.getValue(), Boolean.TRUE) : false;
                    View view = constraintLayout;
                    if (!zE) {
                        ((in.swiggy.android.discovery.contextualtrigger.triggers.d) jVar.b.get()).e(view.getTranslationY());
                    }
                    Function1 function1 = jVar.x;
                    if (function1 != null) {
                        function1.invoke(Float.valueOf(view.getTranslationY()));
                    }
                    in.swiggy.android.feature.dineout.loyalty.g gVar2 = homeActivity.v;
                    MutableLiveData mutableLiveDataD = gVar2 != null ? gVar2.d() : null;
                    if (mutableLiveDataD != null) {
                        mutableLiveDataD.observe(homeActivity, new in.swiggy.android.imOverlay.ui.c(4, new in.swiggy.android.menupage.service.a(jVar, 5)));
                    }
                }
            }).setDuration(300L);
        } else if (!z) {
            i();
        } else {
            constraintLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            r();
        }
    }

    public final void r() {
        final ConstraintLayout constraintLayout = f().X;
        constraintLayout.getClass();
        constraintLayout.setVisibility(0);
        int height = constraintLayout.getHeight();
        ((in.swiggy.android.discovery.contextualtrigger.triggers.d) this.b.get()).c().invoke(Integer.valueOf(height));
        constraintLayout.post(new Runnable() { // from class: in.swiggy.android.mvvm.home.services.e
            @Override // java.lang.Runnable
            public final void run() {
                j jVar = this.f57649a;
                in.swiggy.android.dinersone.ui.scenes.a aVar = ((in.swiggy.android.discovery.contextualtrigger.triggers.d) jVar.b.get()).f41726k;
                ConstraintLayout constraintLayout2 = constraintLayout;
                aVar.invoke(Integer.valueOf(constraintLayout2.getHeight()));
                Function1 function1 = jVar.x;
                if (function1 != null) {
                    function1.invoke(Float.valueOf(constraintLayout2.getTranslationY()));
                }
            }
        });
        ((in.swiggy.android.discovery.backToTop.b) this.f57659c.get()).a().invoke(Integer.valueOf(height));
        Function1 function1 = this.x;
        if (function1 != null) {
            function1.invoke(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        }
    }

    public final void s(boolean z, boolean z2) {
        View view;
        ViewStub viewStub;
        ViewStub viewStub2;
        try {
            boolean zJ = j();
            FragmentManager supportFragmentManager = this.f57658a.getSupportFragmentManager();
            supportFragmentManager.getClass();
            LifecycleOwner lifecycleOwnerFindFragmentByTag = supportFragmentManager.findFragmentByTag("location-splash-screen");
            boolean z3 = true;
            boolean z4 = (lifecycleOwnerFindFragmentByTag instanceof in.swiggy.android.splashrevamped.interfaces.a ? (in.swiggy.android.splashrevamped.interfaces.a) lifecycleOwnerFindFragmentByTag : null) != null;
            if (!z || z4) {
                View view2 = this.n;
                if (view2 == null) {
                    view2 = (View) f().g1.f6553c;
                }
                if (view2 != null) {
                    view2.setVisibility(8);
                    return;
                }
                return;
            }
            f().U.setVisibility(8);
            f().P.setVisibility(8);
            androidx.compose.runtime.internal.b bVar = f().g1;
            bVar.getClass();
            int i2 = z2 ? in.swiggy.android.commonapp.i.home_revamp_shimmer_container : in.swiggy.android.commonapp.i.home_shimmer_discovery;
            ViewStub viewStub3 = (ViewStub) bVar.f6552a;
            if (viewStub3 != null) {
                viewStub3.setLayoutResource(i2);
                ViewStub viewStub4 = (ViewStub) bVar.f6552a;
                View viewInflate = viewStub4 != null ? viewStub4.inflate() : null;
                this.n = viewInflate;
                if (z2 && viewInflate != null && (viewStub2 = (ViewStub) viewInflate.findViewById(in.swiggy.android.commonapp.h.aggregated_top_nav_shimmer_strip)) != null) {
                    viewStub2.inflate();
                }
                View view3 = this.n;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            } else {
                View view4 = (View) bVar.f6553c;
                if (view4 != null) {
                    this.n = view4;
                    view4.setVisibility(0);
                } else {
                    if (this.n == null) {
                        this.n = view4;
                    }
                    View view5 = this.n;
                    if ((view5 != null ? view5.findViewById(in.swiggy.android.commonapp.h.aggregated_top_nav_shimmer_strip) : null) == null) {
                        z3 = false;
                    }
                    if (z3 != z2) {
                        this.n = l(i2);
                    }
                    if (z2 && (view = this.n) != null && (viewStub = (ViewStub) view.findViewById(in.swiggy.android.commonapp.h.aggregated_top_nav_shimmer_strip)) != null) {
                        viewStub.inflate();
                    }
                    View view6 = this.n;
                    if (view6 != null) {
                        view6.setVisibility(0);
                    }
                }
            }
            if (z2) {
                b(this.n, zJ);
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("HomeActivity", e2);
        }
    }

    public final void t() {
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1;
        HttpUrl httpUrl;
        String str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) this.f57661e.get())).b;
        String strE = str != null ? ((in.swiggy.android.deeplinks.a) ((in.swiggy.android.deeplink.interfaces.b) this.f57665i.get())).e(str) : null;
        g0 g0Var = strE != null ? new g0(strE) : null;
        boolean zE = Intrinsics.e(g0Var != null ? g0Var.f31972c : null, "restaurantList");
        boolean zE2 = Intrinsics.e(g0Var != null ? g0Var.f31972c : null, "discovery");
        boolean z = false;
        boolean z2 = zE2 && Intrinsics.e((g0Var == null || (httpUrl = g0Var.b) == null) ? null : httpUrl.queryParameter("layout_type"), LayoutType.DINEOUT.getValue());
        LifecycleOwner lifecycleOwnerC = c();
        in.swiggy.android.discovery.interfaces.j jVar = lifecycleOwnerC instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC : null;
        ArrayList arrayListB = (jVar == null || (bVarC1 = ((DiscoveryWrapperFragment) jVar).C1()) == null) ? null : bVarC1.b();
        dagger.a aVar = this.f57666j;
        HomeActivity homeActivity = this.f57658a;
        if (zE && com.facebook.appevents.j.C(Boolean.valueOf(homeActivity.v1().q4().f47760a.b)) && arrayListB != null && !arrayListB.isEmpty()) {
            ObservableBoolean observableBoolean = homeActivity.v1().q4().f47762d;
            Lazy lazy = in.swiggy.android.bottombar.l.f30816a;
            Object obj = aVar.get();
            obj.getClass();
            observableBoolean.f(in.swiggy.android.bottombar.l.e((SharedPreferences) obj, strE));
        } else if (zE) {
            homeActivity.v1().q4().f47762d.f(homeActivity.v1().U4().d(strE, false));
        }
        homeActivity.v1().q4().f47760a.f(zE);
        in.swiggy.android.feature.bottombar.a aVarP4 = homeActivity.v1().p4();
        ObservableBoolean observableBoolean2 = aVarP4.f47762d;
        ObservableBoolean observableBoolean3 = aVarP4.f47760a;
        if (z2 && com.facebook.appevents.j.C(Boolean.valueOf(observableBoolean3.b)) && arrayListB != null && !arrayListB.isEmpty()) {
            Lazy lazy2 = in.swiggy.android.bottombar.l.f30816a;
            Object obj2 = aVar.get();
            obj2.getClass();
            observableBoolean2.f(in.swiggy.android.bottombar.l.e((SharedPreferences) obj2, strE));
        } else if (z2) {
            observableBoolean2.f(homeActivity.v1().U4().d(strE, false));
        }
        observableBoolean3.f(z2);
        boolean z3 = zE && homeActivity.v1().q4().f47763e.b == L1BottomBarState.Activated;
        if (z2 && homeActivity.v1().p4().f47763e.b == L1BottomBarState.Activated) {
            z = true;
        }
        if (z3 || z) {
            m();
        }
        LifecycleOwner lifecycleOwnerC2 = c();
        in.swiggy.android.discovery.interfaces.j jVar2 = lifecycleOwnerC2 instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerC2 : null;
        if (jVar2 == null) {
            return;
        }
        DiscoveryWrapperFragment discoveryWrapperFragment = (DiscoveryWrapperFragment) jVar2;
        if (discoveryWrapperFragment.J1()) {
            return;
        }
        if (zE2 && arrayListB != null && !arrayListB.isEmpty() && com.facebook.appevents.j.C(Boolean.valueOf(((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).T3().f47760a.b))) {
            ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).T3().f47762d.f(homeActivity.v1().U4().d(strE, true));
        }
        ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment.u1()).T3().f47760a.f(Intrinsics.e(g0Var != null ? g0Var.f31972c : null, "discovery"));
    }
}
