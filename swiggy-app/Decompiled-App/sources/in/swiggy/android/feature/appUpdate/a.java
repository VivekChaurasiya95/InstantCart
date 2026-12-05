package in.swiggy.android.feature.appUpdate;

import androidx.camera.core.impl.utils.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.feature.appUpdate.data.AppUpdateCtaType;
import in.swiggy.android.tejas.network.utils.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47728a = 1;
    public final /* synthetic */ in.swiggy.android.composer.feature.appUpdate.data.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppUpdateFragment f47729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppUpdateCtaType f47730d;

    public /* synthetic */ a(in.swiggy.android.composer.feature.appUpdate.data.a aVar, AppUpdateFragment appUpdateFragment, AppUpdateCtaType appUpdateCtaType) {
        this.b = aVar;
        this.f47729c = appUpdateFragment;
        this.f47730d = appUpdateCtaType;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f47728a;
        final AppUpdateCtaType appUpdateCtaType = this.f47730d;
        final AppUpdateFragment appUpdateFragment = this.f47729c;
        in.swiggy.android.composer.feature.appUpdate.data.a aVarK3 = this.b;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.commons.utils.a aVar = appUpdateFragment.S;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null, 29), g.d(523676869, new a(aVarK3, appUpdateFragment, appUpdateCtaType), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    if (aVarK3 == null && (aVarK3 = appUpdateFragment.w1().f47745h) == null) {
                        aVarK3 = appUpdateFragment.w1().K3();
                    }
                    boolean zI = i0Var2.i(appUpdateFragment) | i0Var2.e(appUpdateCtaType.ordinal());
                    Object objU = i0Var2.U();
                    w0 w0Var = l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new Function0() { // from class: in.swiggy.android.feature.appUpdate.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                AppUpdateFragment appUpdateFragment2 = appUpdateFragment;
                                f fVarW1 = appUpdateFragment2.w1();
                                in.swiggy.android.composer.feature.appUpdate.data.a aVar2 = appUpdateFragment2.w1().f47745h;
                                fVarW1.N3("click-app-update-pop-up", (aVar2 == null || !aVar2.f37815e) ? "non-dismissable~update" : "dismissable~update", true);
                                if (c.f47732a[appUpdateCtaType.ordinal()] == 1) {
                                    u1 u1Var = appUpdateFragment2.W;
                                    if (u1Var != null) {
                                        u1Var.e(null);
                                    }
                                    LifecycleOwner viewLifecycleOwner = appUpdateFragment2.getViewLifecycleOwner();
                                    viewLifecycleOwner.getClass();
                                    appUpdateFragment2.W = n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AppUpdateFragment$checkForUpdateAvailable$1(appUpdateFragment2, null), 3);
                                    ((in.swiggy.android.apputils.appUpdate.e) appUpdateFragment2.v1().get()).b();
                                } else {
                                    FragmentActivity activity = appUpdateFragment2.getActivity();
                                    if (activity != null) {
                                        i.r(activity);
                                    }
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    boolean zI2 = i0Var2.i(appUpdateFragment);
                    Object objU2 = i0Var2.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new in.swiggy.android.dodigitalmenu.navigator.b(appUpdateFragment, 12);
                        i0Var2.t0(objU2);
                    }
                    p.a(aVarK3, function0, (Function1) objU2, i0Var2, 8);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(AppUpdateFragment appUpdateFragment, in.swiggy.android.composer.feature.appUpdate.data.a aVar, AppUpdateCtaType appUpdateCtaType) {
        this.f47729c = appUpdateFragment;
        this.b = aVar;
        this.f47730d = appUpdateCtaType;
    }
}
