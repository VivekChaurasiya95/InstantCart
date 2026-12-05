package in.swiggy.android.track.v4.fragment;

import android.view.View;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.track.n;
import in.swiggy.android.track.v4.data.trackactions.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66832a;
    public final /* synthetic */ TrackActionsFragment b;

    public /* synthetic */ e(TrackActionsFragment trackActionsFragment, int i2) {
        this.f66832a = i2;
        this.b = trackActionsFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f66832a;
        int i3 = 2;
        Object[] objArr = 0;
        final TrackActionsFragment trackActionsFragment = this.b;
        final int i4 = 1;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.commons.utils.a aVar = trackActionsFragment.Q;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null, 29), androidx.compose.runtime.internal.g.d(-1913253522, new e(trackActionsFragment, i3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ((String) obj2).getClass();
                if (zBooleanValue) {
                    trackActionsFragment.t1().U3();
                } else {
                    trackActionsFragment.t1().S3();
                    trackActionsFragment.t1().V3("toast-delivery-instruction-failure");
                    String string = trackActionsFragment.getString(n.track_other_error_message_new);
                    string.getClass();
                    trackActionsFragment.u1(string);
                }
                return Unit.f87273a;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    p pVar = (p) t.d(trackActionsFragment.t1().f67512m, i0Var2, 0).getValue();
                    boolean zI = i0Var2.i(trackActionsFragment);
                    Object objU = i0Var2.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new Function0() { // from class: in.swiggy.android.track.v4.fragment.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                androidx.activity.i0 onBackPressedDispatcher;
                                int i5 = i4;
                                TrackActionsFragment trackActionsFragment2 = trackActionsFragment;
                                switch (i5) {
                                    case 0:
                                        String string2 = trackActionsFragment2.getString(n.instructions_incompatible_message);
                                        string2.getClass();
                                        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(string2, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 3000L, false, (in.swiggy.android.dls.a) null, 86);
                                        View viewRequireView = trackActionsFragment2.requireView();
                                        viewRequireView.getClass();
                                        in.swiggy.dls.componentkit.snackbar.helpers.c.e(viewRequireView, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28).c();
                                        break;
                                    default:
                                        in.swiggy.android.track.v4.viewmodels.i iVarT1 = trackActionsFragment2.t1();
                                        in.swiggy.android.analytics.interfaces.a aVar2 = iVarT1.f67508i;
                                        aVar2.d(aVar2.f(9999, "order_info_and_instructions", "click-back-button", iVarT1.v, "-"));
                                        FragmentActivity activity = trackActionsFragment2.getActivity();
                                        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                                            onBackPressedDispatcher.c();
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    boolean zI2 = i0Var2.i(trackActionsFragment);
                    Object objU2 = i0Var2.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new c(trackActionsFragment, 6);
                        i0Var2.t0(objU2);
                    }
                    Function1 function1 = (Function1) objU2;
                    boolean zI3 = i0Var2.i(trackActionsFragment);
                    Object objU3 = i0Var2.U();
                    if (zI3 || objU3 == w0Var) {
                        objU3 = new c(trackActionsFragment, i4);
                        i0Var2.t0(objU3);
                    }
                    Function1 function2 = (Function1) objU3;
                    boolean zI4 = i0Var2.i(trackActionsFragment);
                    Object objU4 = i0Var2.U();
                    if (zI4 || objU4 == w0Var) {
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        objU4 = new Function0() { // from class: in.swiggy.android.track.v4.fragment.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                androidx.activity.i0 onBackPressedDispatcher;
                                int i5 = objArr2;
                                TrackActionsFragment trackActionsFragment2 = trackActionsFragment;
                                switch (i5) {
                                    case 0:
                                        String string2 = trackActionsFragment2.getString(n.instructions_incompatible_message);
                                        string2.getClass();
                                        in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g(string2, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 3000L, false, (in.swiggy.android.dls.a) null, 86);
                                        View viewRequireView = trackActionsFragment2.requireView();
                                        viewRequireView.getClass();
                                        in.swiggy.dls.componentkit.snackbar.helpers.c.e(viewRequireView, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28).c();
                                        break;
                                    default:
                                        in.swiggy.android.track.v4.viewmodels.i iVarT1 = trackActionsFragment2.t1();
                                        in.swiggy.android.analytics.interfaces.a aVar2 = iVarT1.f67508i;
                                        aVar2.d(aVar2.f(9999, "order_info_and_instructions", "click-back-button", iVarT1.v, "-"));
                                        FragmentActivity activity = trackActionsFragment2.getActivity();
                                        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                                            onBackPressedDispatcher.c();
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU4);
                    }
                    in.swiggy.android.track.v4.ui.orderinfo.c.a(pVar, function0, function1, function2, (Function0) objU4, ((Boolean) t.d(trackActionsFragment.t1().o, i0Var2, 0).getValue()).booleanValue(), i0Var2, 0, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }
}
