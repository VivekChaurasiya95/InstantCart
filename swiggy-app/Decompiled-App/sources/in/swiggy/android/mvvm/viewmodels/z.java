package in.swiggy.android.mvvm.viewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58242a;
    public final /* synthetic */ a0 b;

    public /* synthetic */ z(a0 a0Var, int i2) {
        this.f58242a = i2;
        this.b = a0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.oldapi.network.responses.a0 refundStatusDetails;
        int i2 = this.f58242a;
        boolean z = false;
        a0 a0Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.oldapi.network.responses.p pVar = (in.swiggy.android.tejas.oldapi.network.responses.p) obj;
                if (Intrinsics.e((pVar == null || (refundStatusDetails = pVar.getRefundStatusDetails()) == null) ? null : Boolean.valueOf(refundStatusDetails.getIsUserRefundStatusChanged()), Boolean.TRUE)) {
                    in.swiggy.android.tejas.oldapi.network.responses.a0 refundStatusDetails2 = pVar != null ? pVar.getRefundStatusDetails() : null;
                    in.swiggy.android.analytics.gtm.c cVarF = ((in.swiggy.android.analytics.interfaces.a) a0Var.b().get()).f(9999, "ux4-home-page", "impression-account-notification-dot", "", refundStatusDetails2 != null ? refundStatusDetails2.b() : null);
                    cVarF.getClass();
                    ((in.swiggy.android.analytics.interfaces.a) a0Var.b().get()).a(cVarF);
                }
                a0Var.p.f(pVar);
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && a0Var.k()) {
                    z = true;
                }
                a0Var.f(z);
                in.swiggy.android.commoninterfaces.h hVar = a0Var.f57988a;
                if (!bool.booleanValue()) {
                    ((in.swiggy.android.mvvm.home.viewmodel.w) hVar).D5();
                }
                ((in.swiggy.android.mvvm.home.viewmodel.w) hVar).x5();
                break;
            default:
                if (((Boolean) obj).booleanValue() && a0Var.j()) {
                    z = true;
                }
                if (z) {
                    in.swiggy.android.analytics.gtm.c cVarT = ((in.swiggy.android.analytics.interfaces.a) a0Var.b().get()).t("ux4-home-page", "impression-payment-crouton", (String) a0Var.n.getF87262a(), 9999);
                    cVarT.getClass();
                    ((in.swiggy.android.analytics.interfaces.a) a0Var.b().get()).a(cVarT);
                }
                a0Var.e(z);
                ((in.swiggy.android.mvvm.home.viewmodel.w) a0Var.f57988a).x5();
                break;
        }
        return Unit.f87273a;
    }
}
