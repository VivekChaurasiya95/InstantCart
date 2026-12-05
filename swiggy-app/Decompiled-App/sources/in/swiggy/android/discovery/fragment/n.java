package in.swiggy.android.discovery.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.apputils.IMRatingManager$IMRatingAction;
import in.swiggy.android.commonapp.databinding.b1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.usecases.e0;
import in.swiggy.android.discovery.usecases.o0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.feature.rating.sampling.data.RefreshPageType;
import in.swiggy.android.mndutils.navigation.x4;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41926a;
    public final /* synthetic */ DiscoveryFragment b;

    public /* synthetic */ n(DiscoveryFragment discoveryFragment, int i2) {
        this.f41926a = i2;
        this.b = discoveryFragment;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        Float f2;
        DLSLottieAnimationView dLSLottieAnimationView;
        FragmentActivity activity;
        int i2;
        int i3 = this.f41926a;
        int i4 = 2;
        DiscoveryFragment discoveryFragment = this.b;
        switch (i3) {
            case 0:
                IMRatingManager$IMRatingAction iMRatingManager$IMRatingAction = (IMRatingManager$IMRatingAction) obj;
                in.swiggy.android.feature.home.c cVar = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).s4().X;
                if ((cVar != null ? cVar.q : null) != null) {
                    return Unit.f87273a;
                }
                int i5 = m.f41925a[iMRatingManager$IMRatingAction.ordinal()];
                if (i5 == 1) {
                    ((in.swiggy.android.discovery.services.o) ((x4) discoveryFragment.D1().get()).f57426a).k();
                } else if (i5 == 2) {
                    discoveryFragment.O1();
                } else if (i5 != 3) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.mxn.feature.habitforming.f fVar = (in.swiggy.android.mxn.feature.habitforming.f) obj;
                if (fVar instanceof in.swiggy.android.mxn.feature.habitforming.e) {
                    in.swiggy.android.mxn.feature.habitforming.c cVar2 = ((in.swiggy.android.mxn.feature.habitforming.e) fVar).f58894a;
                    if (cVar2.b != null && (f2 = cVar2.f58891c) != null && !Intrinsics.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                        ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).z4().d();
                        SharedPreferences sharedPreferences = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).z4().f58897a;
                        if (sharedPreferences != null) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putBoolean("habit_formation_onboarding_shown_in_session", true);
                            editorEdit.apply();
                        }
                        FragmentManager parentFragmentManager = discoveryFragment.getParentFragmentManager();
                        parentFragmentManager.getClass();
                        if (parentFragmentManager.findFragmentByTag("HabitFormationOnboardingFragment") == null && in.swiggy.android.dodineoutwidgets.di.a.z(discoveryFragment)) {
                            HabitFormationOnboardingFragment habitFormationOnboardingFragment = new HabitFormationOnboardingFragment();
                            habitFormationOnboardingFragment.O = cVar2;
                            in.swiggy.android.dodineoutwidgets.di.a.M(habitFormationOnboardingFragment, parentFragmentManager, "HabitFormationOnboardingFragment", false);
                        }
                    }
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.feature.rating.sampling.data.a aVar = (in.swiggy.android.feature.rating.sampling.data.a) ((in.swiggy.android.commons.utils.l) obj).a();
                if (aVar != null) {
                    RefreshPageType refreshPageType = aVar.f49908a;
                    in.swiggy.android.feature.rating.sampling.usecase.a aVar2 = (in.swiggy.android.feature.rating.sampling.usecase.a) ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).d4.getF87262a();
                    aVar2.getClass();
                    if (((Boolean) aVar2.f49948e.invoke()).booleanValue() && refreshPageType == RefreshPageType.HOME) {
                        aVar2.a();
                    } else if (((Boolean) aVar2.f49949f.invoke()).booleanValue() && refreshPageType == RefreshPageType.MXN) {
                        in.swiggy.android.feature.rating.sampling.usecase.a.f49944h.set(true);
                        aVar2.f49950g.invoke();
                    }
                }
                return Unit.f87273a;
            case 3:
                if (((in.swiggy.android.apputils.network.d) obj) instanceof in.swiggy.android.apputils.network.a) {
                    o0 o0VarT4 = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).t4();
                    dagger.a aVar3 = discoveryFragment.X1;
                    if (aVar3 == null) {
                        Intrinsics.l("networkStatusListener");
                        throw null;
                    }
                    Object obj2 = aVar3.get();
                    obj2.getClass();
                    in.swiggy.android.searchresults.f fVar2 = (in.swiggy.android.searchresults.f) obj2;
                    o0VarT4.getClass();
                    if (o0VarT4.I2) {
                        e0 e0Var = new e0(o0VarT4, 2);
                        in.swiggy.android.analytics.interfaces.a aVarS4 = o0VarT4.s4();
                        String strZ4 = o0VarT4.z4();
                        d0 viewModelScope = ViewModelKt.getViewModelScope(o0VarT4);
                        boolean zR = in.swiggy.android.dish.dishviewmodels.s.R(o0VarT4.f42908d);
                        IFeatureFlags iFeatureFlags = o0VarT4.f42911g;
                        iFeatureFlags.getClass();
                        fVar2.a(e0Var, aVarS4, strZ4, viewModelScope, zR && com.facebook.appevents.j.O(iFeatureFlags.getValue("android_im_network_guard_enabled"), false));
                        o0VarT4.I2 = false;
                    }
                }
                return Unit.f87273a;
            case 4:
                final in.swiggy.dls.componentkit.addressSelector.datamodel.n nVar = (in.swiggy.dls.componentkit.addressSelector.datamodel.n) obj;
                boolean z = nVar instanceof in.swiggy.dls.componentkit.addressSelector.datamodel.m;
                DLSLottieAnimationView dLSLottieAnimationView2 = discoveryFragment.s2;
                if (z) {
                    if (dLSLottieAnimationView2 == null) {
                        View viewFindViewById = discoveryFragment.requireView().findViewById(in.swiggy.android.commonapp.h.sticky_search_bar_layout);
                        ViewStub viewStub = viewFindViewById != null ? (ViewStub) viewFindViewById.findViewById(in.swiggy.android.commonapp.h.swiggy_one_lottie_stub) : null;
                        if (viewStub != null) {
                            View viewInflate = viewStub.inflate();
                            DLSLottieAnimationView dLSLottieAnimationView3 = viewInflate instanceof DLSLottieAnimationView ? (DLSLottieAnimationView) viewInflate : null;
                            discoveryFragment.s2 = dLSLottieAnimationView3;
                            if (dLSLottieAnimationView3 != null) {
                                dLSLottieAnimationView3.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.discovery.fragment.o
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ((in.swiggy.dls.componentkit.addressSelector.datamodel.m) nVar).b.invoke();
                                    }
                                });
                            }
                        }
                    }
                    in.swiggy.dls.componentkit.addressSelector.datamodel.m mVar = (in.swiggy.dls.componentkit.addressSelector.datamodel.m) nVar;
                    String str = mVar.f79969a;
                    boolean zT = StringsKt.T(str);
                    DLSLottieAnimationView dLSLottieAnimationView4 = discoveryFragment.s2;
                    if (dLSLottieAnimationView4 != null) {
                        dLSLottieAnimationView4.setVisibility(zT ? 8 : 0);
                    }
                    if (!zT && (dLSLottieAnimationView = discoveryFragment.s2) != null) {
                        try {
                            Context f30397e = discoveryFragment.getF30397e();
                            if (f30397e != null) {
                                com.airbnb.lottie.n.k(f30397e, str).b(new in.swiggy.android.commonsui.bindingadapters.k(i4, dLSLottieAnimationView, f30397e, mVar));
                            }
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.l("DiscoveryFragment", e2);
                        }
                    }
                    break;
                } else if (dLSLottieAnimationView2 != null) {
                    dLSLottieAnimationView2.setVisibility(8);
                }
                return Unit.f87273a;
            case 5:
                if (!((Boolean) obj).booleanValue()) {
                    discoveryFragment.M1(((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).x4().s);
                } else if (discoveryFragment.p0 == null && discoveryFragment.isAdded() && (activity = discoveryFragment.getActivity()) != null) {
                    if (discoveryFragment.m0() == BusinessLine.Dineout) {
                        in.swiggy.android.apputils.d0 d0VarX4 = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).X4();
                        ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).f42242d.s();
                        i2 = d0VarX4.b();
                    } else {
                        i2 = in.swiggy.android.apputils.c.i(12, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).d4()).a(), discoveryFragment.m0());
                    }
                    LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(activity).cloneInContext(new ContextThemeWrapper(activity, i2));
                    int i6 = b1.C;
                    DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                    b1 b1Var = (b1) z.s(layoutInflaterCloneInContext, in.swiggy.android.commonapp.i.discovery_full_screen_overlay, null, false, null);
                    b1Var.c0(((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).x4());
                    b1Var.Z(true);
                    b1Var.a0(((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).f42250l.f());
                    b1Var.j();
                    View view = b1Var.f10142e;
                    view.getClass();
                    view.setTag("dineout_welcome_lottie_overlay");
                    DLSLottieAnimationView dLSLottieAnimationView5 = b1Var.w;
                    dLSLottieAnimationView5.k();
                    dLSLottieAnimationView5.c(((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).x4().E);
                    view.setOnTouchListener(null);
                    view.setClickable(false);
                    view.setFocusable(false);
                    discoveryFragment.p0 = view;
                    in.swiggy.android.discovery.services.o oVar = (in.swiggy.android.discovery.services.o) ((x4) discoveryFragment.D1().get()).f57426a;
                    oVar.getClass();
                    in.swiggy.android.mndutils.interfaces.t tVar = oVar.E;
                    if (tVar != null) {
                        ((in.swiggy.android.mvvm.home.services.o) tVar).x0(view);
                    }
                    boolean zBooleanValue = ((Boolean) ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).x4().f48580l.f87960a.getValue()).booleanValue();
                    View view2 = discoveryFragment.p0;
                    if (view2 != null) {
                        if (zBooleanValue) {
                            view2.setClickable(true);
                            view2.setFocusable(true);
                            view2.setOnTouchListener(new in.swiggy.android.a(6));
                        } else {
                            view2.setOnTouchListener(null);
                            view2.setClickable(false);
                            view2.setFocusable(false);
                        }
                    }
                }
                return Unit.f87273a;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i7 = DiscoveryFragment.v2;
                View view3 = discoveryFragment.p0;
                if (view3 != null) {
                    if (zBooleanValue2) {
                        view3.setClickable(true);
                        view3.setFocusable(true);
                        view3.setOnTouchListener(new in.swiggy.android.a(6));
                    } else {
                        view3.setOnTouchListener(null);
                        view3.setClickable(false);
                        view3.setFocusable(false);
                    }
                }
                return Unit.f87273a;
        }
    }
}
