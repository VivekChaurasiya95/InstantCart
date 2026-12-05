package in.swiggy.android.feature.fraudDetection;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import com.swiggy.tns.duplix.v1.CloningSignals;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48839a;
    public final /* synthetic */ ClonedAppDetectFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ComposeView f48840c;

    public /* synthetic */ a(ClonedAppDetectFragment clonedAppDetectFragment, ComposeView composeView, int i2) {
        this.f48839a = i2;
        this.b = clonedAppDetectFragment;
        this.f48840c = composeView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f48839a;
        ComposeView composeView = this.f48840c;
        final ClonedAppDetectFragment clonedAppDetectFragment = this.b;
        final int i3 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, g.d(1608864606, new a(clonedAppDetectFragment, composeView, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h1 h1VarN = coil3.network.g.N(((e) clonedAppDetectFragment.S.getF87262a()).f48848e, i0Var2);
                    boolean zI = i0Var2.i(clonedAppDetectFragment) | i0Var2.i(composeView);
                    Object objU = i0Var2.U();
                    w0 w0Var = l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new in.swiggy.android.dls.span.d(8, clonedAppDetectFragment, composeView);
                        i0Var2.t0(objU);
                    }
                    Function1 function1 = (Function1) objU;
                    boolean zI2 = i0Var2.i(clonedAppDetectFragment);
                    Object objU2 = i0Var2.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new b(clonedAppDetectFragment, objArr == true ? 1 : 0);
                        i0Var2.t0(objU2);
                    }
                    Function1 function2 = (Function1) objU2;
                    boolean zI3 = i0Var2.i(clonedAppDetectFragment);
                    Object objU3 = i0Var2.U();
                    if (zI3 || objU3 == w0Var) {
                        final Object[] objArr3 = objArr2 == true ? 1 : 0;
                        objU3 = new Function0() { // from class: in.swiggy.android.feature.fraudDetection.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i4 = objArr3;
                                ClonedAppDetectFragment clonedAppDetectFragment2 = clonedAppDetectFragment;
                                switch (i4) {
                                    case 0:
                                        FragmentActivity activity = clonedAppDetectFragment2.getActivity();
                                        if (activity != null) {
                                            activity.finishAndRemoveTask();
                                        }
                                        break;
                                    default:
                                        e eVar = (e) clonedAppDetectFragment2.S.getF87262a();
                                        CloningSignals cloningSignals = eVar.f48850g;
                                        if (cloningSignals != null) {
                                            eVar.K3(cloningSignals, eVar.f48849f);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU3);
                    }
                    Function0 function0 = (Function0) objU3;
                    boolean zI4 = i0Var2.i(clonedAppDetectFragment);
                    Object objU4 = i0Var2.U();
                    if (zI4 || objU4 == w0Var) {
                        objU4 = new Function0() { // from class: in.swiggy.android.feature.fraudDetection.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i4 = i3;
                                ClonedAppDetectFragment clonedAppDetectFragment2 = clonedAppDetectFragment;
                                switch (i4) {
                                    case 0:
                                        FragmentActivity activity = clonedAppDetectFragment2.getActivity();
                                        if (activity != null) {
                                            activity.finishAndRemoveTask();
                                        }
                                        break;
                                    default:
                                        e eVar = (e) clonedAppDetectFragment2.S.getF87262a();
                                        CloningSignals cloningSignals = eVar.f48850g;
                                        if (cloningSignals != null) {
                                            eVar.K3(cloningSignals, eVar.f48849f);
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU4);
                    }
                    in.swiggy.android.composer.feature.appBlocking.ui.c.a(h1VarN, function1, function2, function0, (Function0) objU4, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
