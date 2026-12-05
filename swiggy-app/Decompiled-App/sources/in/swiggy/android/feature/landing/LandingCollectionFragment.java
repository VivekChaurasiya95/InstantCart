package in.swiggy.android.feature.landing;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.z1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.facebook.appevents.j;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerState;
import in.swiggy.android.databinding.i0;
import in.swiggy.android.discovery.contextualtrigger.triggers.l;
import in.swiggy.android.feature.landing.service.g;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.feature.landing.viewmodel.u;
import in.swiggy.android.foodcommons.databinding.h;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.partialcart.o;
import in.swiggy.android.t;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.android.widget.restaurant.commons.services.i;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0001\nB\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/feature/landing/LandingCollectionFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/feature/landing/viewmodel/u;", "Lin/swiggy/android/databinding/i0;", "Lin/swiggy/android/commonsui/ui/arch/f;", "Lin/swiggy/android/clusterwidget/masthead/e;", "Lin/swiggy/android/apputils/interfaces/b;", "Lin/swiggy/android/bottombar/interfaces/e;", "<init>", "()V", "in/swiggy/android/widget/list/expandable/cta/di/a", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LandingCollectionFragment extends BaseFragment implements in.swiggy.android.commonsui.ui.arch.f, in.swiggy.android.clusterwidget.masthead.e, in.swiggy.android.apputils.interfaces.b, in.swiggy.android.bottombar.interfaces.e {
    public static final /* synthetic */ int X1 = 0;
    public in.swiggy.android.discovery.services.a A0;
    public o A1;
    public i C0;
    public final ViewModelLazy C1;
    public final h1 T1;
    public in.swiggy.android.foodcart.partialcart.c U1;
    public final in.swiggy.android.permission.e V1;
    public final in.swiggy.android.permission.gps.d W1;
    public g c0;
    public in.swiggy.android.cartkit.interfaces.a c1;
    public int e1;
    public p g1;
    public in.swiggy.android.fragmentservices.impl.e p0;
    public l p1;
    public in.swiggy.android.deeplink.c x1;
    public in.swiggy.android.feature.loyalty.a y1;

    public LandingCollectionFragment() {
        super(t.fragment_landing_collection, q.a(u.class));
        this.C1 = z1.a(this, q.a(in.swiggy.android.feature.menuv2.viewmodel.i.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.feature.landing.LandingCollectionFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.feature.landing.LandingCollectionFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.feature.landing.LandingCollectionFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.T1 = androidx.compose.runtime.t.p(null);
        this.V1 = new in.swiggy.android.permission.e(this, a0.j("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"));
        this.W1 = new in.swiggy.android.permission.gps.d(this, new e(this, 0));
    }

    public final MatchHourFloatyView A1() {
        z zVar = (z) ((i0) t1()).T.b;
        h hVar = zVar instanceof h ? (h) zVar : null;
        View view = hVar != null ? hVar.f10142e : null;
        if (view instanceof MatchHourFloatyView) {
            return (MatchHourFloatyView) view;
        }
        return null;
    }

    @Override // in.swiggy.android.clusterwidget.masthead.e
    public final void K(String str) {
        str.getClass();
        ((u) u1()).d5().a(str);
    }

    @Override // in.swiggy.android.bottombar.interfaces.e
    public final void K1(boolean z) {
        ((u) u1()).K1(z);
    }

    @Override // in.swiggy.android.apputils.interfaces.b
    public final String a1() {
        return ((u) u1()).j();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "LandingCollectionFragment";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.f
    public final boolean m() {
        k0 k0VarC5 = ((u) u1()).c5();
        if (k0VarC5 != null && k0VarC5.i()) {
            return true;
        }
        in.swiggy.android.feature.landing.viewmodel.z zVarB5 = ((u) u1()).b5();
        return j.C(zVarB5 != null ? Boolean.valueOf(zVarB5.g()) : null);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        in.swiggy.android.fragmentservices.impl.e eVar = this.p0;
        if (eVar != null) {
            eVar.b(this.V1, this.W1, BusinessLine.Food);
        } else {
            Intrinsics.l("locationComponentService");
            throw null;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        FragmentActivity activity = getActivity();
        AppType appType = AppType.Swiggy;
        appType.getClass();
        if (com.bumptech.glide.d.c0(appType)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = appType == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(activity, i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        in.swiggy.android.foodcart.partialcart.c cVar = this.U1;
        if (cVar != null) {
            cVar.b();
        }
        this.U1 = null;
        ((w2) this.T1).setValue(null);
        this.e1 = 0;
        g gVar = this.c0;
        if (gVar == null) {
            Intrinsics.l("landingCollectionFragmentService");
            throw null;
        }
        gVar.e();
        super.onDestroyView();
        MatchHourFloatyView matchHourFloatyViewA1 = A1();
        if (matchHourFloatyViewA1 != null) {
            matchHourFloatyViewA1.o();
        }
        in.swiggy.android.cartkit.interfaces.a aVar = this.c1;
        if (aVar != null) {
            aVar.y();
        } else {
            Intrinsics.l("cartCommunicationService");
            throw null;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        MatchHourFloatyView matchHourFloatyViewA1 = A1();
        if (matchHourFloatyViewA1 != null) {
            matchHourFloatyViewA1.q();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ContextualTriggerView contextualTriggerView = ((i0) t1()).E;
        contextualTriggerView.getClass();
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = ((i0) t1()).P;
        swiggyCommonRecyclerView.getClass();
        View view = ((i0) t1()).I.f10142e;
        in.swiggy.android.deeplink.c cVar = this.x1;
        if (cVar == null) {
            Intrinsics.l("deeplinkHandler");
            throw null;
        }
        in.swiggy.android.instamart_widgets.di.a.O(this, contextualTriggerView, swiggyCommonRecyclerView, view, cVar, ((u) u1()).O4().g(), ((u) u1()).N4().c());
        i iVar = this.C0;
        if (iVar == null) {
            Intrinsics.l("saveRestaurantService");
            throw null;
        }
        iVar.c();
        MatchHourFloatyView matchHourFloatyViewA1 = A1();
        if (matchHourFloatyViewA1 != null) {
            matchHourFloatyViewA1.r();
        }
        ((u) u1()).J5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [in.swiggy.android.feature.landing.f] */
    /* JADX WARN: Type inference failed for: r5v4, types: [in.swiggy.android.feature.landing.f] */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.feature.loyalty.a aVar = this.y1;
        if (aVar == null) {
            Intrinsics.l("loyaltyStore");
            throw null;
        }
        aVar.a();
        g gVar = this.c0;
        if (gVar == null) {
            Intrinsics.l("landingCollectionFragmentService");
            throw null;
        }
        in.swiggy.android.discovery.services.a aVar2 = this.A0;
        if (aVar2 == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        io.ktor.client.plugins.api.c cVar = new io.ktor.client.plugins.api.c(this, gVar, aVar2);
        cVar.V((MediatorLiveData) ((u) u1()).P4());
        cVar.W(((u) u1()).n4());
        p pVar = this.g1;
        if (pVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        cVar.U(pVar.f());
        in.swiggy.android.services.h hVar = new in.swiggy.android.services.h(((i0) t1()).A);
        int i2 = 2;
        hVar.b(new in.swiggy.android.dogallery.ui.a(this, i2));
        ((u) u1()).T5(hVar);
        ((u) u1()).K4().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(21, new e(this, i2)));
        ((u) u1()).o4().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(21, new e(this, 3)));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        k kVarI = ((u) u1()).I();
        in.swiggy.android.cartkit.interfaces.a aVar3 = this.c1;
        if (aVar3 == null) {
            Intrinsics.l("cartCommunicationService");
            throw null;
        }
        new androidx.constraintlayout.core.motion.utils.f(viewLifecycleOwner, kVarI, aVar3, ((u) u1()).L2()).o(((u) u1()).T4().b());
        l lVar = this.p1;
        if (lVar == null) {
            Intrinsics.l("hasFoodOrder");
            throw null;
        }
        lVar.a().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(21, new e(this, 4)));
        ((in.swiggy.android.feature.menuv2.viewmodel.i) this.C1.getF87262a()).J3().observe(getViewLifecycleOwner(), new m(new e(this, 7)));
        ComposeView composeView = ((i0) t1()).x;
        composeView.setViewCompositionStrategy(n2.f8101a);
        final int i3 = 1;
        composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.dls.compose.filterchip.c(this, 11), true, -1732563481));
        ConstraintLayout constraintLayout = ((i0) t1()).W;
        constraintLayout.getClass();
        ComposeView composeView2 = ((i0) t1()).x;
        composeView2.getClass();
        final int i4 = 0;
        in.swiggy.android.foodcart.partialcart.c cVar2 = new in.swiggy.android.foodcart.partialcart.c(constraintLayout, composeView2, new Function0(this) { // from class: in.swiggy.android.feature.landing.f
            public final /* synthetic */ LandingCollectionFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                LandingCollectionFragment landingCollectionFragment = this.b;
                switch (i5) {
                    case 0:
                        int i6 = LandingCollectionFragment.X1;
                        View view2 = ((i0) landingCollectionFragment.t1()).I.f10142e;
                        ComposeView composeView3 = ((i0) landingCollectionFragment.t1()).y;
                        ComposeView composeView4 = ((i0) landingCollectionFragment.t1()).z;
                        View view3 = ((i0) landingCollectionFragment.t1()).p0.f10142e;
                        ContextualTriggerView contextualTriggerView = ((i0) landingCollectionFragment.t1()).E;
                        if (contextualTriggerView.getCurrentState() != ContextualTriggerState.Shown) {
                            contextualTriggerView = null;
                        }
                        return x.v(new View[]{view2, composeView3, composeView4, view3, contextualTriggerView, landingCollectionFragment.A1()});
                    default:
                        int i7 = LandingCollectionFragment.X1;
                        View view4 = ((i0) landingCollectionFragment.t1()).D;
                        view4.getClass();
                        FrameLayout frameLayout = ((i0) landingCollectionFragment.t1()).G;
                        frameLayout.getClass();
                        return a0.j(view4, frameLayout);
                }
            }
        }, new Function0(this) { // from class: in.swiggy.android.feature.landing.f
            public final /* synthetic */ LandingCollectionFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i3;
                LandingCollectionFragment landingCollectionFragment = this.b;
                switch (i5) {
                    case 0:
                        int i6 = LandingCollectionFragment.X1;
                        View view2 = ((i0) landingCollectionFragment.t1()).I.f10142e;
                        ComposeView composeView3 = ((i0) landingCollectionFragment.t1()).y;
                        ComposeView composeView4 = ((i0) landingCollectionFragment.t1()).z;
                        View view3 = ((i0) landingCollectionFragment.t1()).p0.f10142e;
                        ContextualTriggerView contextualTriggerView = ((i0) landingCollectionFragment.t1()).E;
                        if (contextualTriggerView.getCurrentState() != ContextualTriggerState.Shown) {
                            contextualTriggerView = null;
                        }
                        return x.v(new View[]{view2, composeView3, composeView4, view3, contextualTriggerView, landingCollectionFragment.A1()});
                    default:
                        int i7 = LandingCollectionFragment.X1;
                        View view4 = ((i0) landingCollectionFragment.t1()).D;
                        view4.getClass();
                        FrameLayout frameLayout = ((i0) landingCollectionFragment.t1()).G;
                        frameLayout.getClass();
                        return a0.j(view4, frameLayout);
                }
            }
        });
        cVar2.a();
        this.U1 = cVar2;
        o oVar = this.A1;
        if (oVar == null) {
            Intrinsics.l("aipRestaurantClosingPillCoordinator");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("extra_mro_cart_scope") : null;
        if (string == null) {
            string = "";
        }
        oVar.a(viewLifecycleOwner2, string, new e(this, 8));
        k0 k0VarC5 = ((u) u1()).c5();
        if (k0VarC5 != null) {
            q0 q0Var = k0VarC5.x1;
            LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
            viewLifecycleOwner3.getClass();
            new in.swiggy.dls.componentkit.basecrouton.ui.j(q0Var, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), getViewLifecycleOwner().getLifecycle(), new e(this, 5));
            q0 q0Var2 = k0VarC5.A1;
            LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
            viewLifecycleOwner4.getClass();
            new in.swiggy.dls.componentkit.basecrouton.ui.j(q0Var2, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner4), getViewLifecycleOwner().getLifecycle(), new e(this, 6));
        }
        ((i0) t1()).T.o(new in.swiggy.android.discovery.fragmentcallback.a(this, i2));
    }
}
