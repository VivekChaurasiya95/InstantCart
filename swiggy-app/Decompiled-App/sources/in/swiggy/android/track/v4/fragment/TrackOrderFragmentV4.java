package in.swiggy.android.track.v4.fragment;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.f2;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.z1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.h0;
import com.google.android.gms.maps.MapView;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.model.PreInflationPriority;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.v4.service.d0;
import in.swiggy.android.track.v4.service.e0;
import in.swiggy.android.track.v4.service.s;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/track/v4/fragment/TrackOrderFragmentV4;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/track/v4/viewmodels/p;", "Lin/swiggy/android/track/databinding/h;", "Lin/swiggy/android/swiggylynx/interfaces/a;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackOrderFragmentV4 extends BaseFragment implements in.swiggy.android.swiggylynx.interfaces.a {
    public static final /* synthetic */ int i2 = 0;
    public s A0;
    public in.swiggy.android.navigation.a A1;
    public e0 C0;
    public dagger.a C1;
    public dagger.a T1;
    public dagger.a U1;
    public dagger.a V1;
    public dagger.a W1;
    public dagger.a X1;
    public in.swiggy.android.track.v4.service.d Y1;
    public final in.swiggy.android.permission.e Z1;
    public in.swiggy.android.track.appUpdate.a a2;
    public u1 b2;
    public MapView c0;
    public in.swiggy.android.track.v4.navigation.b c1;
    public Bundle c2;
    public boolean d2;
    public d0 e1;
    public boolean e2;
    public WeakReference f2;
    public in.swiggy.android.track.v4.repository.e g1;
    public final Lazy g2;
    public final Lazy h2;
    public final ViewModelLazy p0;
    public in.swiggy.android.track.v4.deeplink.impl.f p1;
    public dagger.a x1;
    public p y1;

    public TrackOrderFragmentV4() {
        super(in.swiggy.android.track.k.fragment_track_order_v4, q.a(in.swiggy.android.track.v4.viewmodels.p.class));
        this.p0 = z1.a(this, q.a(in.swiggy.android.track.viewmodels.b.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.Z1 = new in.swiggy.android.permission.e(this, z.c("android.permission.POST_NOTIFICATIONS"));
        this.g2 = LazyKt.lazy(new j(this, 2));
        this.h2 = LazyKt.lazy(new j(this, 3));
    }

    public final void A1(WeakReference weakReference) {
        OrderTrackingStatusCardView orderTrackingStatusCardView;
        this.f2 = weakReference;
        boolean z = this.d2 && ((in.swiggy.android.track.v4.viewmodels.p) u1()).c4().a() && Intrinsics.e(((in.swiggy.android.track.v4.viewmodels.p) u1()).e4(), Boolean.TRUE);
        if (((in.swiggy.android.track.v4.viewmodels.p) u1()).c4().b() || z) {
            if (((in.swiggy.android.track.v4.viewmodels.p) u1()).c4().c() && (orderTrackingStatusCardView = (OrderTrackingStatusCardView) weakReference.get()) != null) {
                D1().j(orderTrackingStatusCardView);
            }
            dagger.a aVar = this.x1;
            if (aVar != null) {
                ((in.swiggy.android.track.v4.service.l) ((in.swiggy.android.track.v4.service.interfaces.a) aVar.get())).r(weakReference);
            } else {
                Intrinsics.l("trackImmersiveAdsService");
                throw null;
            }
        }
    }

    public final d0 B1() {
        d0 d0Var = this.e1;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("trackBindingService");
        throw null;
    }

    public final in.swiggy.android.track.v4.deeplink.impl.f C1() {
        in.swiggy.android.track.v4.deeplink.impl.f fVar = this.p1;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("trackDeeplinkNavigator");
        throw null;
    }

    public final s D1() {
        s sVar = this.A0;
        if (sVar != null) {
            return sVar;
        }
        Intrinsics.l("trackMapHandlerService");
        throw null;
    }

    public final void E1(Bundle bundle) {
        AlertDialog alertDialogE;
        MapView mapView;
        MapView mapView2;
        MapView mapView3 = ((in.swiggy.android.track.databinding.h) t1()).E;
        this.c0 = mapView3;
        if (mapView3 != null) {
            mapView3.b(bundle);
        }
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED) && (mapView2 = this.c0) != null) {
            mapView2.h();
        }
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED) && (mapView = this.c0) != null) {
            mapView.f();
        }
        try {
            com.google.android.gms.common.c cVar = com.google.android.gms.common.c.f20694d;
            FragmentActivity activity = getActivity();
            Integer numValueOf = activity != null ? Integer.valueOf(cVar.c(activity, com.google.android.gms.common.d.f20695a)) : null;
            if (numValueOf == null || numValueOf.intValue() != 0) {
                FragmentActivity activity2 = getActivity();
                Activity parent = activity2 != null ? activity2.getParent() : null;
                if (numValueOf != null && cVar.f(numValueOf.intValue()) && parent != null && (alertDialogE = cVar.e(parent, 2, 3, null)) != null) {
                    alertDialogE.show();
                }
            }
        } catch (Exception e2) {
            w.l(getTag(), e2);
        }
        s sVarD1 = D1();
        MapView mapView4 = ((in.swiggy.android.track.databinding.h) t1()).E;
        mapView4.getClass();
        sVarD1.e(mapView4, getContext(), new TrackOrderFragmentV4$initialiseMap$1(this));
    }

    public final boolean F1() {
        return ((Boolean) this.h2.getF87262a()).booleanValue();
    }

    public final void H1() {
        if (F1() && this.d2 && isAdded() && getView() != null && getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            boolean zA = ((in.swiggy.android.track.v4.viewmodels.p) u1()).c4().a();
            if (!Intrinsics.e(((in.swiggy.android.track.v4.viewmodels.p) u1()).e4(), Boolean.TRUE) || (!((in.swiggy.android.track.v4.viewmodels.p) u1()).D4() && !zA)) {
                this.d2 = false;
                return;
            }
            if (this.e2) {
                if (((in.swiggy.android.track.v4.viewmodels.p) u1()).c4().a()) {
                    WeakReference weakReference = this.f2;
                    if ((weakReference != null ? (OrderTrackingStatusCardView) weakReference.get() : null) == null) {
                        OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) ((in.swiggy.android.track.databinding.h) t1()).N.findViewById(in.swiggy.android.track.j.orderStatusCard);
                        if (orderTrackingStatusCardView == null) {
                            return;
                        } else {
                            A1(new WeakReference(orderTrackingStatusCardView));
                        }
                    }
                }
                if (((in.swiggy.android.track.v4.viewmodels.p) u1()).L4()) {
                    this.d2 = false;
                }
            }
        }
    }

    public final void I1() {
        if (getView() == null || getViewLifecycleOwnerLiveData().getValue() == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            this.Z1.d().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(11, new i(this, 5)));
        }
        Context contextRequireContext = requireContext();
        dagger.a aVar = this.T1;
        if (aVar == null) {
            Intrinsics.l("swiggyAppUpdateManager");
            throw null;
        }
        dagger.a aVar2 = this.C1;
        if (aVar2 == null) {
            Intrinsics.l("firebaseConfigMessenger");
            throw null;
        }
        dagger.a aVar3 = this.V1;
        if (aVar3 == null) {
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
        dagger.a aVar4 = this.U1;
        if (aVar4 == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        in.swiggy.android.navigation.a aVar5 = this.A1;
        if (aVar5 == null) {
            Intrinsics.l("navigationContext");
            throw null;
        }
        this.a2 = new in.swiggy.android.track.appUpdate.a(contextRequireContext, aVar, aVar2, aVar3, aVar4, aVar5, LifecycleOwnerKt.getLifecycleScope(this));
        u1 u1Var = this.b2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.b2 = n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TrackOrderFragmentV4$listenForAppUpdateEvents$1(this, null), 3);
        in.swiggy.android.track.appUpdate.a aVar6 = this.a2;
        if (aVar6 != null) {
            aVar6.a(new j(this, 0));
        } else {
            Intrinsics.l("trackAppUpdateManager");
            throw null;
        }
    }

    @Override // in.swiggy.android.swiggylynx.interfaces.a
    public final void X0() {
        ((in.swiggy.android.track.v4.viewmodels.p) u1()).K4();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        FragmentActivity activity = getActivity();
        TrackOrderActivity trackOrderActivity = activity instanceof TrackOrderActivity ? (TrackOrderActivity) activity : null;
        if (trackOrderActivity == null) {
            return "track_v4";
        }
        String str = trackOrderActivity.I;
        if (str != null) {
            return str;
        }
        Intrinsics.l("currentScreenName");
        throw null;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        in.swiggy.android.track.v4.service.d dVar = this.Y1;
        if (dVar != null) {
            dVar.b();
        } else {
            Intrinsics.l("trackActivityService");
            throw null;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        in.swiggy.android.track.v4.repository.e eVar = this.g1;
        if (eVar == null) {
            Intrinsics.l("trackOrderIdRepository");
            throw null;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), androidx.camera.core.impl.utils.executor.i.T(eVar.a(), ((in.swiggy.android.dependencyconfig.d) v1()).a())));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((in.swiggy.android.track.v4.viewmodels.p) u1()).V3();
        dagger.a aVar = this.x1;
        if (aVar == null) {
            Intrinsics.l("trackImmersiveAdsService");
            throw null;
        }
        ((in.swiggy.android.track.v4.service.l) ((in.swiggy.android.track.v4.service.interfaces.a) aVar.get())).f();
        D1().b();
        B1().c();
        MapView mapView = this.c0;
        if (mapView != null) {
            mapView.c();
        }
        this.c2 = null;
        super.onDestroyView();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        u1 u1Var = this.b2;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        MapView mapView = this.c0;
        if (mapView != null) {
            mapView.d();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        MapView mapView = this.c0;
        if (mapView != null) {
            mapView.e();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        MapView mapView = this.c0;
        if (mapView != null) {
            mapView.f();
        }
        if (F1() && this.d2) {
            ((in.swiggy.android.track.databinding.h) t1()).f10142e.post(new g(this, 0));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        MapView mapView = this.c0;
        if (mapView != null) {
            mapView.g(bundle);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        MapView mapView = this.c0;
        if (mapView != null) {
            mapView.h();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        MapView mapView = this.c0;
        if (mapView != null) {
            mapView.i();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        LiveData liveDataA;
        LiveData liveDataF;
        Intent intent;
        Intent intent2;
        view.getClass();
        super.onViewCreated(view, bundle);
        int i3 = 1;
        int i4 = 0;
        this.d2 = F1() && bundle != null;
        this.e2 = false;
        String stringExtra = null;
        this.f2 = null;
        in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) t1();
        hVar.w.o(new h(this, hVar));
        hVar.M.o(new h(hVar, this, i3));
        int i5 = 2;
        hVar.C.o(new h(hVar, this, i5));
        int i6 = 3;
        hVar.A.o(new h(hVar, this, i6));
        int i7 = 4;
        hVar.x.o(new h(hVar, this, i7));
        in.swiggy.android.track.viewmodels.b bVar = (in.swiggy.android.track.viewmodels.b) this.p0.getF87262a();
        bVar.T3().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(11, new i(this, i5)));
        bVar.S3().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(11, new i(this, i6)));
        if (((Boolean) this.g2.getF87262a()).booleanValue()) {
            this.c2 = bundle;
            view.post(new g(this, 1));
        } else {
            E1(bundle);
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        e0 e0Var = this.C0;
        if (e0Var == null) {
            Intrinsics.l("trackFragmentNavigatorService");
            throw null;
        }
        d0 d0VarB1 = B1();
        s sVarD1 = D1();
        in.swiggy.android.track.v4.deeplink.impl.f fVarC1 = C1();
        dagger.a aVar = this.x1;
        if (aVar == null) {
            Intrinsics.l("trackImmersiveAdsService");
            throw null;
        }
        f2 f2Var = new f2(viewLifecycleOwner, e0Var, d0VarB1, sVarD1, fVarC1, aVar);
        f2Var.Z(((in.swiggy.android.track.v4.viewmodels.p) u1()).k4());
        if (F1()) {
            liveDataA = ((in.swiggy.android.track.v4.viewmodels.p) u1()).g4();
        } else {
            in.swiggy.android.track.v4.navigation.b bVar2 = this.c1;
            if (bVar2 == null) {
                Intrinsics.l("trackClickActionNavigationService");
                throw null;
            }
            liveDataA = bVar2.a();
        }
        f2Var.Z((MutableLiveData) liveDataA);
        if (F1()) {
            liveDataF = ((in.swiggy.android.track.v4.viewmodels.p) u1()).f4();
        } else {
            p pVar = this.y1;
            if (pVar == null) {
                Intrinsics.l("clickActionVMNavigation");
                throw null;
            }
            liveDataF = pVar.f();
        }
        liveDataF.observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new i(this, 7)));
        ((in.swiggy.android.track.v4.viewmodels.p) u1()).Y3().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(12, new i(this, i3)));
        ((in.swiggy.android.track.v4.viewmodels.p) u1()).b4().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(12, new i(this, 6)));
        if (F1()) {
            ((in.swiggy.android.track.v4.viewmodels.p) u1()).I4(new i(this, 8));
        } else {
            ((in.swiggy.android.track.v4.viewmodels.p) u1()).I4(new i(this, i7));
        }
        FragmentActivity activity = getActivity();
        if (Intrinsics.e((activity == null || (intent2 = activity.getIntent()) == null) ? null : intent2.getStringExtra("launchScreen"), "order-info")) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (intent = activity2.getIntent()) != null) {
                stringExtra = intent.getStringExtra("TrackOrderActivityorderId");
            }
            try {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.s(this).b(in.swiggy.android.track.j.launchTrackActionsFragment, in.swiggy.android.feature.fingerprint.e.b0(stringExtra).a(), new h0(false, false, in.swiggy.android.track.j.trackOrderFragmentV4, true, false, -1, -1, -1, -1));
            } catch (Exception e2) {
                w.l("TrackOrderFragmentV4", e2);
            }
        }
        ((in.swiggy.android.track.v4.viewmodels.p) u1()).X3().R3().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(12, new i(this, i4)));
        if (!F1()) {
            I1();
            return;
        }
        j jVar = new j(this, 1);
        View view2 = ((in.swiggy.android.track.databinding.h) t1()).f10142e;
        view2.getClass();
        androidx.core.view.z.a(view2, new l(view2, this, jVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment
    public final void x1(View view) {
        in.swiggy.android.commonsui.rv.c cVarD;
        view.getClass();
        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) v1()).a())) {
            dagger.a aVar = this.W1;
            if (aVar == null) {
                Intrinsics.l("featureFlag");
                throw null;
            }
            String value = ((IFeatureFlags) aVar.get()).getValue("enable_track_prefetching");
            if (value == null) {
                value = "true";
            }
            if (Boolean.parseBoolean(value)) {
                HashMap mapE = p0.e(new Pair(Integer.valueOf(in.swiggy.android.track.k.item_track_empty_space_layout), new in.swiggy.android.commonsui.model.a(0, 2)), new Pair(Integer.valueOf(in.swiggy.android.track.k.dummy_item_placeholder), new in.swiggy.android.commonsui.model.a(0, 3)), new Pair(Integer.valueOf(in.swiggy.android.track.k.track_status_widget_layout), new in.swiggy.android.commonsui.model.a(0, 1, PreInflationPriority.FIRST_FOLD)), new Pair(Integer.valueOf(in.swiggy.android.track.k.track_fyi_scrollable_widget), new in.swiggy.android.commonsui.model.a(0, 1)));
                in.swiggy.android.track.v4.repository.e eVar = this.g1;
                if (eVar == null) {
                    Intrinsics.l("trackOrderIdRepository");
                    throw null;
                }
                int i3 = k.f66840a[eVar.a().ordinal()];
                if (i3 != 1 && i3 != 2 && i3 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                mapE.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 2));
                LayoutInflater.Factory activity = getActivity();
                in.swiggy.android.commonsui.interfaces.a aVar2 = activity instanceof in.swiggy.android.commonsui.interfaces.a ? (in.swiggy.android.commonsui.interfaces.a) activity : null;
                if (aVar2 != null && (cVarD = aVar2.D()) != null) {
                    cVarD.e(mapE);
                    View view2 = ((in.swiggy.android.track.databinding.h) t1()).f10142e;
                    view2.getClass();
                    cVarD.f((ViewGroup) view2, y1());
                }
            }
        }
        dagger.a aVar3 = this.X1;
        if (aVar3 == null) {
            Intrinsics.l("initialLoadOptimizationConfigProvider");
            throw null;
        }
        if (((in.swiggy.android.track.v4.performance.d) aVar3.get()).a().a()) {
            ((in.swiggy.android.track.v4.viewmodels.p) u1()).N4(((in.swiggy.android.track.viewmodels.b) this.p0.getF87262a()).R3());
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment
    public final BusinessLine y1() {
        in.swiggy.android.track.v4.repository.e eVar = this.g1;
        if (eVar != null) {
            BusinessLine businessLineP = androidx.camera.core.impl.utils.executor.i.P(eVar.a(), ((in.swiggy.android.dependencyconfig.d) v1()).a());
            return businessLineP == null ? BusinessLine.Food : businessLineP;
        }
        Intrinsics.l("trackOrderIdRepository");
        throw null;
    }
}
