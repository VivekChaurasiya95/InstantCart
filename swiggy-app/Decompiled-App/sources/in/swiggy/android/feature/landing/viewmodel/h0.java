package in.swiggy.android.feature.landing.viewmodel;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49370a;
    public final /* synthetic */ k0 b;

    public /* synthetic */ h0(k0 k0Var, int i2) {
        this.f49370a = i2;
        this.b = k0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f49370a;
        k0 k0Var = this.b;
        switch (i2) {
            case 0:
                k0.Z(k0Var, "click-delete-all-carts", k0.n(p0.c()));
                k0Var.R.a(Integer.valueOf(((List) k0Var.T.getValue()).size()));
                break;
            case 1:
                k0Var.m();
                break;
            case 2:
                k0Var.h();
                break;
            case 3:
                if (k0Var.F != null) {
                    k0Var.P(k0Var.q());
                }
                break;
            default:
                k0Var.N();
                break;
        }
        return Unit.f87273a;
    }
}
