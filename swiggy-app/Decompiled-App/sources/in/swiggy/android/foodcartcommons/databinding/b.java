package in.swiggy.android.foodcartcommons.databinding;

import in.swiggy.android.feature.landing.viewmodel.k0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51304a;
    public k0 b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f51304a) {
            case 0:
                this.b.N();
                break;
            case 1:
                this.b.h();
                break;
            case 2:
                k0 k0Var = this.b;
                if (k0Var.F != null) {
                    k0Var.P(k0Var.q());
                }
                break;
            default:
                k0 k0Var2 = this.b;
                if (((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) k0Var2.u().get())).H()) {
                    k0Var2.N();
                }
                break;
        }
        return null;
    }
}
