package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.mndutils.navigation.b1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42202a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.addressDefaulting.models.i f42203c;

    public /* synthetic */ d0(c0 c0Var, in.swiggy.koordinates.addressDefaulting.models.i iVar, int i2) {
        this.f42202a = i2;
        this.b = c0Var;
        this.f42203c = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42202a;
        c0 c0Var = this.b;
        in.swiggy.koordinates.addressDefaulting.models.i iVar = this.f42203c;
        switch (i2) {
            case 0:
                c0 c0Var2 = this.b;
                c0Var2.i5(iVar, new HomeDiscoveryFragmentViewModelHelperKt$initGpsOffStepTwoOverlay$1$1$1(0, c0Var2, c0.class, "turnOnGps", "turnOnGps()V", 0));
                break;
            case 1:
                c0Var.w.setValue(new in.swiggy.android.commons.utils.l(new b1(iVar)));
                break;
            default:
                c0Var.p = false;
                c0Var.j5(iVar);
                break;
        }
        return Unit.f87273a;
    }
}
