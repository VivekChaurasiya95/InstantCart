package in.swiggy.android.discovery.services;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import in.swiggy.android.commonapp.databinding.a1;
import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.header_widget.tooltip_manager.DiscoveryTooltipType;
import in.swiggy.android.swiggylocation.utils.LocationPermissionState;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42394a;
    public final /* synthetic */ o b;

    public /* synthetic */ f(o oVar, int i2) {
        this.f42394a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context f30397e;
        ConstraintLayout constraintLayout;
        in.swiggy.android.mndutils.model.f fVarM;
        z0 z0Var;
        androidx.compose.runtime.internal.b bVar;
        y yVarB1;
        int i2 = this.f42394a;
        int i3 = 0;
        o oVar = this.b;
        switch (i2) {
            case 0:
                return new in.swiggy.android.clusterwidget.masthead.k(oVar.f42409a);
            case 1:
                Fragment fragment = oVar.f42409a;
                in.swiggy.android.mndutils.interfaces.t tVar = oVar.E;
                Object objV = tVar != null ? ((in.swiggy.android.mvvm.home.services.o) tVar).v() : null;
                in.swiggy.android.discovery.interfaces.j jVar = objV instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) objV : null;
                Fragment fragmentC = (jVar == null || (yVarB1 = ((DiscoveryWrapperFragment) jVar).B1()) == null) ? null : yVarB1.c();
                DiscoveryFragment discoveryFragment = fragmentC instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC : null;
                if (discoveryFragment != null && in.swiggy.android.dish.dishviewmodels.s.L(discoveryFragment.B1()) && (f30397e = fragment.getF30397e()) != null) {
                    DiscoveryFragment discoveryFragment2 = fragment instanceof DiscoveryFragment ? (DiscoveryFragment) fragment : null;
                    androidx.databinding.z zVar = (discoveryFragment2 == null || (z0Var = (z0) discoveryFragment2.t1()) == null || (bVar = z0Var.A) == null) ? null : (androidx.databinding.z) bVar.b;
                    a1 a1Var = zVar instanceof a1 ? (a1) zVar : null;
                    if (a1Var != null && (constraintLayout = a1Var.F) != null) {
                        if (oVar.f42417j.d()) {
                            q0 q0Var = in.swiggy.android.header_widget.tooltip_manager.b.f51822a;
                            DiscoveryTooltipType discoveryTooltipType = DiscoveryTooltipType.GIFTING;
                            if (in.swiggy.android.header_widget.tooltip_manager.b.b(discoveryTooltipType)) {
                                if (tVar == null || (fVarM = ((in.swiggy.android.mvvm.home.services.o) tVar).m()) == null) {
                                    in.swiggy.android.header_widget.tooltip_manager.b.a(discoveryTooltipType);
                                } else {
                                    int i4 = fVarM.f57198a;
                                    int i5 = fVarM.b;
                                    int[] iArr = new int[2];
                                    constraintLayout.getLocationInWindow(iArr);
                                    long jN = (((long) (((in.swiggy.android.mvvm.services.k) oVar.G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_10dp) + (i4 - iArr[0]))) << 32) | (((long) (i5 - iArr[1])) & 4294967295L);
                                    Object obj = oVar.H().get();
                                    obj.getClass();
                                    in.swiggy.android.instamart_widgets.di.b.Y(f30397e, constraintLayout, jN, (SharedPreferences) obj, new f(oVar, 2));
                                }
                            }
                        } else {
                            View viewQ = ((in.swiggy.android.mndutils.interfaces.r) oVar.b.get()).q();
                            if (viewQ != null) {
                                long jN2 = (((long) (((in.swiggy.android.mvvm.services.k) oVar.G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_10dp) + ((int) viewQ.getX()))) << 32) | (((long) (((in.swiggy.android.mvvm.services.k) oVar.G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_8dp) + ((in.swiggy.android.mvvm.services.k) oVar.G().get()).p() + viewQ.getBottom())) & 4294967295L);
                                Object obj2 = oVar.H().get();
                                obj2.getClass();
                                in.swiggy.android.instamart_widgets.di.b.Y(f30397e, constraintLayout, jN2, (SharedPreferences) obj2, new f(oVar, 3));
                            }
                        }
                    }
                }
                return Unit.f87273a;
            case 2:
                oVar.r0(null);
                return Unit.f87273a;
            case 3:
                oVar.r0(null);
                return Unit.f87273a;
            case 4:
                LocationPermissionState locationPermissionState = LocationPermissionState.LOCATION_NOT_GRANTED;
                locationPermissionState.getClass();
                Fragment fragment2 = oVar.f42409a;
                if (fragment2.isAdded() && fragment2.getView() != null) {
                    ((in.swiggy.android.mndutils.interfaces.r) oVar.b.get()).m(locationPermissionState);
                }
                return Unit.f87273a;
            default:
                View viewE = ((in.swiggy.android.mndutils.interfaces.r) oVar.b.get()).e();
                ConstraintLayout constraintLayout2 = viewE != null ? (ConstraintLayout) viewE : null;
                Context f30397e2 = oVar.f42409a.getF30397e();
                if (f30397e2 != null && constraintLayout2 != null) {
                    long jN3 = (((long) ((in.swiggy.android.mvvm.services.k) oVar.G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_56dp)) & 4294967295L) | (((long) ((in.swiggy.android.mvvm.services.k) oVar.G().get()).n(in.swiggy.android.commonsui.ui.g.dimen_40dp)) << 32);
                    Object obj3 = oVar.H().get();
                    obj3.getClass();
                    SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                    if (!sharedPreferences.getBoolean("bookmark_tooltip_shown_in_session", false) && in.swiggy.android.widget.grid.rxcards.view.di.b.f73033a == null) {
                        try {
                            ComposeView composeView = new ComposeView(f30397e2, null, 0, 6, null);
                            composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.discovery.utils.c(jN3, constraintLayout2, i3), true, -11885287));
                            composeView.addOnAttachStateChangeListener(new in.swiggy.android.discovery.utils.d());
                            in.swiggy.android.widget.grid.rxcards.view.di.b.f73033a = composeView;
                            constraintLayout2.addView(composeView);
                            ((in.swiggy.android.analytics.interfaces.a) oVar.I().get()).a(((in.swiggy.android.analytics.interfaces.a) oVar.I().get()).s("store-menu-instamart", "impression-wishilist-information-floater", "-", 9999, null, o0.b(new Pair("bl", "IM"))));
                            sharedPreferences.edit().putBoolean("bookmark_tooltip_shown_in_session", true).apply();
                        } catch (Exception e2) {
                            in.swiggy.android.commons.utils.w.i("BookmarkTooltipManager", "Error showing bookmark tooltip", e2);
                            ComposeView composeView2 = in.swiggy.android.widget.grid.rxcards.view.di.b.f73033a;
                            if (composeView2 != null) {
                                constraintLayout2.post(new in.swiggy.android.commonsui.bindingadapters.b(9, composeView2, constraintLayout2));
                            }
                        }
                    }
                    break;
                }
                return Unit.f87273a;
        }
    }
}
