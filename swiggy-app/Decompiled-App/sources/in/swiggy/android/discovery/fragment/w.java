package in.swiggy.android.discovery.fragment;

import androidx.fragment.app.FragmentActivity;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.discovery.pageviewmodels.c0;
import in.swiggy.android.feature.appUpdate.AppUpdatePopupState;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class w implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41937a;
    public final /* synthetic */ HomeDiscoveryFragment b;

    public /* synthetic */ w(HomeDiscoveryFragment homeDiscoveryFragment, int i2) {
        this.f41937a = i2;
        this.b = homeDiscoveryFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f41937a;
        Boolean boolValueOf = null;
        Object[] objArr = 0;
        HomeDiscoveryFragment homeDiscoveryFragment = this.b;
        switch (i2) {
            case 0:
                int i3 = HomeDiscoveryFragment.W1;
                ((in.swiggy.android.listingkit.handlers.c) homeDiscoveryFragment.u1()).x0((String) obj, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                return Unit.f87273a;
            case 1:
                int i4 = HomeDiscoveryFragment.W1;
                if (((Boolean) obj).booleanValue()) {
                    try {
                        FragmentActivity activity = homeDiscoveryFragment.getActivity();
                        if (activity != null) {
                            activity.reportFullyDrawn();
                        }
                    } catch (SecurityException e2) {
                        in.swiggy.android.commons.utils.w.l("HomeDiscoveryFragment", e2);
                    }
                    break;
                }
                return Unit.f87273a;
            case 2:
                Map map = (Map) obj;
                int i5 = HomeDiscoveryFragment.W1;
                map.getClass();
                in.swiggy.android.mndutils.interfaces.t tVar = homeDiscoveryFragment.y1;
                if (tVar != null) {
                    in.swiggy.android.foodcartcommons.services.c.X((in.swiggy.android.mvvm.home.services.o) tVar, map);
                }
                return Unit.f87273a;
            case 3:
                int i6 = HomeDiscoveryFragment.W1;
                c0 c0Var = (c0) homeDiscoveryFragment.u1();
                in.swiggy.android.mndutils.interfaces.t tVar2 = homeDiscoveryFragment.y1;
                if (tVar2 != null) {
                    in.swiggy.android.mvvm.home.viewmodel.w wVarW = ((in.swiggy.android.mvvm.home.services.o) tVar2).w();
                    boolValueOf = Boolean.valueOf(wVarW != null ? wVarW.L5() : false);
                }
                Boolean bool = (Boolean) c0Var.m4.getValue();
                if (bool != null) {
                    if (bool.booleanValue() && Intrinsics.e(boolValueOf, Boolean.FALSE)) {
                        c0Var.b4().showCroutonWithAnimation(c0Var.n3 - 1);
                    } else if (Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                        c0Var.b4().removeCrouton();
                    }
                }
                return Unit.f87273a;
            case 4:
                int i7 = HomeDiscoveryFragment.W1;
                homeDiscoveryFragment.A1();
                return Unit.f87273a;
            case 5:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i8 = HomeDiscoveryFragment.W1;
                if (zBooleanValue) {
                    ((c0) homeDiscoveryFragment.u1()).Z4();
                } else {
                    in.swiggy.android.fragmentservices.impl.e eVar = homeDiscoveryFragment.c1;
                    if (eVar == null) {
                        Intrinsics.l("locationComponentService");
                        throw null;
                    }
                    eVar.a(false);
                }
                return Unit.f87273a;
            case 6:
                in.swiggy.android.feature.menuv2.viewmodel.h hVar = (in.swiggy.android.feature.menuv2.viewmodel.h) obj;
                int i9 = HomeDiscoveryFragment.W1;
                hVar.getClass();
                if (hVar instanceof in.swiggy.android.feature.menuv2.viewmodel.h) {
                    CTA cta = hVar.f49596a;
                    if (hVar.a()) {
                        androidx.camera.core.c.u(((c0) homeDiscoveryFragment.u1()).I(), cta.getType(), cta.getLink(), new w(homeDiscoveryFragment, objArr == true ? 1 : 0));
                    }
                }
                return Unit.f87273a;
            default:
                AppUpdatePopupState appUpdatePopupState = (AppUpdatePopupState) obj;
                int i10 = HomeDiscoveryFragment.W1;
                c0 c0Var2 = (c0) homeDiscoveryFragment.u1();
                appUpdatePopupState.getClass();
                c0Var2.C4(appUpdatePopupState);
                return Unit.f87273a;
        }
    }
}
