package in.swiggy.android.feature.landing.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49372a;
    public final /* synthetic */ k0 b;

    public /* synthetic */ i0(k0 k0Var, int i2) {
        this.f49372a = i2;
        this.b = k0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f49372a;
        k0 k0Var = this.b;
        switch (i2) {
            case 0:
                ((Unit) obj).getClass();
                return k0Var.o();
            default:
                k0Var.W();
                return Unit.f87273a;
        }
    }
}
