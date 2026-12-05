package in.swiggy.android.docamerapaybill.fragments;

import android.view.ViewGroup;
import in.swiggy.android.docamerapaybill.viewmodels.j;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.componentkit.databinding.f2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45385a;
    public final /* synthetic */ CameraFragment b;

    public /* synthetic */ c(CameraFragment cameraFragment, int i2) {
        this.f45385a = i2;
        this.b = cameraFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f45385a;
        CameraFragment cameraFragment = this.b;
        switch (i2) {
            case 0:
                int i3 = CameraFragment.g1;
                if (((Boolean) obj).booleanValue()) {
                    cameraFragment.A1();
                    int i4 = (int) ((in.swiggy.android.docamerapaybill.databinding.c) cameraFragment.t1()).F.getBoxRect().top;
                    f2 f2Var = ((in.swiggy.android.docamerapaybill.databinding.c) cameraFragment.t1()).G.b;
                    ViewGroup.LayoutParams layoutParams = f2Var.w.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = i4;
                    }
                    f2Var.w.setLayoutParams(marginLayoutParams);
                }
                return Unit.f87273a;
            case 1:
                ((Integer) obj).getClass();
                int i5 = CameraFragment.g1;
                if (!Intrinsics.e(((in.swiggy.android.docamerapaybill.viewmodels.e) cameraFragment.u1()).V.getValue(), Boolean.TRUE)) {
                    in.swiggy.android.docamerapaybill.viewmodels.e eVar = (in.swiggy.android.docamerapaybill.viewmodels.e) cameraFragment.u1();
                    eVar.getClass();
                    in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                    in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("-", eVar.f45446d));
                    eVar.R.f(false);
                    eVar.W3();
                } else if (((in.swiggy.android.docamerapaybill.viewmodels.e) cameraFragment.u1()).C) {
                    in.swiggy.android.docamerapaybill.viewmodels.e eVar2 = (in.swiggy.android.docamerapaybill.viewmodels.e) cameraFragment.u1();
                    eVar2.R.f(false);
                    eVar2.Q.f(true);
                    eVar2.d4().a("scan-again-click", in.swiggy.android.docamerapaybill.viewmodels.e.Y3(eVar2, null, null, null, 7));
                    j jVar = (j) eVar2.e4().f45465m.b;
                    AnalyticsData analyticsData = jVar != null ? jVar.f45479a.getAnalyticsData() : null;
                    eVar2.b4().d(eVar2.b4().f(0, eVar2.f45446d, "scan-qr-error-page", "scan-again-click", analyticsData != null ? analyticsData.getContext() : null));
                }
                return Unit.f87273a;
            default:
                int i6 = CameraFragment.g1;
                if (Intrinsics.e((String) obj, "swiggy://enableCamera")) {
                    androidx.activity.result.b bVar2 = cameraFragment.C0;
                    if (bVar2 == null) {
                        Intrinsics.l("permissionLauncher");
                        throw null;
                    }
                    bVar2.a("android.permission.CAMERA");
                }
                return Unit.f87273a;
        }
    }
}
